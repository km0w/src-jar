/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.ui.client.ButtonData;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0002=>B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\rH\u0002J&\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\rJ\u0018\u0010.\u001a\u00020)2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\rH\u0002J(\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\rH\u0002J \u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020#H\u0002J\u0010\u00104\u001a\u00020)2\u0006\u00105\u001a\u00020\rH\u0002J(\u00106\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0002J\u001e\u00109\u001a\u00020)2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010:\u001a\u00020\rJ\u000e\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020#0\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006?"}, d2={"Lnet/ccbluex/avocado/ui/client/PopupScreen;", "", "title", "", "message", "buttons", "", "Lnet/ccbluex/avocado/ui/client/ButtonData;", "onClose", "Ljava/lang/Runnable;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Runnable;)V", "backgroundColor", "", "borderColor", "buttonColor", "buttonHoverColor", "dismissButtonColor", "dismissButtonHoverColor", "textColor", "buttonWidth", "buttonHeight", "popupWidth", "popupHeight", "x", "y", "messageYOffset", "fontHeight", "scrollOffset", "buttonRects", "", "Lnet/ccbluex/avocado/ui/client/PopupScreen$Rect;", "dismissButtonRect", "buttonAnimations", "", "", "dismissButtonAnimation", "wrapText", "text", "maxWidth", "drawScreen", "", "screenWidth", "screenHeight", "mouseX", "mouseY", "drawDismissButton", "drawButtons", "interpolateColor", "color1", "color2", "factor", "drawScrollBar", "totalMessageHeight", "setupScissorBox", "width", "height", "mouseClicked", "mouseButton", "handleMouseWheel", "amount", "Builder", "Rect", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPopupScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopupScreen.kt\nnet/ccbluex/avocado/ui/client/PopupScreen\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,312:1\n381#2,7:313\n*S KotlinDebug\n*F\n+ 1 PopupScreen.kt\nnet/ccbluex/avocado/ui/client/PopupScreen\n*L\n202#1:313,7\n*E\n"})
public final class PopupScreen {
    @NotNull
    private final String title;
    @NotNull
    private final String message;
    @NotNull
    private final List<ButtonData> buttons;
    @NotNull
    private final Runnable onClose;
    private final int backgroundColor;
    private final int borderColor;
    private final int buttonColor;
    private final int buttonHoverColor;
    private final int dismissButtonColor;
    private final int dismissButtonHoverColor;
    private final int textColor;
    private int buttonWidth;
    private int buttonHeight;
    private int popupWidth;
    private int popupHeight;
    private int x;
    private int y;
    private final int messageYOffset;
    private final int fontHeight;
    private int scrollOffset;
    @NotNull
    private final List<Rect> buttonRects;
    @Nullable
    private Rect dismissButtonRect;
    @NotNull
    private final Map<Integer, Float> buttonAnimations;
    private float dismissButtonAnimation;

    public PopupScreen(@NotNull String title, @NotNull String message, @NotNull List<ButtonData> buttons, @NotNull Runnable onClose) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.title = title;
        this.message = message;
        this.buttons = buttons;
        this.onClose = onClose;
        this.backgroundColor = new Color(32, 32, 32, 220).getRGB();
        this.borderColor = new Color(64, 64, 64, 255).getRGB();
        this.buttonColor = new Color(48, 48, 48, 255).getRGB();
        this.buttonHoverColor = new Color(64, 64, 64, 255).getRGB();
        this.dismissButtonColor = new Color(200, 0, 0, 180).getRGB();
        this.dismissButtonHoverColor = new Color(255, 0, 0, 220).getRGB();
        this.textColor = new Color(255, 255, 255, 255).getRGB();
        this.buttonWidth = 100;
        this.buttonHeight = 20;
        this.popupWidth = 300;
        this.popupHeight = 200;
        this.messageYOffset = 50;
        this.fontHeight = Fonts.INSTANCE.getFontProductSans40().getFontHeight();
        this.buttonRects = new ArrayList();
        this.buttonAnimations = new LinkedHashMap();
    }

    private final List<String> wrapText(String text, int maxWidth) {
        List lines = new ArrayList();
        Sequence<String> paragraphs = StringsKt.lineSequence(text);
        Iterator<String> iterator2 = paragraphs.iterator();
        while (iterator2.hasNext()) {
            String paragraph = iterator2.next();
            if (StringsKt.isBlank(paragraph)) {
                lines.add("");
                continue;
            }
            String[] stringArray = new String[]{" "};
            List words = StringsKt.split$default((CharSequence)paragraph, stringArray, false, 0, 6, null);
            String currentLine = "";
            for (String word : words) {
                String tempLine = ((CharSequence)currentLine).length() == 0 ? word : currentLine + " " + word;
                int width = Fonts.INSTANCE.getFontProductSans40().getStringWidth(tempLine);
                if (width > maxWidth && ((CharSequence)currentLine).length() > 0) {
                    lines.add(currentLine);
                    currentLine = word;
                    continue;
                }
                currentLine = tempLine;
            }
            if (!(((CharSequence)currentLine).length() > 0)) continue;
            lines.add(currentLine);
        }
        return lines;
    }

    public final void drawScreen(int screenWidth, int screenHeight, int mouseX, int mouseY) {
        this.x = (screenWidth - this.popupWidth) / 2;
        this.y = (screenHeight - this.popupHeight) / 2;
        Gui.drawRect(0, 0, screenWidth, screenHeight, new Color(0, 0, 0, 200).getRGB());
        RenderUtils.INSTANCE.drawRoundedBorderRect(this.x, this.y, this.x + this.popupWidth, this.y + this.popupHeight, 5.0f, this.backgroundColor, this.borderColor, 3.0f);
        Fonts.INSTANCE.getFontExtraBold40().drawCenteredString(this.title, screenWidth / 2, this.y + 15, this.textColor, true);
        this.drawDismissButton(mouseX, mouseY);
        GL11.glEnable(3089);
        this.setupScissorBox(this.x + 10, this.y + this.messageYOffset, this.popupWidth - 20, this.popupHeight - this.messageYOffset - this.buttonHeight - 30);
        List<String> messageLines = this.wrapText(this.message, this.popupWidth - 20);
        int messageY = this.y + this.messageYOffset + this.scrollOffset;
        for (String line : messageLines) {
            Fonts.INSTANCE.getFontProductSans40().drawString(line, this.x + 10, messageY, this.textColor, true);
            messageY += this.fontHeight;
        }
        GL11.glDisable(3089);
        this.drawScrollBar(messageLines.size() * this.fontHeight);
        this.drawButtons(screenWidth, screenHeight, mouseX, mouseY);
    }

    private final void drawDismissButton(int mouseX, int mouseY) {
        int size = 16;
        int dismissX = this.x + this.popupWidth - size - 10;
        int dismissY = this.y + 10;
        this.dismissButtonRect = new Rect(dismissX, dismissY, size, size);
        boolean isHovered = mouseX >= dismissX && mouseX <= dismissX + size && mouseY >= dismissY && mouseY <= dismissY + size;
        this.dismissButtonAnimation = isHovered ? RangesKt.coerceAtMost(this.dismissButtonAnimation + 0.1f, 1.0f) : RangesKt.coerceAtLeast(this.dismissButtonAnimation - 0.1f, 0.0f);
        int currentColor = this.interpolateColor(this.dismissButtonColor, this.dismissButtonHoverColor, this.dismissButtonAnimation);
        RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, dismissX, dismissY, dismissX + size, dismissY + size, currentColor, 3.0f, null, 64, null);
        Fonts.INSTANCE.getFontRegular35().drawCenteredString("X", (float)(dismissX + size / 2) + 0.5f, (float)(dismissY + size / 2 - Fonts.INSTANCE.getFontRegular35().getFontHeight() / 2) + 2.0f, this.textColor);
    }

    /*
     * WARNING - void declaration
     */
    private final void drawButtons(int screenWidth, int screenHeight, int mouseX, int mouseY) {
        int buttonY = this.y + this.popupHeight - this.buttonHeight - 15;
        int totalButtonWidth = this.buttons.size() * this.buttonWidth + (this.buttons.size() - 1) * 10;
        int currentButtonX = screenWidth / 2 - totalButtonWidth / 2;
        this.buttonRects.clear();
        int n = ((Collection)this.buttons).size();
        for (int i2 = 0; i2 < n; ++i2) {
            Object object;
            void $this$getOrPut$iv;
            ButtonData button = this.buttons.get(i2);
            int buttonX = currentButtonX;
            Rect rect = new Rect(buttonX, buttonY, this.buttonWidth, this.buttonHeight);
            this.buttonRects.add(rect);
            boolean isHovered = mouseX >= rect.getX() && mouseX <= rect.getX() + rect.getWidth() && mouseY >= rect.getY() && mouseY <= rect.getY() + rect.getHeight();
            Map<Integer, Float> map2 = this.buttonAnimations;
            Integer key$iv = i2;
            boolean $i$f$getOrPut = false;
            Object value$iv = $this$getOrPut$iv.get(key$iv);
            if (value$iv == null) {
                boolean bl = false;
                Float answer$iv = Float.valueOf(0.0f);
                $this$getOrPut$iv.put(key$iv, answer$iv);
                object = answer$iv;
            } else {
                object = value$iv;
            }
            float progress = ((Number)object).floatValue();
            Integer n2 = i2;
            this.buttonAnimations.put(n2, Float.valueOf(isHovered ? RangesKt.coerceAtMost(progress + 0.1f, 1.0f) : RangesKt.coerceAtLeast(progress - 0.1f, 0.0f)));
            Float f = this.buttonAnimations.get(i2);
            Intrinsics.checkNotNull(f);
            int currentColor = this.interpolateColor(this.buttonColor, this.buttonHoverColor, ((Number)f).floatValue());
            RenderUtils.drawRoundedRect$default(RenderUtils.INSTANCE, rect.getX(), rect.getY(), rect.getX() + rect.getWidth(), rect.getY() + rect.getHeight(), currentColor, 4.0f, null, 64, null);
            Fonts.INSTANCE.getFontRegular35().drawCenteredString(button.getText(), rect.getX() + rect.getWidth() / 2, (float)(rect.getY() + rect.getHeight() / 2 - Fonts.INSTANCE.getFontRegular35().getFontHeight() / 2) + 2.0f, this.textColor);
            currentButtonX += this.buttonWidth + 10;
        }
    }

    private final int interpolateColor(int color1, int color2, float factor) {
        int r1 = color1 >> 16 & 0xFF;
        int g1 = color1 >> 8 & 0xFF;
        int b1 = color1 & 0xFF;
        int a1 = color1 >> 24 & 0xFF;
        int r2 = color2 >> 16 & 0xFF;
        int g2 = color2 >> 8 & 0xFF;
        int b2 = color2 & 0xFF;
        int a2 = color2 >> 24 & 0xFF;
        int r = (int)((float)r1 + factor * (float)(r2 - r1));
        int g = (int)((float)g1 + factor * (float)(g2 - g1));
        int b3 = (int)((float)b1 + factor * (float)(b2 - b1));
        int a3 = (int)((float)a1 + factor * (float)(a2 - a1));
        return a3 << 24 | r << 16 | g << 8 | b3;
    }

    private final void drawScrollBar(int totalMessageHeight) {
        int availableSpace = this.popupHeight - this.messageYOffset - this.buttonHeight - 30;
        if (totalMessageHeight > availableSpace) {
            float scrollbarTrackLength = availableSpace;
            float scrollbarLengthRatio = (float)availableSpace / (float)totalMessageHeight;
            float scrollbarLength = RangesKt.coerceAtMost(scrollbarTrackLength * scrollbarLengthRatio, (float)availableSpace);
            int maxScrollOffset = RangesKt.coerceAtLeast(totalMessageHeight - availableSpace, 0);
            float scrollbarPositionRatio = maxScrollOffset > 0 ? (float)(-this.scrollOffset) / (float)maxScrollOffset : 0.0f;
            float scrollbarStartY = (float)(this.y + this.messageYOffset) + ((float)availableSpace - scrollbarLength) * scrollbarPositionRatio;
            float scrollbarWidth = 3.0f;
            Gui.drawRect(this.x + this.popupWidth - 7, (int)scrollbarStartY, (int)((float)(this.x + this.popupWidth - 7) + scrollbarWidth), (int)(scrollbarStartY + scrollbarLength), -1);
        }
    }

    private final void setupScissorBox(int x, int y, int width, int height) {
        int scaleFactor = new ScaledResolution(Minecraft.getMinecraft()).getScaleFactor();
        GL11.glScissor(x * scaleFactor, Minecraft.getMinecraft().displayHeight - (y + height) * scaleFactor, width * scaleFactor, height * scaleFactor);
    }

    public final void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        Rect rect;
        Rect rect2 = this.dismissButtonRect;
        if (rect2 != null) {
            rect = rect2;
            boolean bl = false;
            if (mouseX >= rect.getX() && mouseX <= rect.getX() + rect.getWidth() && mouseY >= rect.getY() && mouseY <= rect.getY() + rect.getHeight()) {
                this.onClose.run();
                return;
            }
        }
        int n = ((Collection)this.buttons).size();
        for (int i2 = 0; i2 < n; ++i2) {
            rect = this.buttonRects.get(i2);
            if (mouseX < rect.getX() || mouseX > rect.getX() + rect.getWidth() || mouseY < rect.getY() || mouseY > rect.getY() + rect.getHeight()) continue;
            this.buttons.get(i2).getAction().run();
            this.onClose.run();
            return;
        }
    }

    public final void handleMouseWheel(int amount) {
        int availableSpace;
        int totalMessageHeight = this.wrapText(this.message, this.popupWidth - 20).size() * this.fontHeight;
        if (totalMessageHeight > (availableSpace = this.popupHeight - this.messageYOffset - this.buttonHeight - 30)) {
            this.scrollOffset += amount / 8;
            this.scrollOffset = RangesKt.coerceIn(this.scrollOffset, -(totalMessageHeight - availableSpace), 0);
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/ui/client/PopupScreen$Builder;", "", "<init>", "()V", "title", "", "message", "buttons", "", "Lnet/ccbluex/avocado/ui/client/ButtonData;", "onClose", "Ljava/lang/Runnable;", "button", "text", "action", "build", "Lnet/ccbluex/avocado/ui/client/PopupScreen;", "Avocado"})
    @SourceDebugExtension(value={"SMAP\nPopupScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopupScreen.kt\nnet/ccbluex/avocado/ui/client/PopupScreen$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
    public static final class Builder {
        @Nullable
        private String title;
        @Nullable
        private String message;
        @NotNull
        private final List<ButtonData> buttons = new ArrayList();
        @NotNull
        private Runnable onClose = Builder::onClose$lambda$0;

        @NotNull
        public final Builder title(@NotNull String title) {
            Builder builder;
            Intrinsics.checkNotNullParameter(title, "title");
            Builder $this$title_u24lambda_u241 = builder = this;
            boolean bl = false;
            $this$title_u24lambda_u241.title = title;
            return builder;
        }

        @NotNull
        public final Builder message(@NotNull String message) {
            Builder builder;
            Intrinsics.checkNotNullParameter(message, "message");
            Builder $this$message_u24lambda_u242 = builder = this;
            boolean bl = false;
            $this$message_u24lambda_u242.message = message;
            return builder;
        }

        @NotNull
        public final Builder button(@NotNull String text, @NotNull Runnable action) {
            Builder builder;
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(action, "action");
            Builder $this$button_u24lambda_u244 = builder = this;
            boolean bl = false;
            ((Collection)$this$button_u24lambda_u244.buttons).add(new ButtonData(text, action));
            return builder;
        }

        public static /* synthetic */ Builder button$default(Builder builder, String string, Runnable runnable2, int n, Object object) {
            if ((n & 2) != 0) {
                runnable2 = Builder::button$lambda$3;
            }
            return builder.button(string, runnable2);
        }

        @NotNull
        public final Builder onClose(@NotNull Runnable onClose) {
            Builder builder;
            Intrinsics.checkNotNullParameter(onClose, "onClose");
            Builder $this$onClose_u24lambda_u245 = builder = this;
            boolean bl = false;
            $this$onClose_u24lambda_u245.onClose = onClose;
            return builder;
        }

        @NotNull
        public final PopupScreen build() {
            if (this.title == null) {
                boolean $i$a$-requireNotNull-PopupScreen$Builder$build$32 = false;
                String $i$a$-requireNotNull-PopupScreen$Builder$build$32 = "title should be not null";
                throw new IllegalArgumentException($i$a$-requireNotNull-PopupScreen$Builder$build$32.toString());
            }
            if (this.message == null) {
                boolean bl = false;
                String string = "message should be not null";
                throw new IllegalArgumentException(string.toString());
            }
            String string = this.title;
            Intrinsics.checkNotNull(string);
            String string2 = this.message;
            Intrinsics.checkNotNull(string2);
            return new PopupScreen(string, string2, this.buttons, this.onClose);
        }

        private static final void onClose$lambda$0() {
        }

        private static final void button$lambda$3() {
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/ui/client/PopupScreen$Rect;", "", "x", "", "y", "width", "height", "<init>", "(IIII)V", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    private static final class Rect {
        private final int x;
        private final int y;
        private final int width;
        private final int height;

        public Rect(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int component1() {
            return this.x;
        }

        public final int component2() {
            return this.y;
        }

        public final int component3() {
            return this.width;
        }

        public final int component4() {
            return this.height;
        }

        @NotNull
        public final Rect copy(int x, int y, int width, int height) {
            return new Rect(x, y, width, height);
        }

        public static /* synthetic */ Rect copy$default(Rect rect, int n, int n2, int n3, int n4, int n5, Object object) {
            if ((n5 & 1) != 0) {
                n = rect.x;
            }
            if ((n5 & 2) != 0) {
                n2 = rect.y;
            }
            if ((n5 & 4) != 0) {
                n3 = rect.width;
            }
            if ((n5 & 8) != 0) {
                n4 = rect.height;
            }
            return rect.copy(n, n2, n3, n4);
        }

        @NotNull
        public String toString() {
            return "Rect(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.x);
            result2 = result2 * 31 + Integer.hashCode(this.y);
            result2 = result2 * 31 + Integer.hashCode(this.width);
            result2 = result2 * 31 + Integer.hashCode(this.height);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rect)) {
                return false;
            }
            Rect rect = (Rect)other;
            if (this.x != rect.x) {
                return false;
            }
            if (this.y != rect.y) {
                return false;
            }
            if (this.width != rect.width) {
                return false;
            }
            return this.height == rect.height;
        }
    }
}

