package net.geforcemods.securitycraft.mixin.datafix;

import java.util.Map;
import java.util.function.UnaryOperator;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.datafixers.schemas.Schema;

import net.minecraft.util.datafix.DataFixers;
import net.minecraft.util.datafix.fixes.FluidRenameFix;
import net.minecraft.util.filefix.FileFixerUpper.Builder;

/**
 * Renames fake fluids because flowing fluids got removed in 26.4
 */
@Mixin(DataFixers.class)
public class DataFixersMixin {
	@Shadow
	private static UnaryOperator<String> createRenamer(Map<String, String> map) {
		throw new UnsupportedOperationException("Calling shaded mixin method");
	}

	@Inject(method = "addFixers", at = @At("TAIL"))
	private static void securitycraft$fixFakeFluids(DataFixerBuilder fixerUpper, Builder fileFixerUpper, CallbackInfo ci, @Local(name = "v5123") Schema v5123) {
		//@formatter:off
		fixerUpper.addFixer(
				FluidRenameFix.create(
						v5123,
						"Remove SecurityCraft's fake flowing fluid types fix",
						createRenamer(Map.of(
								"securitycraft:flowing_fake_water", "securitycraft:fake_water",
								"securitycraft:flowing_fake_lava", "securitycraft:fake_lava"
						))
				)
		);
		//@formatter:on
	}
}
