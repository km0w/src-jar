/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.ui;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\u0006*\u0002H\u000bH\u0084\u0002\u00a2\u0006\u0002\u0010\fJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014J\u001c\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\u0013*\u0002H\u000bH\u0084\u0002\u00a2\u0006\u0002\u0010\u0014JW\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u001e\u00a2\u0006\u0002\b\u001fH\u0084\b\u00f8\u0001\u0000R$\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006 "}, d2={"Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "()V", "textFields", "Ljava/util/ArrayList;", "Lnet/minecraft/client/gui/GuiTextField;", "Lkotlin/collections/ArrayList;", "getTextFields", "()Ljava/util/ArrayList;", "unaryPlus", "T", "(Lnet/minecraft/client/gui/GuiTextField;)Lnet/minecraft/client/gui/GuiTextField;", "mouseClicked", "", "mouseX", "", "mouseY", "mouseButton", "Lnet/minecraft/client/gui/GuiButton;", "(Lnet/minecraft/client/gui/GuiButton;)Lnet/minecraft/client/gui/GuiButton;", "textField", "id", "fontRenderer", "Lnet/minecraft/client/gui/FontRenderer;", "x", "y", "width", "height", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiExtensions.kt\nnet/ccbluex/avocado/utils/ui/AbstractScreen\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n1863#2,2:211\n*S KotlinDebug\n*F\n+ 1 GuiExtensions.kt\nnet/ccbluex/avocado/utils/ui/AbstractScreen\n*L\n26#1:211,2\n*E\n"})
public abstract class AbstractScreen
extends GuiScreen {
    @NotNull
    private final ArrayList<GuiTextField> textFields = new ArrayList();

    @NotNull
    protected final ArrayList<GuiTextField> getTextFields() {
        return this.textFields;
    }

    @NotNull
    protected final <T extends GuiTextField> T unaryPlus(@NotNull T $this$unaryPlus) {
        Intrinsics.checkNotNullParameter($this$unaryPlus, "<this>");
        this.textFields.add($this$unaryPlus);
        return $this$unaryPlus;
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        Iterable $this$forEach$iv = this.textFields;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            GuiTextField it = (GuiTextField)element$iv;
            boolean bl = false;
            it.mouseClicked(mouseX, mouseY, mouseButton);
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @NotNull
    protected final <T extends GuiButton> T unaryPlus(@NotNull T $this$unaryPlus) {
        Intrinsics.checkNotNullParameter($this$unaryPlus, "<this>");
        this.buttonList.add($this$unaryPlus);
        return $this$unaryPlus;
    }

    @NotNull
    protected final GuiTextField textField(int id, @NotNull FontRenderer fontRenderer, int x, int y, int width, int height, @NotNull Function1<? super GuiTextField, Unit> block) {
        Intrinsics.checkNotNullParameter(fontRenderer, "fontRenderer");
        Intrinsics.checkNotNullParameter(block, "block");
        boolean $i$f$textField = false;
        GuiTextField guiTextField = new GuiTextField(id, fontRenderer, x, y, width, height);
        block.invoke(guiTextField);
        return this.unaryPlus(guiTextField);
    }

    public static /* synthetic */ GuiTextField textField$default(AbstractScreen $this, int id, FontRenderer fontRenderer, int x, int y, int width, int height, Function1 block, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: textField");
        }
        if ((n & 0x40) != 0) {
            block = textField.1.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fontRenderer, "fontRenderer");
        Intrinsics.checkNotNullParameter(block, "block");
        boolean $i$f$textField = false;
        object = new GuiTextField(id, fontRenderer, x, y, width, height);
        block.invoke(object);
        return $this.unaryPlus((GuiTextField)object);
    }
}

