/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.awt.Color;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class GuiButton
extends Gui {
    protected static final ResourceLocation buttonTextures = new ResourceLocation("textures/gui/widgets.png");
    protected int width;
    protected int height;
    public int xPosition;
    public int yPosition;
    public String displayString;
    public int id;
    public boolean enabled = true;
    public boolean visible = true;
    protected boolean hovered;

    public GuiButton(int buttonId, int x, int y, String buttonText) {
        this(buttonId, x, y, 200, 20, buttonText);
    }

    public GuiButton(int buttonId, int x, int y, int widthIn, int heightIn, String buttonText) {
        this.id = buttonId;
        this.xPosition = x;
        this.yPosition = y;
        this.width = widthIn;
        this.height = heightIn;
        this.displayString = buttonText;
    }

    public void drawButton(Minecraft mc, int mouseX, int mouseY) {
        if (!this.visible) {
            return;
        }
        this.hovered = mouseX >= this.xPosition && mouseY >= this.yPosition && mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
        float radius = 3.0f;
        int borderColor = this.enabled ? (this.hovered ? new Color(255, 255, 255, 210).getRGB() : new Color(255, 255, 255, 120).getRGB()) : new Color(120, 120, 120, 100).getRGB();
        RenderUtils.INSTANCE.drawRoundedBorder(this.xPosition, this.yPosition, this.xPosition + this.width, this.yPosition + this.height, 1.5f, borderColor, radius);
        if (this.enabled && this.hovered) {
            RenderUtils.INSTANCE.drawRoundedRect(this.xPosition, this.yPosition, this.xPosition + this.width, this.yPosition + this.height, new Color(255, 255, 255, 40).getRGB(), radius, RenderUtils.RoundedCorners.ALL);
        }
        this.mouseDragged(mc, mouseX, mouseY);
        AWTFontRenderer.Companion.setAssumeNonVolatile(true);
        FontRenderer font = mc.fontRendererObj;
        int textColor = this.enabled ? 0xE0E0E0 : 0xA0A0A0;
        font.drawStringWithShadow(this.displayString, (float)this.xPosition + (float)this.width / 2.0f - (float)font.getStringWidth(this.displayString) / 2.0f, (float)this.yPosition + (float)(this.height - 5) / 2.0f, textColor);
        AWTFontRenderer.Companion.setAssumeNonVolatile(false);
        GlStateManager.resetColor();
    }

    protected void mouseDragged(Minecraft mc, int mouseX, int mouseY) {
    }

    public void mouseReleased(int mouseX, int mouseY) {
    }

    public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
        return this.enabled && this.visible && mouseX >= this.xPosition && mouseY >= this.yPosition && mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
    }

    public boolean isMouseOver() {
        return this.hovered;
    }

    public void drawButtonForegroundLayer(int mouseX, int mouseY) {
    }

    public void playPressSound(SoundHandler soundHandlerIn) {
        soundHandlerIn.playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0f));
    }

    public int getButtonWidth() {
        return this.width;
    }

    public void setWidth(int widthIn) {
        this.width = widthIn;
    }

    protected int getHoverState(boolean mouseOver) {
        int i2 = 1;
        if (!this.enabled) {
            i2 = 0;
        } else if (mouseOver) {
            i2 = 2;
        }
        return i2;
    }
}

