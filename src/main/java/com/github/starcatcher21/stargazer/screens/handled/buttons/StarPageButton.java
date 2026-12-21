package com.github.starcatcher21.stargazer.screens.handled.buttons;

import com.github.starcatcher21.stargazer.Stargazer;
//? if fabric {
/*import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
*///? }
//? if >= 26.1.2 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
*///? } else {
import net.minecraft.client.gui.GuiGraphics;
//? }
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;

//? if fabric {
/*@Environment(EnvType.CLIENT)
*///? }
public class StarPageButton extends Button {
    private static final ResourceLocation PAGE_FORWARD_HIGHLIGHTED_SPRITE =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "widget/page_forward_highlighted");
    private static final ResourceLocation PAGE_FORWARD_SPRITE =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "widget/page_forward");
    private static final ResourceLocation PAGE_BACKWARD_HIGHLIGHTED_SPRITE =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "widget/page_backward_highlighted");
    private static final ResourceLocation PAGE_BACKWARD_SPRITE =ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, "widget/page_backward");
    private static final Component PAGE_BUTTON_NEXT = Component.translatable("book.page_button.next");
    private static final Component PAGE_BUTTON_PREVIOUS = Component.translatable("book.page_button.previous");
    private final boolean isForward;
    private final boolean playTurnSound;

    public StarPageButton(final int x, final int y, final boolean isForward, final OnPress onPress, final boolean playTurnSound) {
        super(x, y, 23, 13, isForward ? PAGE_BUTTON_NEXT : PAGE_BUTTON_PREVIOUS, onPress, DEFAULT_NARRATION);
        this.isForward = isForward;
        this.playTurnSound = playTurnSound;
    }

    //? if >= 26.1.2 {
    /*@Override
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        ResourceLocation sprite;
        if (this.isForward) {
            sprite = this.isHoveredOrFocused() ? PAGE_FORWARD_HIGHLIGHTED_SPRITE : PAGE_FORWARD_SPRITE;
        } else {
            sprite = this.isHoveredOrFocused() ? PAGE_BACKWARD_HIGHLIGHTED_SPRITE : PAGE_BACKWARD_SPRITE;
        }

        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, this.getX(), this.getY(), 23, 13);
    }
    *///? } else {
    public void renderWidget(GuiGraphics arg, int i, int j, float f) {
        ResourceLocation resourceLocation;
        if (this.isForward) {
            resourceLocation = this.isHoveredOrFocused() ? PAGE_FORWARD_HIGHLIGHTED_SPRITE : PAGE_FORWARD_SPRITE;
        } else {
            resourceLocation = this.isHoveredOrFocused() ? PAGE_BACKWARD_HIGHLIGHTED_SPRITE : PAGE_BACKWARD_SPRITE;
        }

        arg.blitSprite(resourceLocation, this.getX(), this.getY(), 23, 13);
    }
    //? }

    @Override
    public void playDownSound(final SoundManager soundManager) {
        if (this.playTurnSound) {
            soundManager.play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1.0F));
        }
    }

    //? if >= 26.1.2 {
    /*@Override
    public boolean shouldTakeFocusAfterInteraction() {
        return false;
    }
    *///? }
}

