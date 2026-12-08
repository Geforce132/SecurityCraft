package net.geforcemods.securitycraft.misc;

import com.mojang.serialization.MapCodec;

import net.geforcemods.securitycraft.SCContent;
import net.geforcemods.securitycraft.api.IOwnable;
import net.geforcemods.securitycraft.items.UniversalBlockReinforcerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ReinforceBlockDispenseBehavior implements DispenseBehavior {
	public static final ReinforceBlockDispenseBehavior INSTANCE = new ReinforceBlockDispenseBehavior();
	public static final MapCodec<ReinforceBlockDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

	private ReinforceBlockDispenseBehavior() {
	}

	@Override
	public DispenseResult execute(BlockSource source, ItemStack dispensed) {
		BlockState state = source.state();

		if (state.is(SCContent.REINFORCED_DISPENSER)) {
			ServerLevel level = source.level();
			BlockPos modifyPos = source.pos().relative(state.getValue(DispenserBlock.FACING));
			BlockState modifyState = level.getBlockState(modifyPos);

			if (UniversalBlockReinforcerItem.convertBlock(modifyState, level, dispensed, modifyPos, null, ((IOwnable) source.blockEntity()).getOwner())) {
				dispensed.hurtAndBreak(1, level, null, i -> {});
				return DispenseResult.success(dispensed);
			}

			return DispenseResult.stoppingFailure(); //Do not drop the block reinforcer item when reinforcing could be performed, but there is no block to reinforce
		}

		return DispenseResult.failure();
	}

	@Override
	public MapCodec<ReinforceBlockDispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
