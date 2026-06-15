/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import co.uk.hexeption.utils.OutlineUtils;
import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.GlowUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Scoreboard")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\n\u0010H\u001a\u0004\u0018\u00010IH\u0016R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\"\u0010\u001cR\u001b\u0010$\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u0010\u001a\u0004\b%\u0010\u000eR\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b.\u0010*R\u001b\u00100\u001a\u0002018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b4\u00105\u001a\u0004\b2\u00103R\u001b\u00106\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u0010\u001e\u001a\u0004\b7\u0010\u001cR\u001b\u00109\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010\u001e\u001a\u0004\b:\u0010\u001cR\u001b\u0010<\u001a\u00020=8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b>\u0010?R\u001b\u0010B\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010\u001e\u001a\u0004\bC\u0010\u001cR\u001b\u0010E\u001a\u00020(8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bG\u0010,\u001a\u0004\bF\u0010*\u00a8\u0006J"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/ScoreboardElement;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/avocado/ui/client/hud/element/Side;", "<init>", "(DDFLnet/ccbluex/avocado/ui/client/hud/element/Side;)V", "textColor", "Ljava/awt/Color;", "getTextColor", "()Ljava/awt/Color;", "textColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "backgroundColor", "getBackgroundColor", "backgroundColor$delegate", "roundedRectRadius", "getRoundedRectRadius", "()F", "roundedRectRadius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "rect", "", "getRect", "()Z", "rect$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "rectColor", "Lnet/ccbluex/avocado/config/ColorValue;", "drawRectOnTitle", "getDrawRectOnTitle", "drawRectOnTitle$delegate", "titleRectColor", "getTitleRectColor", "titleRectColor$delegate", "titleRectExtraHeight", "", "getTitleRectExtraHeight", "()I", "titleRectExtraHeight$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "rectHeightPadding", "getRectHeightPadding", "rectHeightPadding$delegate", "serverIp", "", "getServerIp", "()Ljava/lang/String;", "serverIp$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "number", "getNumber", "number$delegate", "shadow", "getShadow", "shadow$delegate", "font", "Lnet/minecraft/client/gui/FontRenderer;", "getFont", "()Lnet/minecraft/client/gui/FontRenderer;", "font$delegate", "Lnet/ccbluex/avocado/config/FontValue;", "glow", "getGlow", "glow$delegate", "glowRadius", "getGlowRadius", "glowRadius$delegate", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nScoreboardElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScoreboardElement.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/ScoreboardElement\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 RenderUtils.kt\nnet/ccbluex/avocado/utils/render/RenderUtils\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 CollectionExtension.kt\nnet/ccbluex/avocado/utils/kotlin/CollectionExtensionKt\n*L\n1#1,294:1\n47#2,5:295\n52#2,2:348\n774#3:300\n865#3,2:301\n1872#3,2:322\n1874#3:325\n59#4,19:303\n79#4,7:326\n1#5:324\n3#6,15:333\n*S KotlinDebug\n*F\n+ 1 ScoreboardElement.kt\nnet/ccbluex/avocado/ui/client/hud/element/elements/ScoreboardElement\n*L\n69#1:295,5\n69#1:348,2\n88#1:300\n88#1:301,2\n163#1:322,2\n163#1:325\n142#1:303,19\n142#1:326,7\n286#1:333,15\n*E\n"})
public final class ScoreboardElement
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ColorValue textColor$delegate;
    @NotNull
    private final ColorValue backgroundColor$delegate;
    @NotNull
    private final FloatValue roundedRectRadius$delegate;
    @NotNull
    private final BoolValue rect$delegate;
    @NotNull
    private final ColorValue rectColor;
    @NotNull
    private final BoolValue drawRectOnTitle$delegate;
    @NotNull
    private final ColorValue titleRectColor$delegate;
    @NotNull
    private final IntValue titleRectExtraHeight$delegate;
    @NotNull
    private final IntValue rectHeightPadding$delegate;
    @NotNull
    private final ListValue serverIp$delegate;
    @NotNull
    private final BoolValue number$delegate;
    @NotNull
    private final BoolValue shadow$delegate;
    @NotNull
    private final FontValue font$delegate;
    @NotNull
    private final BoolValue glow$delegate;
    @NotNull
    private final IntValue glowRadius$delegate;

    public ScoreboardElement(double x, double y, float scale, @NotNull Side side) {
        Intrinsics.checkNotNullParameter(side, "side");
        super("Scoreboard", x, y, scale, side);
        Configurable configurable = this;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.textColor$delegate = Configurable.color$default(configurable, "TextColor", color, false, null, 12, null);
        Configurable configurable2 = this;
        Color color2 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color2, "BLACK");
        this.backgroundColor$delegate = Configurable.color$default(configurable2, "BackgroundColor", ColorUtils.INSTANCE.withAlpha(color2, 128), false, null, 12, null);
        this.roundedRectRadius$delegate = Configurable.float$default(this, "Rounded-Radius", 3.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, null);
        this.rect$delegate = Configurable.boolean$default(this, "Rect", false, null, 4, null);
        this.rectColor = Configurable.color$default((Configurable)this, "RectangleColor", new Color(0, 111, 255), false, () -> ScoreboardElement.rectColor$lambda$0(this), 4, null);
        this.drawRectOnTitle$delegate = Configurable.boolean$default(this, "DrawRectOnTitle", false, null, 4, null);
        Configurable configurable3 = this;
        Color color3 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color3, "BLACK");
        this.titleRectColor$delegate = Configurable.color$default(configurable3, "TitleRectColor", ColorUtils.INSTANCE.withAlpha(color3, 128), false, () -> ScoreboardElement.titleRectColor_delegate$lambda$1(this), 4, null);
        this.titleRectExtraHeight$delegate = Configurable.int$default(this, "TitleRectExtraHeight", 5, new IntRange(0, 20), null, () -> ScoreboardElement.titleRectExtraHeight_delegate$lambda$2(this), 8, null);
        this.rectHeightPadding$delegate = Configurable.int$default(this, "TitleRectHeightPadding", 0, new IntRange(0, 10), null, () -> ScoreboardElement.rectHeightPadding_delegate$lambda$3(this), 8, null);
        String[] stringArray = new String[]{"Normal", "None", "Client", "Website"};
        this.serverIp$delegate = Configurable.choices$default(this, "ServerIP", stringArray, "Normal", null, 8, null);
        this.number$delegate = Configurable.boolean$default(this, "Number", false, null, 4, null);
        this.shadow$delegate = Configurable.boolean$default(this, "Shadow", false, null, 4, null);
        Configurable configurable4 = this;
        FontRenderer fontRenderer = Fonts.INSTANCE.getMc().fontRendererObj;
        Intrinsics.checkNotNullExpressionValue(fontRenderer, "fontRendererObj");
        this.font$delegate = Configurable.font$default(configurable4, "Font", fontRenderer, null, 4, null);
        this.glow$delegate = Configurable.boolean$default(this, "Glow", true, null, 4, null);
        this.glowRadius$delegate = Configurable.int$default(this, "GlowRadius", 20, new IntRange(4, 40), null, () -> ScoreboardElement.glowRadius_delegate$lambda$4(this), 8, null);
    }

    public /* synthetic */ ScoreboardElement(double d2, double d3, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 11.0;
        }
        if ((n & 2) != 0) {
            d3 = 100.0;
        }
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        if ((n & 8) != 0) {
            side = new Side(Side.Horizontal.LEFT, Side.Vertical.MIDDLE);
        }
        this(d2, d3, f, side);
    }

    private final Color getTextColor() {
        return this.textColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final Color getBackgroundColor() {
        return this.backgroundColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getRoundedRectRadius() {
        return ((Number)this.roundedRectRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final boolean getRect() {
        return (Boolean)this.rect$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getDrawRectOnTitle() {
        return (Boolean)this.drawRectOnTitle$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final Color getTitleRectColor() {
        return this.titleRectColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getTitleRectExtraHeight() {
        return ((Number)this.titleRectExtraHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final int getRectHeightPadding() {
        return ((Number)this.rectHeightPadding$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final String getServerIp() {
        return (String)this.serverIp$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    private final boolean getNumber() {
        return (Boolean)this.number$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getShadow() {
        return (Boolean)this.shadow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final FontRenderer getFont() {
        return (FontRenderer)this.font$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final boolean getGlow() {
        return (Boolean)this.glow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final int getGlowRadius() {
        return ((Number)this.glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).intValue();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Border drawElement() {
        this_$iv = AWTFontRenderer.Companion;
        $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            $i$a$-assumeNonVolatile-ScoreboardElement$drawElement$1 = false;
            v0 = var4_4 instanceof GameFontRenderer != false ? (GameFontRenderer)var4_4 : null;
            var4_4 = this.getFont();
            var5_6 = TuplesKt.to(var4_4, v0 != null ? v0.getHeight() : this.getFont().FONT_HEIGHT);
            fontRenderer = var5_6.component1();
            fontHeight = ((Number)var5_6.component2()).intValue();
            textColor = this.getTextColor().getRGB();
            backColor = this.getBackgroundColor().getRGB();
            if (this.getMc().theWorld.getScoreboard() == null) {
                var62_10 = null;
                return var62_10;
            }
            worldScoreboard = v1;
            currObjective = null;
            playerTeam = worldScoreboard.getPlayersTeam(this.getMc().thePlayer.getName());
            if (playerTeam != null && (colorIndex = playerTeam.getChatFormat().getColorIndex()) >= 0) {
                currObjective = worldScoreboard.getObjectiveInDisplaySlot(3 + colorIndex);
            }
            if ((v2 = currObjective) == null && (v2 = worldScoreboard.getObjectiveInDisplaySlot(1)) == null) {
                var61_16 = null;
                return var61_16;
            }
            objective = v2;
            if (objective.getScoreboard() == null) {
                var60_17 = null;
                return var60_17;
            }
            scoreboard = v3;
            if (scoreboard.getSortedScores(objective) == null) {
                var59_20 = null;
                return var59_20;
            }
            (scoreCollection = new Ref.ObjectRef<T>()).element = v4;
            $this$filter$iv = (Iterable)scoreCollection.element;
            $i$f$filter = false;
            var17_26 = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (Score)element$iv$iv;
                $i$a$-filter-ScoreboardElement$drawElement$1$scores$1 = false;
                v5 = it.getPlayerName();
                v6 = v5 != null ? !StringsKt.startsWith$default(v5, "#", false, 2, null) : false;
                if (!v6) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            scores = (List)destination$iv$iv;
            scoreCollection.element = scores.size() > 15 ? (Collection)CollectionsKt.drop(scores, ((Collection)scoreCollection.element).size() - 15) : (Collection)scores;
            maxWidth = fontRenderer.getStringWidth(objective.getDisplayName());
            for (Score score : (Collection)scoreCollection.element) {
                scorePlayerTeam = scoreboard.getPlayersTeam(score.getPlayerName());
                width = this.getNumber() != false ? ScorePlayerTeam.formatPlayerName(scorePlayerTeam, score.getPlayerName()) + ": " + EnumChatFormatting.RED + score.getScorePoints() : ScorePlayerTeam.formatPlayerName(scorePlayerTeam, score.getPlayerName());
                maxWidth = RangesKt.coerceAtLeast(maxWidth, fontRenderer.getStringWidth(width));
            }
            maxHeight = ((List)scoreCollection.element).size() * fontHeight;
            l1 = -maxWidth - 3;
            inc = this.getDrawRectOnTitle() != false ? this.getTitleRectExtraHeight() : 0;
            var19_32 = this.getSide().getHorizontal() != Side.Horizontal.LEFT ? TuplesKt.to(l1 - 4, 7) : TuplesKt.to(-7, Math.abs(l1 - 4));
            minX = ((Number)var19_32.component1()).intValue();
            maxX = ((Number)var19_32.component2()).intValue();
            boxX = minX;
            boxY = -((float)(4 + inc));
            boxW = maxX - minX;
            boxH = maxHeight + fontHeight + 2;
            numberX = maxX - 7;
            indexRects = new ArrayList<E>();
            if (this.getGlow()) {
                GlowUtils.INSTANCE.drawGlow(boxX, boxY, boxW, boxH, this.getGlowRadius(), this.getBackgroundColor());
            }
            this_$iv = RenderUtils.INSTANCE;
            $i$f$withClipping = false;
            ClientUtils.INSTANCE.disableFastRender();
            OutlineUtils.checkSetupFBO();
            GL11.glPushMatrix();
            GlStateManager.disableAlpha();
            GL11.glEnable(2960);
            GL11.glStencilFunc(519, 1, 1);
            GL11.glStencilOp(7681, 7681, 7681);
            GL11.glStencilMask(1);
            GL11.glClear(1024);
            $i$a$-withClipping-ScoreboardElement$drawElement$1$1 = false;
            corners = this.getRect() ? (this.getSide().getHorizontal() != Side.Horizontal.LEFT ? RenderUtils.RoundedCorners.LEFT_ONLY : RenderUtils.RoundedCorners.RIGHT_ONLY) : RenderUtils.RoundedCorners.ALL;
            RenderUtils.INSTANCE.drawRoundedRectInt(minX, -(4 + inc), maxX, maxHeight + fontHeight + 2, backColor, this.getRoundedRectRadius(), corners);
            GL11.glStencilFunc(514, 1, 1);
            GL11.glStencilOp(7680, 7680, 7680);
            GL11.glStencilMask(0);
            $i$a$-withClipping-ScoreboardElement$drawElement$1$2 = false;
            $this$forEachIndexed$iv = CollectionsKt.filterNotNull((Iterable)scoreCollection.element);
            $i$f$forEachIndexed = false;
            index$iv = 0;
            for (T item$iv : $this$forEachIndexed$iv) {
                block71: {
                    block76: {
                        block72: {
                            block64: {
                                block75: {
                                    block74: {
                                        block73: {
                                            block65: {
                                                block63: {
                                                    block70: {
                                                        block69: {
                                                            block68: {
                                                                block67: {
                                                                    block66: {
                                                                        if ((var37_58 = index$iv++) < 0) {
                                                                            CollectionsKt.throwIndexOverflow();
                                                                        }
                                                                        var38_59 = (Score)item$iv;
                                                                        index = var37_58;
                                                                        $i$a$-forEachIndexed-ScoreboardElement$drawElement$1$2$1 = false;
                                                                        team = scoreboard.getPlayersTeam(score.getPlayerName());
                                                                        name = new Ref.ObjectRef<T>();
                                                                        name.element = ScorePlayerTeam.formatPlayerName(team, score.getPlayerName());
                                                                        scorePoints = this.getNumber() != false ? "" + EnumChatFormatting.RED + score.getScorePoints() : "";
                                                                        height = (float)maxHeight - (float)index * (float)fontHeight;
                                                                        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                                                                        if (Intrinsics.areEqual(this.getServerIp(), "Normal")) break block65;
                                                                        var45_66 = (String)name.element;
                                                                        if (var45_66 == null) ** GOTO lbl-1000
                                                                        v7 = EnumChatFormatting.RESET.toString();
                                                                        Intrinsics.checkNotNullExpressionValue(v7, "toString(...)");
                                                                        var46_68 = StringsKt.replace$default(var45_66, v7, "", false, 4, null);
                                                                        if (var46_68 != null && (var50_79 = (var48_71 = new Regex("[\u00a7&][0-9a-fk-or]")).replace((CharSequence)(var47_69 = (CharSequence)var46_68), var49_72 = "")) != null) {
                                                                            v8 = StringsKt.trim((CharSequence)var50_79).toString();
                                                                        } else lbl-1000:
                                                                        // 2 sources

                                                                        {
                                                                            v8 = nameWithoutFormatting = null;
                                                                        }
                                                                        if ((v9 = this.getMc().getCurrentServerData()) == null || (v9 = v9.serverIP) == null || (v9 = StringsKt.trim((CharSequence)v9).toString()) == null) break block66;
                                                                        v10 = v9.toLowerCase(Locale.ROOT);
                                                                        Intrinsics.checkNotNullExpressionValue(v10, "toLowerCase(...)");
                                                                        v9 = v10;
                                                                        if (v10 != null) break block67;
                                                                    }
                                                                    v9 = "";
                                                                }
                                                                trimmedServerIP = v9;
                                                                domainRegex = new Regex("\\b(?:[a-zA-Z0-9](?:[a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,63}\\b");
                                                                if (nameWithoutFormatting != null) {
                                                                    $i$a$-let-ScoreboardElement$drawElement$1$2$1$containsDomain$1 = false;
                                                                    v11 = domainRegex.containsMatchIn(it);
                                                                } else {
                                                                    v11 = false;
                                                                }
                                                                containsDomain = v11;
                                                                var47_69 = this;
                                                                $this$drawElement_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412_u24lambda_u248 = (ScoreboardElement)var47_69;
                                                                $i$a$-runCatching-ScoreboardElement$drawElement$1$2$1$1 = false;
                                                                v12 = nameWithoutFormatting;
                                                                if (v12 != null) {
                                                                    v13 = v12.toLowerCase(Locale.ROOT);
                                                                    v14 = v13;
                                                                    Intrinsics.checkNotNullExpressionValue(v13, "toLowerCase(...)");
                                                                } else {
                                                                    v14 = null;
                                                                }
                                                                if (!Intrinsics.areEqual(v14, trimmedServerIP) && !containsDomain) ** GOTO lbl185
                                                                v15 = (String)name.element;
                                                                if (v15 == null) break block68;
                                                                v16 = v15.substring(0, 2);
                                                                Intrinsics.checkNotNullExpressionValue(v16, "substring(...)");
                                                                v15 = v16;
                                                                if (v16 != null) break block69;
                                                            }
                                                            v15 = "\u00a79";
                                                        }
                                                        colorCode = v15;
                                                        v17 = name;
                                                        Intrinsics.checkNotNullExpressionValue(super.getServerIp().toLowerCase(Locale.ROOT), "toLowerCase(...)");
                                                        switch (var53_87.hashCode()) {
                                                            case 1224335515: {
                                                                if (!var53_87.equals("website")) {
                                                                    ** break;
                                                                }
                                                                break block70;
                                                            }
                                                            case -1357712437: {
                                                                if (var53_87.equals("client")) break;
                                                                ** break;
                                                            }
                                                            case 3387192: {
                                                                if (!var53_87.equals("none")) ** break;
                                                                v18 = "";
                                                                break block63;
                                                            }
                                                        }
                                                        v18 = colorCode + "Avocado";
                                                        break block63;
                                                    }
                                                    v18 = colorCode + "https://github.com/AvocadoClient";
                                                    break block63;
lbl178:
                                                    // 4 sources

                                                    var58_89 = null;
                                                    return var58_89;
                                                }
                                                try {
                                                    v17.element = v18;
lbl185:
                                                    // 2 sources

                                                    $this$drawElement_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412_u24lambda_u248 = Result.constructor-impl(Unit.INSTANCE);
                                                    {
                                                        catch (Throwable $i$a$-runCatching-ScoreboardElement$drawElement$1$2$1$1) {
                                                            $this$drawElement_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412_u24lambda_u248 = Result.constructor-impl(ResultKt.createFailure($i$a$-runCatching-ScoreboardElement$drawElement$1$2$1$1));
                                                        }
                                                    }
                                                    var47_69 = $this$drawElement_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412_u24lambda_u248;
                                                    v19 = Result.exceptionOrNull-impl(var47_69);
                                                    if (v19 != null) {
                                                        it = $this$drawElement_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412_u24lambda_u248 = v19;
                                                        $i$a$-onFailure-ScoreboardElement$drawElement$1$2$1$2 = false;
                                                        ClientUtils.INSTANCE.getLOGGER().error("Error while changing Scoreboard Server IP: " + it.getMessage());
                                                    }
                                                }
                                                catch (Exception e) {
                                                    ClientUtils.INSTANCE.getLOGGER().error("Error while drawing ScoreboardElement", (Throwable)e);
                                                }
                                            }
                                            textX = this.getSide().getHorizontal() != Side.Horizontal.LEFT ? l1 : minX + 4;
                                            fontRenderer.drawString((String)name.element, textX, height, textColor, this.getShadow());
                                            if (this.getNumber()) {
                                                fontRenderer.drawString(scorePoints, numberX - this.getFont().getStringWidth(scorePoints), height, textColor, this.getShadow());
                                            }
                                            if (index != ((List)scoreCollection.element).size() - 1) break block71;
                                            v20 = objective.getDisplayName();
                                            if (v20 == null) {
                                                v20 = title = "";
                                            }
                                            if (Intrinsics.areEqual(this.getServerIp(), "Normal")) break block72;
                                            v21 = EnumChatFormatting.RESET.toString();
                                            Intrinsics.checkNotNullExpressionValue(v21, "toString(...)");
                                            var47_69 = StringsKt.replace$default(title, v21, "", false, 4, null);
                                            $this$drawElement_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412_u24lambda_u248 = new Regex("[\u00a7&][0-9a-fk-or]");
                                            it = "";
                                            nameWithoutFormatting = StringsKt.trim((CharSequence)$this$drawElement_u24lambda_u2415_u24lambda_u2413_u24lambda_u2412_u24lambda_u248.replace((CharSequence)var47_69, it)).toString();
                                            v22 = this.getMc().getCurrentServerData();
                                            if (v22 == null || (v22 = v22.serverIP) == null || (v22 = StringsKt.trim((CharSequence)v22).toString()) == null) break block73;
                                            v23 = v22.toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(v23, "toLowerCase(...)");
                                            v22 = v23;
                                            if (v23 != null) break block74;
                                        }
                                        v22 = "";
                                    }
                                    trimmedServerIP = v22;
                                    domainRegex = new Regex("\\b(?:[a-zA-Z0-9](?:[a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,63}\\b");
                                    it = nameWithoutFormatting;
                                    $i$a$-let-ScoreboardElement$drawElement$1$2$1$displayName$containsDomain$1 = false;
                                    containsDomain = domainRegex.containsMatchIn(it) == true;
                                    v24 = nameWithoutFormatting.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(v24, "toLowerCase(...)");
                                    if (!Intrinsics.areEqual(v24, trimmedServerIP) && !containsDomain) break block64;
                                    Intrinsics.checkNotNullExpressionValue(title.substring(0, 2), "substring(...)");
                                    Intrinsics.checkNotNullExpressionValue(this.getServerIp().toLowerCase(Locale.ROOT), "toLowerCase(...)");
                                    switch (var53_87.hashCode()) {
                                        case 1224335515: {
                                            if (!var53_87.equals("website")) {
                                                ** break;
                                            }
                                            break block75;
                                        }
                                        case -1357712437: {
                                            if (var53_87.equals("client")) break;
                                            ** break;
                                        }
                                        case 3387192: {
                                            if (!var53_87.equals("none")) ** break;
                                            v25 = "";
                                            ** GOTO lbl263
                                        }
                                    }
                                    v25 = colorCode + "Avocado";
                                    ** GOTO lbl263
                                }
                                v25 = colorCode + "https://github.com/AvocadoClient";
                                ** GOTO lbl263
lbl258:
                                // 4 sources

                                var57_90 = null;
                                return var57_90;
                            }
                            try {
                                v25 = title;
lbl263:
                                // 4 sources

                                var50_81 = v25;
                            }
                            catch (Exception e) {
                                ClientUtils.INSTANCE.getLOGGER().error("Error while drawing ScoreboardElement", (Throwable)e);
                                var50_81 = title;
                            }
                            v26 = var50_81;
                            break block76;
                        }
                        v26 = displayName = title;
                    }
                    if (this.getDrawRectOnTitle()) {
                        RenderUtils.INSTANCE.drawRect(minX, -(4 + inc), maxX, fontHeight - inc + this.getRectHeightPadding(), this.getTitleRectColor().getRGB());
                    }
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    fontRenderer.drawString(displayName, MathExtensionsKt.lerpWith(new IntRange(minX, maxX), 0.5f) - (float)(fontRenderer.getStringWidth(displayName) / 2), height - (float)fontHeight - (float)inc, textColor, this.getShadow());
                }
                ((Collection)indexRects).add((Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawElement$lambda$15$lambda$13$lambda$12$lambda$11(net.ccbluex.avocado.ui.client.hud.element.elements.ScoreboardElement int int int kotlin.jvm.internal.Ref$ObjectRef float int int ), ()Lkotlin/Unit;)((ScoreboardElement)this, (int)index, (int)maxX, (int)minX, scoreCollection, (float)height, (int)inc, (int)fontHeight));
            }
            GL11.glStencilMask(255);
            GL11.glDisable(2960);
            GlStateManager.enableAlpha();
            GL11.glPopMatrix();
            $this$removeEach_u24default$iv = indexRects;
            max$iv = $this$removeEach_u24default$iv.size();
            $i$f$removeEach = false;
            i$iv = 0;
            iterator$iv = $this$removeEach_u24default$iv.iterator();
            while (iterator$iv.hasNext() && i$iv <= max$iv) {
                next$iv = iterator$iv.next();
                it = (Function0)next$iv;
                $i$a$-removeEach$default-ScoreboardElement$drawElement$1$3 = false;
                it.invoke();
                if (!true) continue;
                iterator$iv.remove();
                ++i$iv;
            }
            var56_91 = new Border((float)minX - (float)(this.getRect() != false && this.getSide().getHorizontal() == Side.Horizontal.LEFT ? 5 : 0), -4.0f - (float)inc, (float)maxX + (float)(this.getRect() != false && this.getSide().getHorizontal() != Side.Horizontal.LEFT ? 5 : 0), (float)(maxHeight + fontHeight) + 2.0f);
            return var56_91;
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
    }

    private static final boolean rectColor$lambda$0(ScoreboardElement this$0) {
        return this$0.getRect();
    }

    private static final boolean titleRectColor_delegate$lambda$1(ScoreboardElement this$0) {
        return this$0.getDrawRectOnTitle();
    }

    private static final boolean titleRectExtraHeight_delegate$lambda$2(ScoreboardElement this$0) {
        return this$0.getDrawRectOnTitle();
    }

    private static final boolean rectHeightPadding_delegate$lambda$3(ScoreboardElement this$0) {
        return this$0.getDrawRectOnTitle();
    }

    private static final boolean glowRadius_delegate$lambda$4(ScoreboardElement this$0) {
        return this$0.getGlow();
    }

    private static final Unit drawElement$lambda$15$lambda$13$lambda$12$lambda$11(ScoreboardElement this$0, int $index, int $maxX, int $minX, Ref.ObjectRef $scoreCollection, float $height, int $inc, int $fontHeight) {
        if (this$0.getRect()) {
            int rectColor = this$0.rectColor.getRainbow() ? ColorUtils.rainbow$default(ColorUtils.INSTANCE, 400000000L * (long)$index, 0.0f, 2, null).getRGB() : this$0.rectColor.selectedColor().getRGB();
            RenderUtils.INSTANCE.drawRoundedRect(this$0.getSide().getHorizontal() != Side.Horizontal.LEFT ? $maxX + 4 : $minX - 4, ($index == ((List)$scoreCollection.element).size() - 1 ? -2.0f : $height) - (float)$inc - 2.0f, this$0.getSide().getHorizontal() != Side.Horizontal.LEFT ? $maxX : $minX, ($index == 0 ? (float)$fontHeight : $height + (float)$fontHeight * 2.0f) + 2.0f, rectColor, this$0.getRoundedRectRadius(), this$0.getSide().getHorizontal() != Side.Horizontal.LEFT ? RenderUtils.RoundedCorners.RIGHT_ONLY : RenderUtils.RoundedCorners.LEFT_ONLY);
        }
        return Unit.INSTANCE;
    }

    public ScoreboardElement() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "textColor", "getTextColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "backgroundColor", "getBackgroundColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "roundedRectRadius", "getRoundedRectRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "rect", "getRect()Z", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "drawRectOnTitle", "getDrawRectOnTitle()Z", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "titleRectColor", "getTitleRectColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "titleRectExtraHeight", "getTitleRectExtraHeight()I", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "rectHeightPadding", "getRectHeightPadding()I", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "serverIp", "getServerIp()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "number", "getNumber()Z", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "shadow", "getShadow()Z", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "font", "getFont()Lnet/minecraft/client/gui/FontRenderer;", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "glow", "getGlow()Z", 0)), Reflection.property1(new PropertyReference1Impl(ScoreboardElement.class, "glowRadius", "getGlowRadius()I", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

