/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import java.awt.Color;
import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.I18n;
import net.minecraft.event.ClickEvent;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import org.lwjgl.input.Keyboard;

public class GuiEditSign
extends GuiScreen {
    private TileEntitySign tileSign;
    private int updateCounter;
    private int editLine;
    private GuiButton doneBtn;
    private boolean enabled;
    private GuiButton toggleButton;
    private GuiTextField signCommand1;
    private GuiTextField signCommand2;
    private GuiTextField signCommand3;
    private GuiTextField signCommand4;

    public GuiEditSign(TileEntitySign teSign) {
        this.tileSign = teSign;
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        Keyboard.enableRepeatEvents(true);
        this.doneBtn = new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120, I18n.format("gui.done", new Object[0]));
        this.buttonList.add(this.doneBtn);
        this.toggleButton = new GuiButton(1, this.width / 2 - 100, this.height / 4 + 145, this.enabled ? "Disable Formatting codes" : "Enable Formatting codes");
        this.buttonList.add(this.toggleButton);
        this.signCommand1 = new GuiTextField(0, this.fontRendererObj, this.width / 2 - 100, this.height - 15, 200, 10);
        this.signCommand2 = new GuiTextField(1, this.fontRendererObj, this.width / 2 - 100, this.height - 30, 200, 10);
        this.signCommand3 = new GuiTextField(2, this.fontRendererObj, this.width / 2 - 100, this.height - 45, 200, 10);
        this.signCommand4 = new GuiTextField(3, this.fontRendererObj, this.width / 2 - 100, this.height - 60, 200, 10);
        this.signCommand1.setText("");
        this.signCommand2.setText("");
        this.signCommand3.setText("");
        this.signCommand4.setText("");
        this.tileSign.setEditable(false);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        NetHandlerPlayClient nethandlerplayclient = this.mc.getNetHandler();
        if (nethandlerplayclient != null) {
            nethandlerplayclient.addToSendQueue(new C12PacketUpdateSign(this.tileSign.getPos(), this.tileSign.signText));
        }
        this.tileSign.setEditable(true);
    }

    @Override
    public void updateScreen() {
        ++this.updateCounter;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (!button.enabled) {
            return;
        }
        switch (button.id) {
            case 0: {
                if (!this.signCommand1.getText().isEmpty()) {
                    this.tileSign.signText[0].setChatStyle(new ChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, this.signCommand1.getText())));
                }
                if (!this.signCommand2.getText().isEmpty()) {
                    this.tileSign.signText[1].setChatStyle(new ChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, this.signCommand2.getText())));
                }
                if (!this.signCommand3.getText().isEmpty()) {
                    this.tileSign.signText[2].setChatStyle(new ChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, this.signCommand3.getText())));
                }
                if (!this.signCommand4.getText().isEmpty()) {
                    this.tileSign.signText[3].setChatStyle(new ChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, this.signCommand4.getText())));
                }
                this.tileSign.markDirty();
                this.mc.displayGuiScreen(null);
                break;
            }
            case 1: {
                this.enabled = !this.enabled;
                this.toggleButton.displayString = this.enabled ? "Disable Formatting codes" : "Enable Formatting codes";
            }
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        this.signCommand1.textboxKeyTyped(typedChar, keyCode);
        this.signCommand2.textboxKeyTyped(typedChar, keyCode);
        this.signCommand3.textboxKeyTyped(typedChar, keyCode);
        this.signCommand4.textboxKeyTyped(typedChar, keyCode);
        if (this.signCommand1.isFocused() || this.signCommand2.isFocused() || this.signCommand3.isFocused() || this.signCommand4.isFocused()) {
            return;
        }
        if (keyCode == 200) {
            this.editLine = this.editLine - 1 & 3;
        }
        if (keyCode == 208 || keyCode == 28 || keyCode == 156) {
            this.editLine = this.editLine + 1 & 3;
        }
        Object s = this.tileSign.signText[this.editLine].getUnformattedText();
        if (keyCode == 14 && ((String)s).length() > 0) {
            s = ((String)s).substring(0, ((String)s).length() - 1);
        }
        if ((ChatAllowedCharacters.isAllowedCharacter(typedChar) || this.enabled && typedChar == '\u00a7') && this.fontRendererObj.getStringWidth((String)s + typedChar) <= 90) {
            s = (String)s + typedChar;
        }
        this.tileSign.signText[this.editLine] = new ChatComponentText((String)s);
        if (keyCode == 1) {
            this.actionPerformed(this.doneBtn);
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        this.signCommand1.mouseClicked(mouseX, mouseY, mouseButton);
        this.signCommand2.mouseClicked(mouseX, mouseY, mouseButton);
        this.signCommand3.mouseClicked(mouseX, mouseY, mouseButton);
        this.signCommand4.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("sign.edit", new Object[0]), this.width / 2, 40, 0xFFFFFF);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.pushMatrix();
        GlStateManager.translate(this.width / 2, 0.0f, 50.0f);
        float f = 93.75f;
        GlStateManager.scale(-f, -f, -f);
        GlStateManager.rotate(180.0f, 0.0f, 1.0f, 0.0f);
        Block block = this.tileSign.getBlockType();
        if (block == Blocks.standing_sign) {
            float f1 = (float)(this.tileSign.getBlockMetadata() * 360) / 16.0f;
            GlStateManager.rotate(f1, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -1.0625f, 0.0f);
        } else {
            int i2 = this.tileSign.getBlockMetadata();
            float f2 = 0.0f;
            if (i2 == 2) {
                f2 = 180.0f;
            }
            if (i2 == 4) {
                f2 = 90.0f;
            }
            if (i2 == 5) {
                f2 = -90.0f;
            }
            GlStateManager.rotate(f2, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -1.0625f, 0.0f);
        }
        if (this.updateCounter / 6 % 2 == 0) {
            this.tileSign.lineBeingEdited = this.editLine;
        }
        TileEntityRendererDispatcher.instance.renderTileEntityAt(this.tileSign, -0.5, -0.75, -0.5, 0.0f);
        this.tileSign.lineBeingEdited = -1;
        GlStateManager.popMatrix();
        this.fontRendererObj.drawString("\u00a7c\u00a7lCommands \u00a77(\u00a7f\u00a7l1.8\u00a77)", this.width / 2 - 100, this.height - 75, Color.WHITE.getRGB());
        this.signCommand1.drawTextBox();
        this.signCommand2.drawTextBox();
        this.signCommand3.drawTextBox();
        this.signCommand4.drawTextBox();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}

