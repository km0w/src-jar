/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/utils/client/TabUtils;", "", "<init>", "()V", "tab", "", "textFields", "", "Lnet/minecraft/client/gui/GuiTextField;", "([Lnet/minecraft/client/gui/GuiTextField;)V", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTabUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabUtils.kt\nnet/ccbluex/avocado/utils/client/TabUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,31:1\n13474#2,3:32\n*S KotlinDebug\n*F\n+ 1 TabUtils.kt\nnet/ccbluex/avocado/utils/client/TabUtils\n*L\n13#1:32,3\n*E\n"})
public final class TabUtils {
    @NotNull
    public static final TabUtils INSTANCE = new TabUtils();

    private TabUtils() {
    }

    /*
     * WARNING - void declaration
     */
    public final void tab(GuiTextField ... textFields) {
        Intrinsics.checkNotNullParameter(textFields, "textFields");
        GuiTextField[] $this$forEachIndexed$iv = textFields;
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (GuiTextField item$iv : $this$forEachIndexed$iv) {
            void textField2;
            int n = index$iv++;
            GuiTextField guiTextField = item$iv;
            int i2 = n;
            boolean bl = false;
            if (!textField2.isFocused()) continue;
            textField2.setFocused(false);
            textFields[(i2 + (Keyboard.isKeyDown(42) ? -1 : 1) + textFields.length) % textFields.length].setFocused(true);
            return;
        }
        textFields[0].setFocused(true);
    }
}

