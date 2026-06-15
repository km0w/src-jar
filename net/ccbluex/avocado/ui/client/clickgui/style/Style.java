/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.style;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.clickgui.Panel;
import net.ccbluex.avocado.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.avocado.ui.client.clickgui.elements.ModuleElement;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.MinecraftInstanceKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.ccbluex.avocado.utils.ui.EditableText;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH&J \u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0006H&J \u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!H&J/\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0019H&\u00a2\u0006\u0002\u0010'J\u0006\u0010(\u001a\u00020\u0017J\u0006\u0010)\u001a\u00020\u0017J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0004J\"\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00192\b\b\u0002\u00101\u001a\u00020#H\u0004J#\u00102\u001a\u00020\u0017\"\u0004\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H30\n2\u0006\u00104\u001a\u0002H3\u00a2\u0006\u0002\u00105J\u0014\u00106\u001a\u00020\u00172\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001708J\u0012\u00109\u001a\u00020\u00172\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nJ\u000e\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u0019R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR2\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8D@DX\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006<"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/style/Style;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "rgbaLabels", "", "", "getRgbaLabels", "()Ljava/util/List;", "value", "Lnet/ccbluex/avocado/config/Value;", "sliderValueHeld", "getSliderValueHeld", "()Lnet/ccbluex/avocado/config/Value;", "setSliderValueHeld", "(Lnet/ccbluex/avocado/config/Value;)V", "chosenText", "Lnet/ccbluex/avocado/utils/ui/EditableText;", "getChosenText", "()Lnet/ccbluex/avocado/utils/ui/EditableText;", "setChosenText", "(Lnet/ccbluex/avocado/utils/ui/EditableText;)V", "drawPanel", "", "mouseX", "", "mouseY", "panel", "Lnet/ccbluex/avocado/ui/client/clickgui/Panel;", "drawHoverText", "text", "drawButtonElement", "buttonElement", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/ButtonElement;", "drawModuleElementAndClick", "", "moduleElement", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/ModuleElement;", "mouseButton", "(IILnet/ccbluex/avocado/ui/client/clickgui/elements/ModuleElement;Ljava/lang/Integer;)Z", "clickSound", "showSettingsSound", "round", "", "v", "getHoverColor", "color", "Ljava/awt/Color;", "hover", "inactiveModule", "setAndSaveValueOnButtonRelease", "T", "new", "(Lnet/ccbluex/avocado/config/Value;Ljava/lang/Object;)V", "withDelayedSave", "f", "Lkotlin/Function0;", "resetChosenText", "moveRGBAIndexBy", "delta", "Avocado"})
@SourceDebugExtension(value={"SMAP\nStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Style.kt\nnet/ccbluex/avocado/ui/client/clickgui/style/Style\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public abstract class Style
implements MinecraftInstance {
    @NotNull
    private final List<String> rgbaLabels;
    @Nullable
    private Value<?> sliderValueHeld;
    @Nullable
    private EditableText chosenText;

    public Style() {
        String[] stringArray = new String[]{"R:", "G:", "B:", "A:"};
        this.rgbaLabels = CollectionsKt.listOf(stringArray);
    }

    @NotNull
    public final List<String> getRgbaLabels() {
        return this.rgbaLabels;
    }

    @Nullable
    protected final Value<?> getSliderValueHeld() {
        if (!Mouse.isButtonDown(0)) {
            this.sliderValueHeld = null;
        }
        return this.sliderValueHeld;
    }

    protected final void setSliderValueHeld(@Nullable Value<?> value) {
        EditableText editableText = this.chosenText;
        if (!Intrinsics.areEqual(editableText != null ? editableText.getValue() : null, value)) {
            this.chosenText = null;
        }
        this.sliderValueHeld = value;
    }

    @Nullable
    public final EditableText getChosenText() {
        return this.chosenText;
    }

    public final void setChosenText(@Nullable EditableText editableText) {
        this.chosenText = editableText;
    }

    public abstract void drawPanel(int var1, int var2, @NotNull Panel var3);

    public abstract void drawHoverText(int var1, int var2, @NotNull String var3);

    public abstract void drawButtonElement(int var1, int var2, @NotNull ButtonElement var3);

    public abstract boolean drawModuleElementAndClick(int var1, int var2, @NotNull ModuleElement var3, @Nullable Integer var4);

    public final void clickSound() {
        MinecraftInstanceKt.playSound$default(this.getMc(), MinecraftInstanceKt.asResourceLocation("gui.button.press"), 0.0f, 2, null);
    }

    public final void showSettingsSound() {
        MinecraftInstanceKt.playSound$default(this.getMc(), MinecraftInstanceKt.asResourceLocation("random.bow"), 0.0f, 2, null);
    }

    protected final float round(float v) {
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(v));
        bigDecimal = bigDecimal.setScale(MathExtensionsKt.decimalPlaces(v) == 3 ? 3 : 2, RoundingMode.HALF_UP);
        return bigDecimal.floatValue();
    }

    protected final int getHoverColor(@NotNull Color color, int hover, boolean inactiveModule) {
        Intrinsics.checkNotNullParameter(color, "color");
        int r = color.getRed() - hover * 2;
        int g = color.getGreen() - hover * 2;
        int b2 = color.getBlue() - hover * 2;
        int alpha = inactiveModule ? RangesKt.coerceAtMost(color.getAlpha(), 128) : color.getAlpha();
        return new Color(Math.max(r, 0), Math.max(g, 0), Math.max(b2, 0), alpha).getRGB();
    }

    public static /* synthetic */ int getHoverColor$default(Style style, Color color, int n, boolean bl, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHoverColor");
        }
        if ((n2 & 4) != 0) {
            bl = false;
        }
        return style.getHoverColor(color, n, bl);
    }

    public final <T> void setAndSaveValueOnButtonRelease(@NotNull Value<T> $this$setAndSaveValueOnButtonRelease, T t) {
        Intrinsics.checkNotNullParameter($this$setAndSaveValueOnButtonRelease, "<this>");
        if ($this$setAndSaveValueOnButtonRelease instanceof ColorValue) {
            $this$setAndSaveValueOnButtonRelease.changeValue(t);
        } else {
            $this$setAndSaveValueOnButtonRelease.set(t, false);
        }
        WaitTickUtils $this$setAndSaveValueOnButtonRelease_u24lambda_u242 = WaitTickUtils.INSTANCE;
        boolean bl = false;
        if (!$this$setAndSaveValueOnButtonRelease_u24lambda_u242.hasScheduled($this$setAndSaveValueOnButtonRelease_u24lambda_u242)) {
            WaitTickUtils.conditionalSchedule$default($this$setAndSaveValueOnButtonRelease_u24lambda_u242, $this$setAndSaveValueOnButtonRelease_u24lambda_u242, 10, false, arg_0 -> Style.setAndSaveValueOnButtonRelease$lambda$2$lambda$1(this, arg_0), 4, null);
        }
    }

    public final void withDelayedSave(@NotNull Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        f.invoke();
        WaitTickUtils $this$withDelayedSave_u24lambda_u245 = WaitTickUtils.INSTANCE;
        boolean bl = false;
        if (!$this$withDelayedSave_u24lambda_u245.hasScheduled($this$withDelayedSave_u24lambda_u245)) {
            WaitTickUtils.conditionalSchedule$default($this$withDelayedSave_u24lambda_u245, $this$withDelayedSave_u24lambda_u245, 10, false, arg_0 -> Style.withDelayedSave$lambda$5$lambda$4(this, arg_0), 4, null);
        }
    }

    public final void resetChosenText(@NotNull Value<?> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        EditableText editableText = this.chosenText;
        if (Intrinsics.areEqual(editableText != null ? editableText.getValue() : null, value)) {
            this.chosenText = null;
        }
    }

    public final void moveRGBAIndexBy(int delta) {
        EditableText editableText = this.chosenText;
        if (editableText == null) {
            return;
        }
        EditableText chosenText = editableText;
        if (!(chosenText.getValue() instanceof ColorValue)) {
            return;
        }
        int n = ((ColorValue)chosenText.getValue()).getRgbaIndex() + delta;
        int n2 = 4;
        int n3 = n % n2;
        this.chosenText = EditableText.Companion.forRGBA((ColorValue)chosenText.getValue(), n3 + (n2 & ((n3 ^ n2) & (n3 | -n3)) >> 31));
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final Boolean setAndSaveValueOnButtonRelease$lambda$2$lambda$1(Style this$0, int it) {
        Boolean bl = this$0.getSliderValueHeld() == null;
        boolean it2 = bl;
        boolean bl2 = false;
        if (it2) {
            FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
        }
        return bl;
    }

    private static final Boolean withDelayedSave$lambda$5$lambda$4(Style this$0, int it) {
        Boolean bl = this$0.getSliderValueHeld() == null;
        boolean it2 = bl;
        boolean bl2 = false;
        if (it2) {
            FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
        }
        return bl;
    }
}

