package net.geforcemods.securitycraft.mixin.camera;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.geforcemods.securitycraft.entity.camera.FrameFeedHandler;
import net.minecraft.core.SectionPos;

/**
 * Warning: Probably hacky. Prevents chunks flickering in the player's view which are outside a currently captured camera's view
 */
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager")
public class RenderSectionManagerMixin {
	@Inject(method = "isOutOfGraph", at = @At("HEAD"), cancellable = true)
	private void securitycraft$hackyPreventFlicker(SectionPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (FrameFeedHandler.isCapturingCamera())
			cir.setReturnValue(true);
	}
}
