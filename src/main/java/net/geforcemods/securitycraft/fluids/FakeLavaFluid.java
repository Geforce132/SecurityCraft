package net.geforcemods.securitycraft.fluids;

import net.geforcemods.securitycraft.SCContent;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.LavaFluid;

public class FakeLavaFluid extends LavaFluid {
	public FakeLavaFluid(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean canConvertToSource(ServerLevel level) {
		return level.getGameRules().get(SCContent.FAKE_LAVA_SOURCE_CONVERSION.get());
	}

	@Override
	protected void entityInside(Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier) {}

	@Override
	public BlockState createLegacyBlock(FluidState state) {
		return SCContent.FAKE_LAVA_BLOCK.get().defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
	}

	@Override
	protected float getExplosionResistance() {
		return 100.0F;
	}
}