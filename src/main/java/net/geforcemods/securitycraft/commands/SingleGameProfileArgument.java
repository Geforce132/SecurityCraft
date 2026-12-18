package net.geforcemods.securitycraft.commands;

import java.util.Collection;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.ParseContext;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.GameProfileArgument;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.server.players.NameAndId;

public class SingleGameProfileArgument extends GameProfileArgument {
	private static final SingleGameProfileArgument INSTANCE = new SingleGameProfileArgument();
	public static final SerializableArgument.Type<GameProfileArgument> TYPE = SerializableArgument.singletonType(INSTANCE);

	public static ArgumentType<Result> singleGameProfile() {
		return INSTANCE.toBrigadier();
	}

	@Override
	public SerializableArgument.Type<GameProfileArgument> type() {
		return TYPE;
	}

	public static NameAndId getGameProfile(CommandContext<CommandSourceStack> ctx, String name) throws CommandSyntaxException {
		return getGameProfiles(ctx, name).iterator().next();
	}

	@Override
	public Result parse(StringReader reader, ParseContext context) throws CommandSyntaxException {
		GameProfileArgument.Result result = super.parse(reader, context);

		if (result instanceof SelectorResult) {
			return source -> {
				Collection<NameAndId> profiles = result.getNames(source);

				if (profiles.size() > 1)
					throw EntityArgument.ERROR_NOT_SINGLE_PLAYER.create();
				else
					return profiles;
			};
		}
		else
			return result;
	}
}
