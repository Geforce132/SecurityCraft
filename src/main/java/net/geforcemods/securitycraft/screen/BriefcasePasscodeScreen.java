package net.geforcemods.securitycraft.screen;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.platform.InputConstants;

import net.geforcemods.securitycraft.ClientHandler;
import net.geforcemods.securitycraft.SCContent;
import net.geforcemods.securitycraft.SecurityCraft;
import net.geforcemods.securitycraft.misc.StillValid;
import net.geforcemods.securitycraft.network.server.CheckBriefcasePasscode;
import net.geforcemods.securitycraft.network.server.SetBriefcasePasscodeAndOwner;
import net.geforcemods.securitycraft.util.PlayerUtils;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.CommonColors;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public class BriefcasePasscodeScreen extends Screen implements StillValid {
	public static final String UP_ARROW = "\u2191";
	public static final String RIGHT_ARROW = "\u2192";
	public static final String DOWN_ARROW = "\u2193";
	private static final Identifier TEXTURE = SecurityCraft.resLoc("textures/gui/container/blank.png");
	private final boolean isSetup;
	private int imageWidth = 176;
	private int imageHeight = 166;
	private int leftPos;
	private int topPos;
	private EditBox[] keycodeTextboxes = new EditBox[4];
	private int[] digits = {
			0, 0, 0, 0
	};

	public BriefcasePasscodeScreen(Component title, boolean isSetup) {
		super(title);
		this.isSetup = isSetup;
	}

	@Override
	public void init() {
		super.init();

		leftPos = (width - imageWidth) / 2;
		topPos = (height - imageHeight) / 2;

		for (int i = 0; i < 4; i++) {
			final int id = i;

			addRenderableWidget(Button.builder(Component.literal(UP_ARROW), b -> keycodeButtonClicked(id)).pos(width / 2 - 40 + (i * 20), height / 2 - 52).size(20, 20).build());
			addRenderableWidget(Button.builder(Component.literal(DOWN_ARROW), b -> keycodeButtonClicked(4 + id)).pos(width / 2 - 40 + (i * 20), height / 2).size(20, 20).build());
			//Should not be accessible by the player
			//TODO: true? ^
			keycodeTextboxes[i] = addRenderableWidget(new EditBox(font, (width / 2 - 37) + (i * 20), height / 2 - 22, 14, 12, Component.empty()) {
				@Override
				public @Nullable ComponentPath nextFocusPath(FocusNavigationEvent navigationEvent) {
					return null;
				}

				@Override
				public boolean isFocused() {
					return false;
				}

				@Override
				public boolean shouldTakeFocusAfterInteraction() {
					return false;
				}
			});
			keycodeTextboxes[i].setMaxLength(1);
			keycodeTextboxes[i].setValue("0");
		}

		addRenderableWidget(Button.builder(Component.literal(RIGHT_ARROW), this::continueButtonClicked).pos((width / 2 + 42), height / 2 - 26).size(20, 20).build());
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics) {
		super.extractRenderState(guiGraphics);
		guiGraphics.text(font, title, width / 2 - font.width(title) / 2, topPos + 6, CommonColors.DARK_GRAY, false);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics) {
		extractTransparentBackground(guiGraphics);
		guiGraphics.blit(GuiPipeline.TEXTURED, TEXTURE, leftPos, topPos, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		if (minecraft.options.keyInventory.isActiveAndMatches(InputConstants.getKey(event))) {
			onClose();
			return true;
		}

		return super.keyPressed(event);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	private void continueButtonClicked(Button button) {
		ItemStack briefcase = PlayerUtils.getItemStackFromAnyHand(ClientHandler.getClientPlayer(), SCContent.BRIEFCASE.get());

		if (!briefcase.isEmpty()) {
			String passcode = digits[0] + "" + digits[1] + "" + digits[2] + "" + digits[3];

			if (isSetup) {
				ClientPacketDistributor.sendToServer(new SetBriefcasePasscodeAndOwner(passcode));
				ClientHandler.displayBriefcasePasscodeScreen(briefcase.getHoverName());
			}
			else
				ClientPacketDistributor.sendToServer(new CheckBriefcasePasscode(passcode));
		}
	}

	private void keycodeButtonClicked(int id) {
		int index = id % 4;

		//java's modulo operator % does not handle negative numbers like it should for some reason, so floorMod needs to be used
		digits[index] = Math.floorMod((id > 3 ? --digits[index] : ++digits[index]), 10);
		keycodeTextboxes[index].setValue(String.valueOf(digits[index]));
	}

	@Override
	public boolean stillValid(Player player) {
		return !PlayerUtils.getItemStackFromAnyHand(player, SCContent.BRIEFCASE.get()).isEmpty();
	}
}
