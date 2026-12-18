package net.geforcemods.securitycraft.items;

import net.geforcemods.securitycraft.entity.AbstractSecuritySeaBoat;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class SecuritySeaBoatItem extends BoatItem {
	public SecuritySeaBoatItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.ANY);

		if (!level.getFluidState(hitResult.getBlockPos()).is(FluidTags.LAVA))
			return super.use(level, player, hand);
		else
			return InteractionResult.FAIL;
	}

	@Override
	public AbstractBoat getBoat(Level level, HitResult hitResult, ItemStack stack, Player player) {
		AbstractBoat boat = super.getBoat(level, hitResult, stack, player);

		if (boat instanceof AbstractSecuritySeaBoat securitySeaBoat)
			securitySeaBoat.setOwner(player);

		return boat;
	}
}
