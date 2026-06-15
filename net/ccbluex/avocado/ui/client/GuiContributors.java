/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.Contributor;
import net.ccbluex.avocado.ui.client.GuiContributorsKt;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0014J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiContributors;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "selectedIndex", "", "initGui", "", "drawScreen", "mouseX", "mouseY", "partialTicks", "", "mouseClicked", "mouseButton", "actionPerformed", "button", "Lnet/minecraft/client/gui/GuiButton;", "keyTyped", "typedChar", "", "keyCode", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiContributors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiContributors.kt\nnet/ccbluex/avocado/ui/client/GuiContributors\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n47#2,3:116\n51#2,3:122\n1872#3,3:119\n1872#3,3:125\n*S KotlinDebug\n*F\n+ 1 GuiContributors.kt\nnet/ccbluex/avocado/ui/client/GuiContributors\n*L\n51#1:116,3\n51#1:122,3\n61#1:119,3\n94#1:125,3\n*E\n"})
public final class GuiContributors
extends AbstractScreen {
    @NotNull
    private final GuiScreen prevGui;
    private int selectedIndex;

    public GuiContributors(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
    }

    @Override
    public void initGui() {
        this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height - 30, "Back"));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            boolean bl = false;
            this.drawBackground(0);
            RenderUtils.INSTANCE.drawRect(5.0f, 40.0f, (float)this.width / 4.0f - 5.0f, (float)this.height - 40.0f, Integer.MIN_VALUE);
            RenderUtils.INSTANCE.drawRect((float)this.width / 4.0f, 40.0f, (float)this.width - 5.0f, (float)this.height - 40.0f, Integer.MIN_VALUE);
            Iterable $this$forEachIndexed$iv = GuiContributorsKt.access$getCONTRIBUTORS$p();
            boolean $i$f$forEachIndexed = false;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                void contributor;
                int n;
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Contributor contributor2 = (Contributor)item$iv;
                int index = n;
                boolean bl2 = false;
                int y = 50 + index * 20;
                int color = index == this.selectedIndex ? new Color(100, 200, 100).getRGB() : Color.WHITE.getRGB();
                Fonts.INSTANCE.getFontProductSans45().drawCenteredString(contributor.getName(), (float)this.width / 8.0f, y, color, true);
            }
            Contributor selected = (Contributor)GuiContributorsKt.access$getCONTRIBUTORS$p().get(this.selectedIndex);
            float x = (float)(this.width / 4) + 10.0f;
            int y = 50;
            Fonts.INSTANCE.getFontProductSans45().drawString("\u00a7a" + selected.getName(), x, y, Color.WHITE.getRGB(), true);
            Fonts.INSTANCE.getFontProductSans40().drawString("\u00a77Role: \u00a7e" + selected.getRole(), x, y += Fonts.INSTANCE.getFontProductSans45().getFontHeight() + 4, Color.WHITE.getRGB(), true);
            Fonts.INSTANCE.getFontProductSans40().drawString("\u00a77Contributions:", x, y += Fonts.INSTANCE.getFontProductSans40().getFontHeight() + 8, Color.WHITE.getRGB(), true);
            y += Fonts.INSTANCE.getFontProductSans40().getFontHeight() + 4;
            for (String contribution : selected.getContributions()) {
                Fonts.INSTANCE.getFontProductSans40().drawString("\u00a7a- \u00a7f" + contribution, x + 5.0f, y, Color.WHITE.getRGB(), true);
                y += Fonts.INSTANCE.getFontProductSans40().getFontHeight() + 2;
            }
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString(LanguageKt.translationMenu("contributors", new Object[0]), (float)this.width / 2.0f, 6.0f, 0xFFFFFF);
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        Iterable $this$forEachIndexed$iv = GuiContributorsKt.access$getCONTRIBUTORS$p();
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Contributor cfr_ignored_0 = (Contributor)item$iv;
            int index = n;
            boolean bl = false;
            int y = 50 + index * 20;
            boolean bl2 = 5 <= mouseX ? mouseX <= this.width / 4 - 5 : false;
            if (!bl2) continue;
            boolean bl3 = y <= mouseY ? mouseY <= y + 20 : false;
            if (!bl3) continue;
            this.selectedIndex = index;
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (button.id == 1) {
            this.mc.displayGuiScreen(this.prevGui);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        switch (keyCode) {
            case 1: {
                this.mc.displayGuiScreen(this.prevGui);
                break;
            }
            case 200: {
                this.selectedIndex = (this.selectedIndex - 1 + GuiContributorsKt.access$getCONTRIBUTORS$p().size()) % GuiContributorsKt.access$getCONTRIBUTORS$p().size();
                break;
            }
            case 208: {
                this.selectedIndex = (this.selectedIndex + 1) % GuiContributorsKt.access$getCONTRIBUTORS$p().size();
                break;
            }
            default: {
                super.keyTyped(typedChar, keyCode);
            }
        }
    }
}

