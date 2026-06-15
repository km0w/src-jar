/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.augustus.values;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\b&\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J8\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H&JH\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH&J@\u0010 \u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u000fH&J \u0010\"\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fH\u0016R\u0013\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AbstractAugustusValueComponent;", "T", "Lnet/ccbluex/avocado/config/Value;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "value", "<init>", "(Lnet/ccbluex/avocado/config/Value;)V", "getValue", "()Lnet/ccbluex/avocado/config/Value;", "Lnet/ccbluex/avocado/config/Value;", "font", "Lnet/ccbluex/avocado/ui/font/GameFontRenderer;", "getFont", "()Lnet/ccbluex/avocado/ui/font/GameFontRenderer;", "valueNameStringWidth", "", "getValueNameStringWidth", "()I", "drawValueName", "", "x", "", "y", "drawValue", "mouseX", "mouseY", "x2", "y2", "mouseClickMove", "clickedMouseButton", "timeSinceLastClick", "", "mouseClicked", "mouseButton", "mouseReleased", "state", "Avocado"})
public abstract class AbstractAugustusValueComponent<T extends Value<?>>
implements MinecraftInstance {
    @NotNull
    private final T value;
    @NotNull
    private final GameFontRenderer font;

    public AbstractAugustusValueComponent(@NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.font = Fonts.INSTANCE.getFontRegular40();
    }

    @NotNull
    public final T getValue() {
        return this.value;
    }

    @NotNull
    protected final GameFontRenderer getFont() {
        return this.font;
    }

    public final int getValueNameStringWidth() {
        return this.font.getStringWidth(((Value)this.value).getName() + ": ");
    }

    public void drawValueName(float x, float y) {
        this.font.drawString(((Value)this.value).getName() + ": ", x, y, new Color(200, 200, 200).getRGB());
    }

    public abstract float drawValue(int var1, int var2, float var3, float var4, float var5, float var6);

    public abstract float mouseClickMove(int var1, int var2, float var3, float var4, float var5, float var6, int var7, long var8);

    public abstract float mouseClicked(int var1, int var2, float var3, float var4, float var5, float var6, int var7);

    public void mouseReleased(int mouseX, int mouseY, int state) {
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }
}

