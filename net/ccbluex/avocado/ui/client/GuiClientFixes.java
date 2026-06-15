/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.special.ClientFixes;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiClientFixes;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "enabledButton", "Lnet/minecraft/client/gui/GuiButton;", "fmlButton", "proxyButton", "payloadButton", "customBrandButton", "resourcePackButton", "initGui", "", "actionPerformed", "button", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "keyTyped", "typedChar", "", "keyCode", "onGuiClosed", "Avocado"})
public final class GuiClientFixes
extends AbstractScreen {
    @NotNull
    private final GuiScreen prevGui;
    private GuiButton enabledButton;
    private GuiButton fmlButton;
    private GuiButton proxyButton;
    private GuiButton payloadButton;
    private GuiButton customBrandButton;
    private GuiButton resourcePackButton;

    public GuiClientFixes(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
    }

    @Override
    public void initGui() {
        this.enabledButton = this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 35, "AntiForge (" + (ClientFixes.INSTANCE.getFmlFixesEnabled() ? "On" : "Off") + ")"));
        this.fmlButton = this.unaryPlus(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 35 + 25, "Block FML (" + (ClientFixes.INSTANCE.getBlockFML() ? "On" : "Off") + ")"));
        this.proxyButton = this.unaryPlus(new GuiButton(3, this.width / 2 - 100, this.height / 4 + 35 + 50, "Block FML Proxy Packet (" + (ClientFixes.INSTANCE.getBlockProxyPacket() ? "On" : "Off") + ")"));
        this.payloadButton = this.unaryPlus(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 35 + 75, "Block Non-MC Payloads (" + (ClientFixes.INSTANCE.getBlockPayloadPackets() ? "On" : "Off") + ")"));
        this.customBrandButton = this.unaryPlus(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 35 + 100, "Brand (" + ClientFixes.INSTANCE.getClientBrand() + ")"));
        this.resourcePackButton = this.unaryPlus(new GuiButton(6, this.width / 2 - 100, this.height / 4 + 50 + 125, "Block Resource Pack Exploit (" + (ClientFixes.INSTANCE.getBlockResourcePackExploit() ? "On" : "Off") + ")"));
        this.unaryPlus(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 55 + 150 + 5, "Back"));
    }

    @Override
    public void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        switch (button.id) {
            case 1: {
                ClientFixes.INSTANCE.setFmlFixesEnabled(!ClientFixes.INSTANCE.getFmlFixesEnabled());
                GuiButton guiButton = this.enabledButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enabledButton");
                    guiButton = null;
                }
                guiButton.displayString = "AntiForge (" + (ClientFixes.INSTANCE.getFmlFixesEnabled() ? "On" : "Off") + ")";
                break;
            }
            case 2: {
                ClientFixes.INSTANCE.setBlockFML(!ClientFixes.INSTANCE.getBlockFML());
                GuiButton guiButton = this.fmlButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fmlButton");
                    guiButton = null;
                }
                guiButton.displayString = "Block FML (" + (ClientFixes.INSTANCE.getBlockFML() ? "On" : "Off") + ")";
                break;
            }
            case 3: {
                ClientFixes.INSTANCE.setBlockProxyPacket(!ClientFixes.INSTANCE.getBlockProxyPacket());
                GuiButton guiButton = this.proxyButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("proxyButton");
                    guiButton = null;
                }
                guiButton.displayString = "Block FML Proxy Packet (" + (ClientFixes.INSTANCE.getBlockProxyPacket() ? "On" : "Off") + ")";
                break;
            }
            case 4: {
                ClientFixes.INSTANCE.setBlockPayloadPackets(!ClientFixes.INSTANCE.getBlockPayloadPackets());
                GuiButton guiButton = this.payloadButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("payloadButton");
                    guiButton = null;
                }
                guiButton.displayString = "Block FML Payload Packets (" + (ClientFixes.INSTANCE.getBlockPayloadPackets() ? "On" : "Off") + ")";
                break;
            }
            case 5: {
                String[] stringArray = ClientFixes.INSTANCE.getPossibleBrands();
                List<String> brands = CollectionsKt.listOf(Arrays.copyOf(stringArray, stringArray.length));
                ClientFixes.INSTANCE.setClientBrand(brands.get((brands.indexOf(ClientFixes.INSTANCE.getClientBrand()) + 1) % brands.size()));
                GuiButton guiButton = this.customBrandButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("customBrandButton");
                    guiButton = null;
                }
                guiButton.displayString = "Brand (" + ClientFixes.INSTANCE.getClientBrand() + ")";
                break;
            }
            case 6: {
                ClientFixes.INSTANCE.setBlockResourcePackExploit(!ClientFixes.INSTANCE.getBlockResourcePackExploit());
                GuiButton guiButton = this.resourcePackButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourcePackButton");
                    guiButton = null;
                }
                guiButton.displayString = "Block Resource Pack Exploit (" + (ClientFixes.INSTANCE.getBlockResourcePackExploit() ? "On" : "Off") + ")";
                break;
            }
            case 0: {
                this.mc.displayGuiScreen(this.prevGui);
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawBackground(0);
        Fonts.INSTANCE.getFontBold180().drawCenteredString("Fixes", (float)this.width / 2.0f, (float)this.height / 8.0f + 5.0f, 0xFFFFFF, true);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) throws IOException {
        if (1 == keyCode) {
            this.mc.displayGuiScreen(this.prevGui);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void onGuiClosed() {
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
        super.onGuiClosed();
    }
}

