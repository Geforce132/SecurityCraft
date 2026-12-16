package net.geforcemods.securitycraft;

import net.geforcemods.securitycraft.items.properties.HitCheck;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = SecurityCraft.MODID, dist = Dist.CLIENT)
public class SecurityCraftClient {
	public SecurityCraftClient(IEventBus modEventBus, ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
		container.registerConfig(ModConfig.Type.CLIENT, ConfigHandler.CLIENT_SPEC);
		HitCheck.bootstrap();
		ClientSCContent.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPES.register(modEventBus);
		ClientSCContent.SELECT_ITEM_MODEL_PROPERTY_TYPES.register(modEventBus);
		ClientSCContent.SPECIAL_MODEL_RENDERER_TYPES.register(modEventBus);
		ClientSCContent.ITEM_TINT_SOURCE_TYPES.register(modEventBus);
		ClientSCContent.MENU_SCREENS.register(modEventBus);
		ClientSCContent.ENTITY_RENDERERS.register(modEventBus);
		ClientSCContent.BLOCK_ENTITY_RENDERERS.register(modEventBus);
		ClientSCContent.PARTICLE_PROVIDERS.register(modEventBus);
	}
}
