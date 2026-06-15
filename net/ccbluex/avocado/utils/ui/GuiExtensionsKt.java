/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.ui.EditableText;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0016\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"isCtrlPressed", "", "isValidInput", "typedChar", "", "text", "Lnet/ccbluex/avocado/utils/ui/EditableText;", "Avocado"})
public final class GuiExtensionsKt {
    public static final boolean isCtrlPressed() {
        return Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
    }

    public static final boolean isValidInput(char typedChar, @NotNull EditableText text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String nextString = text.getString() + typedChar;
        return text.getValue() instanceof ColorValue ? text.getValidator().invoke((String)(text.selectionActive() ? String.valueOf(typedChar) : nextString)) : ColorUtils.INSTANCE.isAllowedCharacter(typedChar) || typedChar == '\u00a7';
    }
}

