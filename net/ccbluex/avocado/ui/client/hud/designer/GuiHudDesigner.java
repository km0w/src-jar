/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.designer;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.designer.EditorPanel;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.utils.ui.EditableText;
import net.ccbluex.avocado.utils.ui.GuiExtensionsKt;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J \u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0014J \u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0014J\b\u0010!\u001a\u00020\u0016H\u0016J\u0018\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0019H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006&"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/designer/GuiHudDesigner;", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "()V", "editorPanel", "Lnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel;", "value", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "selectedElement", "getSelectedElement", "()Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "setSelectedElement", "(Lnet/ccbluex/avocado/ui/client/hud/element/Element;)V", "buttonAction", "", "elementEditableText", "Lnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel$ElementEditableText;", "getElementEditableText", "()Lnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel$ElementEditableText;", "setElementEditableText", "(Lnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel$ElementEditableText;)V", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "mouseClicked", "mouseButton", "mouseReleased", "state", "onGuiClosed", "keyTyped", "typedChar", "", "keyCode", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiHudDesigner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiHudDesigner.kt\nnet/ccbluex/avocado/ui/client/hud/designer/GuiHudDesigner\n+ 2 GuiExtensions.kt\nnet/ccbluex/avocado/utils/ui/EditableText\n*L\n1#1,130:1\n130#2,38:131\n*S KotlinDebug\n*F\n+ 1 GuiHudDesigner.kt\nnet/ccbluex/avocado/ui/client/hud/designer/GuiHudDesigner\n*L\n126#1:131,38\n*E\n"})
public final class GuiHudDesigner
extends GuiScreen {
    @NotNull
    private EditorPanel editorPanel = new EditorPanel(this, 2, 2);
    @Nullable
    private Element selectedElement;
    private boolean buttonAction;
    @Nullable
    private EditorPanel.ElementEditableText elementEditableText;

    @Nullable
    public final Element getSelectedElement() {
        return this.selectedElement;
    }

    public final void setSelectedElement(@Nullable Element value) {
        EditorPanel.ElementEditableText elementEditableText = this.elementEditableText;
        if (!Intrinsics.areEqual(elementEditableText != null ? elementEditableText.getElement() : null, value)) {
            this.elementEditableText = null;
        }
        this.selectedElement = value;
    }

    @Nullable
    public final EditorPanel.ElementEditableText getElementEditableText() {
        return this.elementEditableText;
    }

    public final void setElementEditableText(@Nullable EditorPanel.ElementEditableText elementEditableText) {
        this.elementEditableText = elementEditableText;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.editorPanel = new EditorPanel(this, this.width / 2, this.height / 2);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        HUD.INSTANCE.render(true);
        HUD.INSTANCE.handleMouseMove(mouseX, mouseY);
        if (!CollectionsKt.contains((Iterable)HUD.INSTANCE.getElements(), this.selectedElement)) {
            this.setSelectedElement(null);
        }
        int wheel = Mouse.getDWheel();
        this.editorPanel.drawPanel(mouseX, mouseY, wheel);
        if (wheel != 0) {
            for (Element element : HUD.INSTANCE.getElements()) {
                if (!element.isInBorder((double)((float)mouseX / element.getScale()) - element.getRenderX(), (double)((float)mouseY / element.getScale()) - element.getRenderY())) continue;
                element.setScale(element.getScale() + (wheel > 0 ? 0.05f : -0.05f));
                break;
            }
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        block7: {
            block6: {
                super.mouseClicked(mouseX, mouseY, mouseButton);
                if (this.buttonAction) {
                    this.buttonAction = false;
                    return;
                }
                HUD.INSTANCE.handleMouseClick(mouseX, mouseY, mouseButton);
                int n = this.editorPanel.getX();
                boolean bl = mouseX <= this.editorPanel.getX() + this.editorPanel.getWidth() ? n <= mouseX : false;
                if (!bl) break block6;
                n = this.editorPanel.getY();
                if (mouseY <= this.editorPanel.getY() + Math.min(this.editorPanel.getRealHeight(), 200) ? n <= mouseY : false) break block7;
            }
            this.setSelectedElement(null);
            this.editorPanel.setCreate(false);
        }
        if (mouseButton == 0) {
            for (Element element : HUD.INSTANCE.getElements()) {
                if (!element.isInBorder((double)((float)mouseX / element.getScale()) - element.getRenderX(), (double)((float)mouseY / element.getScale()) - element.getRenderY())) continue;
                this.setSelectedElement(element);
                break;
            }
        }
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        super.mouseReleased(mouseX, mouseY, state);
        HUD.INSTANCE.handleMouseReleased();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        this.elementEditableText = null;
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getHudConfig(), false, 2, null);
        super.onGuiClosed();
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        Object object;
        switch (keyCode) {
            case 211: {
                if (this.selectedElement == null) break;
                Element element = this.selectedElement;
                Intrinsics.checkNotNull(element);
                HUD.INSTANCE.removeElement(this, element);
                break;
            }
            case 1: {
                if (this.elementEditableText != null) {
                    this.elementEditableText = null;
                    break;
                }
                this.setSelectedElement(null);
                this.editorPanel.setCreate(false);
                break;
            }
            default: {
                HUD.INSTANCE.handleKey(typedChar, keyCode);
            }
        }
        if ((object = this.elementEditableText) != null && (object = ((EditorPanel.ElementEditableText)object).getChosenText()) != null) {
            Object this_$iv = object;
            boolean $i$f$processInput = false;
            if (keyCode == 14) {
                ((EditableText)this_$iv).deleteAtCursor(1);
            } else {
                int[] nArray = new int[]{203, 205};
                if (ArraysKt.contains(nArray, keyCode)) {
                    ((EditableText)this_$iv).moveCursorBy(keyCode == 203 ? -1 : 1);
                } else {
                    nArray = new int[]{208, 200};
                    if (ArraysKt.contains(nArray, keyCode)) {
                        int it = keyCode == 208 ? 1 : -1;
                        boolean bl = false;
                        this.editorPanel.moveRGBAIndexBy(it);
                    } else if (keyCode == 46 && GuiExtensionsKt.isCtrlPressed() && ((EditableText)this_$iv).selectionActive()) {
                        Integer n = ((EditableText)this_$iv).getSelectionStart();
                        Intrinsics.checkNotNull(n);
                        int n2 = n;
                        Integer n3 = ((EditableText)this_$iv).getSelectionEnd();
                        Intrinsics.checkNotNull(n3);
                        int start$iv = Math.min(n2, n3);
                        Integer n4 = ((EditableText)this_$iv).getSelectionStart();
                        Intrinsics.checkNotNull(n4);
                        int n5 = n4;
                        Integer n6 = ((EditableText)this_$iv).getSelectionEnd();
                        Intrinsics.checkNotNull(n6);
                        int end$iv = Math.max(n5, n6);
                        String string = ((EditableText)this_$iv).getString().substring(start$iv, end$iv);
                        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                        GuiScreen.setClipboardString(string);
                    } else if (keyCode == 47 && GuiExtensionsKt.isCtrlPressed()) {
                        String string = GuiScreen.getClipboardString();
                        if (string != null) {
                            String pastedText$iv = string;
                            boolean bl = false;
                            ((EditableText)this_$iv).insertAtCursor(pastedText$iv);
                        }
                    } else if (keyCode == 30 && GuiExtensionsKt.isCtrlPressed()) {
                        ((EditableText)this_$iv).selectAll();
                    } else if (GuiExtensionsKt.isValidInput(typedChar, (EditableText)this_$iv)) {
                        ((EditableText)this_$iv).insertAtCursor(String.valueOf(typedChar));
                    }
                }
            }
            ((EditableText)this_$iv).updateText(((EditableText)this_$iv).getString());
        }
        super.keyTyped(typedChar, keyCode);
    }
}

