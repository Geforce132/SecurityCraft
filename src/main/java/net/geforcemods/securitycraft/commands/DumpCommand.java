package net.geforcemods.securitycraft.commands;

import java.lang.reflect.Field;
import java.util.Locale;
import java.util.Map;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.geforcemods.securitycraft.SCContent;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.util.Util;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DumpCommand {
	private static final DynamicCommandExceptionType ERROR_REGISTRY_NOT_FOUND = new DynamicCommandExceptionType(registry -> Component.translatableWithFallback("commands.securitycraft.dump.notFound", "SecurityCraft has nothing registered to \"%s\".", registry));
	private static final Map<String, DeferredRegister<?>> REGISTRIES = Util.make(() -> {
		Map<String, DeferredRegister<?>> map = new Object2ObjectArrayMap<>();

		for (Field field : SCContent.class.getFields()) {
			try {
				Object object = field.get(null);

				if (!(object instanceof DeferredRegister))
					return map;

				map.put(field.getName().toLowerCase(Locale.ROOT), (DeferredRegister<?>) object);
			}
			catch (IllegalArgumentException | IllegalAccessException e) {
				e.printStackTrace();
			}
		}

		return map;
	});
	private static final SuggestionProvider<CommandSourceStack> SUGGEST_REGISTRIES = SuggestionProviders.serverOnly((_, _, builder) -> SuggestionContext.suggest(REGISTRIES.keySet(), builder));

	private DumpCommand() {}

	public static ArgumentBuilder<CommandSourceStack, ?> register() {
		//@formatter:off
		return Commands.literal("dump")
				.then(Commands.argument("registry", StringArgument.word())
						.suggests(SUGGEST_REGISTRIES)
						.executes(ctx -> { //@formatter:on
							String registry = StringArgument.getString(ctx, "registry");

							if (!REGISTRIES.containsKey(registry))
								throw ERROR_REGISTRY_NOT_FOUND.create(registry);

							CommandSourceStack source = ctx.getSource();
							final String lineSeparator = System.lineSeparator();
							final String finalResult;
							final var registryObjects = REGISTRIES.get(registry).getEntries();
							String result = "";

							for (DeferredHolder<?, ?> ro : registryObjects) {
								result += ro.getId().toString() + lineSeparator;
							}

							finalResult = result.substring(0, result.lastIndexOf(lineSeparator));

							if (source.isPlayer()) {
								source.sendSuccess(() -> Component.literal("[") //@formatter:off
									.append(Component.literal("SecurityCraft").withStyle(ChatFormatting.GOLD))
									.append(Component.literal("] "))
									.append(Component.translatable("commands.securitycraft.dump.result", registryObjects.size())
											.withStyle(style -> style
													.withHoverEvent(new HoverEvent.ShowText(Component.literal(registry)))
													.withClickEvent(new ClickEvent.CopyToClipboard(finalResult)))), true);
								//@formatter:on
							}
							else
								source.sendSuccess(() -> Component.literal(finalResult), true);

							return 0;
						}));
	}
}
