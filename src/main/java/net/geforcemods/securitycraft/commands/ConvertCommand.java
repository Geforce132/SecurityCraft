package net.geforcemods.securitycraft.commands;

import java.util.Arrays;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;

import net.geforcemods.securitycraft.api.IPasscodeConvertible;
import net.geforcemods.securitycraft.api.IReinforcedBlock;
import net.geforcemods.securitycraft.api.SecurityCraftAPI;
import net.geforcemods.securitycraft.items.UniversalBlockReinforcerItem;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.commands.FillCommand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.neoforged.neoforge.common.util.TriPredicate;

public class ConvertCommand {
	private static final DynamicCommandExceptionType ERROR_INVALID_MODE = new DynamicCommandExceptionType(mode -> Component.translatableWithFallback("commands.securitycraft.convert.invalid_mode", "Invalid conversion mode: '%s'", mode));
	private static final SimpleCommandExceptionType ERROR_SET_FAILED = new SimpleCommandExceptionType(Component.translatableWithFallback("commands.securitycraft.convert.set.failed", "There is no convertible block at the given position"));
	private static final SimpleCommandExceptionType ERROR_FILL_FAILED = new SimpleCommandExceptionType(Component.translatableWithFallback("commands.securitycraft.convert.fill.failed", "There are no convertible blocks in the given area"));
	private static final SuggestionProvider<CommandSourceStack> SUGGEST_CONVERSION_MODES = SuggestionProviders.serverOnly((_, _, builder) -> SuggestionContext.suggest(Arrays.stream(ConversionMode.values()).map(ConversionMode::getSerializedName).toList(), builder));

	private ConvertCommand() {}

	public static ArgumentBuilder<CommandSourceStack, ?> register() {
		//@formatter:off
		return Commands.literal("convert")
                .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                .then(Commands.argument("mode", StringArgument.word())
						.suggests(SUGGEST_CONVERSION_MODES)
                		.then(Commands.literal("set")
                				.then(Commands.argument("pos", BlockPosArgument.blockPos())
                						.executes(ctx -> set(ctx.getSource(), StringArgument.getString(ctx, "mode"), BlockPosArgument.getLoadedBlockPos(ctx, "pos")))))
                		.then(Commands.literal("fill")
                				.then(Commands.argument("from", BlockPosArgument.blockPos())
                						.then(Commands.argument("to", BlockPosArgument.blockPos())
                								.executes(ctx -> fill(ctx))))));
		//@formatter:on
	}

	private static int set(CommandSourceStack source, String modeName, BlockPos pos) throws CommandSyntaxException {
		ConversionMode mode = ConversionMode.fromName(modeName);
		ServerLevel level = source.getLevel();

		if (!mode.convert(level.getBlockState(pos), level, pos))
			throw ERROR_SET_FAILED.create();

		source.sendSuccess(() -> Component.translatableWithFallback("commands.securitycraft.convert.set.success", "Converted the block at %s, %s, %s", pos.getX(), pos.getY(), pos.getZ()), true);
		return 1;
	}

	private static int fill(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
		ConversionMode mode = ConversionMode.fromName(StringArgument.getString(ctx, "mode"));
		BoundingBox area = BoundingBox.fromCorners(BlockPosArgument.getLoadedBlockPos(ctx, "from"), BlockPosArgument.getLoadedBlockPos(ctx, "to"));
		CommandSourceStack source = ctx.getSource();
		ServerLevel level = source.getLevel();
		int blockCount = area.getXSpan() * area.getYSpan() * area.getZSpan();
		int maxBlockModifications = level.getGameRules().get(GameRules.MAX_BLOCK_MODIFICATIONS);

		if (blockCount > maxBlockModifications)
			throw FillCommand.ERROR_AREA_TOO_LARGE.create(maxBlockModifications, blockCount);
		else {
			int blocksModified = 0;

			for (BlockPos pos : BlockPos.betweenClosed(area.minX(), area.minY(), area.minZ(), area.maxX(), area.maxY(), area.maxZ())) {
				BlockState state = level.getBlockState(pos);

				if (mode.convert(state, level, pos))
					blocksModified++;
			}

			if (blocksModified == 0)
				throw ERROR_FILL_FAILED.create();
			else {
				int finalBlocksModified = blocksModified;

				source.sendSuccess(() -> Component.translatableWithFallback("commands.securitycraft.convert.fill.success", "Successfully converted %s block(s)", finalBlocksModified), true);
				return blocksModified;
			}
		}
	}

	private enum ConversionMode implements StringRepresentable {
		REINFORCE("reinforce", (state, level, pos) -> {
			Block block = state.getBlock();

			if (IReinforcedBlock.VANILLA_TO_SECURITYCRAFT.containsKey(block)) {
				UniversalBlockReinforcerItem.convertStateWhileRetainingData(level, pos, ((IReinforcedBlock) IReinforcedBlock.VANILLA_TO_SECURITYCRAFT.get(block)).convertToReinforced(level, pos, state));
				return true;
			}

			return false;
		}),
		UNREINFORCE("unreinforce", (state, level, pos) -> {
			Block block = state.getBlock();

			if (IReinforcedBlock.SECURITYCRAFT_TO_VANILLA.containsKey(block)) {
				UniversalBlockReinforcerItem.convertStateWhileRetainingData(level, pos, ((IReinforcedBlock) block).convertToVanilla(level, pos, state));
				return true;
			}

			return false;
		}),
		PASSCODE_PROTECT("passcode_protect", (state, level, pos) -> {
			for (IPasscodeConvertible convertible : SecurityCraftAPI.getRegisteredPasscodeConvertibles()) {
				if (convertible.isUnprotectedBlock(state))
					return convertible.protect(null, level, pos);
			}

			return false;
		}),
		REMOVE_PASSCODE_PROTECTION("remove_passcode_protection", (state, level, pos) -> {
			for (IPasscodeConvertible convertible : SecurityCraftAPI.getRegisteredPasscodeConvertibles()) {
				if (convertible.isProtectedBlock(state))
					return convertible.unprotect(null, level, pos);
			}

			return false;
		});

		private final String id;
		private final TriPredicate<BlockState, Level, BlockPos> converter;

		ConversionMode(String id, TriPredicate<BlockState, Level, BlockPos> converter) {
			this.id = id;
			this.converter = converter;
		}

		public boolean convert(BlockState state, Level level, BlockPos pos) {
			return converter.test(state, level, pos);
		}

		@Override
		public String getSerializedName() {
			return id;
		}

		private static ConversionMode fromName(String modeName) throws CommandSyntaxException {
			for (ConversionMode mode : values()) {
				if (mode.getSerializedName().equals(modeName))
					return mode;
			}

			throw ERROR_INVALID_MODE.create(modeName);
		}
	}
}
