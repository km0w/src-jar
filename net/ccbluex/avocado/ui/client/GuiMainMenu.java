/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.GuiClientConfiguration;
import net.ccbluex.avocado.ui.client.GuiContributors;
import net.ccbluex.avocado.ui.client.GuiModsMenu;
import net.ccbluex.avocado.ui.client.GuiServerStatus;
import net.ccbluex.avocado.ui.client.altmanager.GuiAltManager;
import net.ccbluex.avocado.ui.client.fontmanager.GuiFontManager;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.resources.I18n;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0014J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0005H\u0016\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiMainMenu;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "<init>", "()V", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "mouseClicked", "mouseButton", "actionPerformed", "button", "Lnet/minecraft/client/gui/GuiButton;", "handleMouseInput", "Avocado"})
public final class GuiMainMenu
extends AbstractScreen {
    @Override
    public void initGui() {
        int defaultHeight = this.height / 4 + 48;
        int baseCol1 = this.width / 2 - 100;
        int baseCol2 = this.width / 2 + 2;
        this.unaryPlus(new GuiButton(100, baseCol1, defaultHeight + 24, 98, 20, LanguageKt.translationMenu("altManager", new Object[0])));
        this.unaryPlus(new GuiButton(103, baseCol2, defaultHeight + 24, 98, 20, LanguageKt.translationMenu("mods", new Object[0])));
        this.unaryPlus(new GuiButton(109, baseCol1, defaultHeight + 48, 98, 20, LanguageKt.translationMenu("fontManager", new Object[0])));
        this.unaryPlus(new GuiButton(102, baseCol2, defaultHeight + 48, 98, 20, LanguageKt.translationMenu("configuration", new Object[0])));
        this.unaryPlus(new GuiButton(101, baseCol1, defaultHeight + 72, 98, 20, LanguageKt.translationMenu("serverStatus", new Object[0])));
        this.unaryPlus(new GuiButton(108, baseCol2, defaultHeight + 72, 98, 20, LanguageKt.translationMenu("contributors", new Object[0])));
        this.unaryPlus(new GuiButton(1, baseCol1, defaultHeight, 98, 20, I18n.format("menu.singleplayer", new Object[0])));
        this.unaryPlus(new GuiButton(2, baseCol2, defaultHeight, 98, 20, I18n.format("menu.multiplayer", new Object[0])));
        this.unaryPlus(new GuiButton(0, baseCol1, defaultHeight + 96, 98, 20, I18n.format("menu.options", new Object[0])));
        this.unaryPlus(new GuiButton(4, baseCol2, defaultHeight + 96, 98, 20, I18n.format("menu.quit", new Object[0])));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawBackground(0);
        Fonts.INSTANCE.getFontBold180().drawCenteredString("Avocado", (float)this.width / 2.0f, (float)this.height / 8.0f, 0xFFFFFF, true);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        switch (button.id) {
            case 0: {
                this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
                break;
            }
            case 1: {
                this.mc.displayGuiScreen(new GuiSelectWorld(this));
                break;
            }
            case 2: {
                this.mc.displayGuiScreen(new GuiMultiplayer(this));
                break;
            }
            case 4: {
                this.mc.shutdown();
                break;
            }
            case 100: {
                this.mc.displayGuiScreen(new GuiAltManager(this));
                break;
            }
            case 101: {
                this.mc.displayGuiScreen(new GuiServerStatus(this));
                break;
            }
            case 102: {
                this.mc.displayGuiScreen(new GuiClientConfiguration(this));
                break;
            }
            case 103: {
                this.mc.displayGuiScreen(new GuiModsMenu(this));
                break;
            }
            case 108: {
                this.mc.displayGuiScreen(new GuiContributors(this));
                break;
            }
            case 109: {
                this.mc.displayGuiScreen(new GuiFontManager(this));
            }
        }
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
    }
}

