package net.geforcemods.securitycraft.screen.components;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class ItemStacksDisplay extends AbstractWidget {
	private static final int DISPLAY_LENGTH = 20;
	private final Minecraft minecraft;
	private final int x;
	private final int y;
	private List<ItemStack> stacks = new ArrayList<>();
	private int currentRenderingStack = 0;
	private float ticksToChange = DISPLAY_LENGTH;

	public ItemStacksDisplay(Minecraft minecraft, int x, int y, int width, int height) {
		super(x, y, width, height, Component.empty());
		this.minecraft = minecraft;
		this.x = x;
		this.y = y;
	}

	@Override
	public void extractWidgetRenderState(GuiGraphicsExtractor guiGraphics) {
		if (stacks == null)
			return;

		if (currentRenderingStack >= 0 && currentRenderingStack < stacks.size())
			guiGraphics.item(stacks.get(currentRenderingStack), x, y);
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput output) {
		ItemStack currentStack = getCurrentStack();

		if (!currentStack.isEmpty())
			output.add(NarratedElementType.TITLE, Component.translatable("narration.item", currentStack.getHoverName()));
	}

	@Override
	protected void extractTooltipForNextRenderPass(GuiGraphicsExtractor graphics) {
		if (isHovered() || isFocused() && minecraft.getLastInputType().isKeyboard()) {
			ItemStack currentStack = getCurrentStack();

			setTooltip(Tooltip.createForItem(Screen.getTooltipFromItem(minecraft, currentStack), currentStack));
		}

		super.extractTooltipForNextRenderPass(graphics);
	}

	@Override
	public Component getMessage() {
		return getCurrentStack().getHoverName();
	}

	public void tick() {
		if (!Minecraft.getInstance().hasShiftDown() && --ticksToChange <= 0) {
			changeRenderingStack(1);
			ticksToChange = DISPLAY_LENGTH;
		}
	}

	public void setStacks(List<ItemStack> stacks) {
		if (stacks == null)
			stacks = List.of();

		this.stacks = stacks;
		currentRenderingStack = 0;
		ticksToChange = DISPLAY_LENGTH;
	}

	public ItemStack getCurrentStack() {
		if (stacks != null)
			return currentRenderingStack >= 0 && currentRenderingStack < stacks.size() && !stacks.isEmpty() ? stacks.get(currentRenderingStack) : ItemStack.EMPTY;
		else
			return ItemStack.EMPTY;
	}

	public void changeRenderingStack(double direction) {
		if (stacks == null)
			currentRenderingStack = 0;
		else {
			int size = stacks.size();

			currentRenderingStack += Math.signum(direction);

			if (currentRenderingStack < 0)
				currentRenderingStack = size - 1;
			else if (currentRenderingStack >= size)
				currentRenderingStack = 0;
		}
	}
}
