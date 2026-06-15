/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.fontmanager;

import java.awt.Color;
import java.io.File;
import java.util.Map;
import javax.swing.filechooser.FileFilter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.fontmanager.GuiFontManager;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.CustomFontInfo;
import net.ccbluex.avocado.ui.font.FontInfo;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRendererKt;
import net.ccbluex.avocado.utils.io.FileFilters;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002&'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\f\u0010\u001e\u001a\u00020\u001f*\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00060\tR\u00020\u0000X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2={"Lnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "status", "Lnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager$Status;", "fontListView", "Lnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager$GuiList;", "addButton", "Lnet/minecraft/client/gui/GuiButton;", "removeButton", "textField", "Lnet/minecraft/client/gui/GuiTextField;", "nameField", "sizeField", "initGui", "", "handleMouseInput", "keyTyped", "typedChar", "", "keyCode", "", "drawScreen", "mouseX", "mouseY", "partialTicks", "", "save", "", "Lnet/ccbluex/avocado/ui/font/CustomFontInfo;", "editFontInfo", "fontInfo", "Lnet/ccbluex/avocado/ui/font/FontInfo;", "actionPerformed", "button", "Status", "GuiList", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiFontManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiFontManager.kt\nnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager\n+ 2 GuiExtensions.kt\nnet/ccbluex/avocado/utils/ui/AbstractScreen\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,269:1\n46#2:270\n46#2:271\n46#2:272\n1863#3,2:273\n1863#3,2:278\n47#4,3:275\n51#4,3:280\n1#5:283\n*S KotlinDebug\n*F\n+ 1 GuiFontManager.kt\nnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager\n*L\n54#1:270\n57#1:271\n60#1:272\n84#1:273,2\n141#1:278,2\n123#1:275,3\n123#1:280,3\n*E\n"})
public final class GuiFontManager
extends AbstractScreen {
    @NotNull
    private final GuiScreen prevGui;
    @NotNull
    private Status status;
    private GuiList fontListView;
    private GuiButton addButton;
    private GuiButton removeButton;
    private GuiTextField textField;
    private GuiTextField nameField;
    private GuiTextField sizeField;

    public GuiFontManager(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
        this.status = Status.IDLE;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void initGui() {
        void $this$initGui_u24lambda_u245;
        void $this$initGui_u24lambda_u244;
        GuiTextField $this$initGui_u24lambda_u241;
        int y$iv;
        GuiTextField guiTextField;
        void $this$initGui_u24lambda_u240;
        AbstractScreen this_$iv;
        void y$iv2;
        int x$iv;
        FontRenderer fontRenderer$iv;
        int id$iv;
        GuiTextField guiTextField2;
        this.buttonList.clear();
        this.getTextFields().clear();
        int startPositionY = 22;
        int leftStartX = 5;
        int rightStartX = this.width - 80;
        int textFieldWidth = RangesKt.coerceAtLeast(this.width / 8, 70);
        Object object = this;
        int n = 2;
        FontRenderer fontRenderer = this.mc.fontRendererObj;
        Intrinsics.checkNotNullExpressionValue(fontRenderer, "fontRendererObj");
        FontRenderer fontRenderer2 = fontRenderer;
        int n2 = this.width - textFieldWidth - 10;
        int n3 = 10;
        int height$iv = 20;
        boolean $i$f$textField = false;
        GuiTextField guiTextField3 = guiTextField2 = new GuiTextField(id$iv, fontRenderer$iv, x$iv, (int)y$iv2, textFieldWidth, height$iv);
        AbstractScreen abstractScreen = this_$iv;
        GuiFontManager guiFontManager = this;
        boolean bl = false;
        $this$initGui_u24lambda_u240.setMaxStringLength(Integer.MAX_VALUE);
        Unit unit = Unit.INSTANCE;
        guiFontManager.textField = AbstractScreen.access$unaryPlus(abstractScreen, guiTextField2);
        this_$iv = this;
        id$iv = 3;
        FontRenderer fontRenderer3 = this.mc.fontRendererObj;
        Intrinsics.checkNotNullExpressionValue(fontRenderer3, "fontRendererObj");
        fontRenderer$iv = fontRenderer3;
        x$iv = startPositionY + 24;
        int height$iv2 = 20;
        boolean $i$f$textField2 = false;
        guiTextField2 = guiTextField = new GuiTextField(id$iv, fontRenderer$iv, leftStartX, y$iv, textFieldWidth, height$iv2);
        abstractScreen = this_$iv;
        guiFontManager = this;
        boolean bl2 = false;
        $this$initGui_u24lambda_u241.setMaxStringLength(Integer.MAX_VALUE);
        unit = Unit.INSTANCE;
        guiFontManager.nameField = AbstractScreen.access$unaryPlus(abstractScreen, guiTextField);
        this_$iv = this;
        id$iv = 4;
        FontRenderer fontRenderer4 = this.mc.fontRendererObj;
        Intrinsics.checkNotNullExpressionValue(fontRenderer4, "fontRendererObj");
        fontRenderer$iv = fontRenderer4;
        y$iv = startPositionY + 48;
        height$iv2 = 20;
        $i$f$textField2 = false;
        $this$initGui_u24lambda_u241 = guiTextField = new GuiTextField(id$iv, fontRenderer$iv, leftStartX, y$iv, textFieldWidth, height$iv2);
        abstractScreen = this_$iv;
        guiFontManager = this;
        boolean bl3 = false;
        $this$initGui_u24lambda_u244.setValidator(GuiFontManager::initGui$lambda$4$lambda$3);
        $this$initGui_u24lambda_u244.setMaxStringLength(3);
        unit = Unit.INSTANCE;
        guiFontManager.sizeField = AbstractScreen.access$unaryPlus(abstractScreen, guiTextField);
        this.unaryPlus(new GuiButton(12, leftStartX, startPositionY + 72, 70, 20, LanguageKt.translationButton("fontManager.edit", new Object[0])));
        this.addButton = this.unaryPlus(new GuiButton(10, rightStartX, startPositionY + 24, 70, 20, LanguageKt.translationButton("add", new Object[0])));
        this.removeButton = this.unaryPlus(new GuiButton(11, rightStartX, startPositionY + 48, 70, 20, LanguageKt.translationButton("remove", new Object[0])));
        this.unaryPlus(new GuiButton(0, rightStartX, this.height - 65, 70, 20, LanguageKt.translationButton("back", new Object[0])));
        Object id$iv2 = object = new GuiList(this);
        guiFontManager = this;
        boolean bl4 = false;
        $this$initGui_u24lambda_u245.registerScrollButtons(7, 8);
        guiFontManager.fontListView = object;
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        GuiList guiList = this.fontListView;
        if (guiList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontListView");
            guiList = null;
        }
        guiList.handleMouseInput();
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) {
        Iterable $this$forEach$iv = this.getTextFields();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            GuiTextField it = (GuiTextField)element$iv;
            boolean bl = false;
            if (!it.isFocused()) continue;
            it.textboxKeyTyped(typedChar, keyCode);
        }
        switch (keyCode) {
            case 1: {
                this.mc.displayGuiScreen(this.prevGui);
                break;
            }
            case 200: {
                GuiList guiList = this.fontListView;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    guiList = null;
                }
                GuiList guiList2 = guiList;
                guiList2.setSelectedSlot(guiList2.getSelectedSlot() - 1);
                break;
            }
            case 208: {
                GuiList guiList = this.fontListView;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    guiList = null;
                }
                GuiList guiList3 = guiList;
                guiList3.setSelectedSlot(guiList3.getSelectedSlot() + 1);
                break;
            }
            case 15: {
                GuiList guiList = this.fontListView;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    guiList = null;
                }
                GuiList guiList4 = guiList;
                guiList4.setSelectedSlot(guiList4.getSelectedSlot() + (Keyboard.isKeyDown(42) ? -1 : 1));
                break;
            }
            case 28: {
                GuiList guiList;
                GuiList guiList5 = this.fontListView;
                if (guiList5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    guiList5 = null;
                }
                if ((guiList = this.fontListView) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    guiList = null;
                }
                guiList5.elementClicked(guiList.getSelectedSlot(), true, 0, 0);
                break;
            }
            case 209: {
                GuiList guiList = this.fontListView;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    guiList = null;
                }
                guiList.scrollBy(this.height - 100);
                break;
            }
            case 201: {
                GuiList guiList = this.fontListView;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    guiList = null;
                }
                guiList.scrollBy(-this.height + 100);
                break;
            }
            case 78: {
                GuiButton guiButton = this.addButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addButton");
                    guiButton = null;
                }
                this.actionPerformed(guiButton);
                break;
            }
            case 12: 
            case 211: {
                GuiButton guiButton = this.removeButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("removeButton");
                    guiButton = null;
                }
                this.actionPerformed(guiButton);
                break;
            }
            default: {
                super.keyTyped(typedChar, keyCode);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this_$iv = AWTFontRenderer.Companion;
        $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            $i$a$-assumeNonVolatile-GuiFontManager$drawScreen$1 = false;
            this.drawBackground(0);
            v0 = this.fontListView;
            if (v0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                v0 = null;
            }
            v0.drawScreen(mouseX, mouseY, partialTicks);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString(LanguageKt.translationMenu("fontManager", new Object[0]), (float)this.width / 2.0f, 6.0f, 0xFFFFFF);
            count = Fonts.INSTANCE.getCustomFonts().size();
            if (count == 1) {
                var8_8 = new Object[]{count};
                v1 = LanguageKt.translationText("fontManager.customFonts", var8_8);
            } else {
                var8_8 = new Object[]{count};
                v1 = LanguageKt.translationText("fontManager.customFonts.plural", var8_8);
            }
            text = v1;
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString(text, (float)this.width / 2.0f, 18.0f, 0xFFFFFF);
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString(this.status.getText(), (float)this.width / 2.0f, 32.0f, 0xFFFFFF);
            $this$forEach$iv = this.getTextFields();
            $i$f$forEach = false;
            for (T element$iv : $this$forEach$iv) {
                it = (GuiTextField)element$iv;
                $i$a$-forEach-GuiFontManager$drawScreen$1$1 = false;
                it.drawTextBox();
            }
            v2 = this.nameField;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameField");
                v2 = null;
            }
            v3 = v2.getText();
            Intrinsics.checkNotNullExpressionValue(v3, "getText(...)");
            if (((CharSequence)v3).length() == 0) {
                v4 = this.nameField;
                if (v4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nameField");
                    v4 = null;
                }
                if (!v4.isFocused()) {
                    v5 = Fonts.INSTANCE.getFontProductSans45();
                    v6 = LanguageKt.translationText("fontManager.name", new Object[0]) + "...";
                    v7 = this.nameField;
                    if (v7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameField");
                        v7 = null;
                    }
                    v8 = (float)v7.xPosition + 4.0f;
                    v9 = this.nameField;
                    if (v9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameField");
                        v9 = null;
                    }
                    v5.drawStringWithShadow(v6, v8, (float)v9.yPosition + 7.0f, Color.GRAY.getRGB());
                }
            }
            if ((v10 = this.sizeField) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sizeField");
                v10 = null;
            }
            v11 = v10.getText();
            Intrinsics.checkNotNullExpressionValue(v11, "getText(...)");
            if (((CharSequence)v11).length() == 0) {
                v12 = this.sizeField;
                if (v12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sizeField");
                    v12 = null;
                }
                if (!v12.isFocused()) {
                    v13 = Fonts.INSTANCE.getFontProductSans45();
                    v14 = LanguageKt.translationText("fontManager.size", new Object[0]) + "...";
                    v15 = this.sizeField;
                    if (v15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sizeField");
                        v15 = null;
                    }
                    v16 = (float)v15.xPosition + 4.0f;
                    v17 = this.sizeField;
                    if (v17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sizeField");
                        v17 = null;
                    }
                    v13.drawStringWithShadow(v14, v16, (float)v17.yPosition + 7.0f, Color.GRAY.getRGB());
                }
            }
            if ((v18 = this.textField) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textField");
                v18 = null;
            }
            v19 = v18.getText();
            Intrinsics.checkNotNullExpressionValue(v19, "getText(...)");
            if (!(((CharSequence)v19).length() == 0)) ** GOTO lbl-1000
            v20 = this.textField;
            if (v20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textField");
                v20 = null;
            }
            if (!v20.isFocused()) {
                v21 = Fonts.INSTANCE.getFontProductSans45();
                v22 = LanguageKt.translationText("fontManager.preview", new Object[0]) + "...";
                v23 = this.textField;
                if (v23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textField");
                    v23 = null;
                }
                v21.drawStringWithShadow(v22, (float)v23.xPosition + 4.0f, 17.0f, Color.GRAY.getRGB());
            } else lbl-1000:
            // 2 sources

            {
                if ((v24 = this.fontListView) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    v24 = null;
                }
                font = v24.getSelectedEntry().getValue();
                v25 = this.textField;
                if (v25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textField");
                    v25 = null;
                }
                GameFontRendererKt.drawCenteredString(font, v25.getText(), (float)this.width * 0.5f, (float)this.height - 40.0f + (float)font.FONT_HEIGHT * 0.5f, Color.WHITE.getRGB());
            }
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private final Object save(CustomFontInfo $this$save) {
        Object object = Fonts.INSTANCE.registerCustomAWTFont($this$save, true);
        if (object == null) {
            CustomFontInfo $this$save_u24lambda_u249 = $this$save;
            boolean bl = false;
            this.status = Status.FAILED_TO_LOAD;
            object = Unit.INSTANCE;
        }
        return object;
    }

    private final void editFontInfo(FontInfo fontInfo) {
        CustomFontInfo origin;
        Integer newSize;
        String string;
        GuiTextField guiTextField = this.nameField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameField");
            guiTextField = null;
        }
        String it = string = guiTextField.getText();
        boolean bl = false;
        Intrinsics.checkNotNull(it);
        String newName = !StringsKt.isBlank(it) ? string : null;
        GuiTextField guiTextField2 = this.sizeField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sizeField");
            guiTextField2 = null;
        }
        String string2 = guiTextField2.getText();
        Intrinsics.checkNotNullExpressionValue(string2, "getText(...)");
        Integer n = StringsKt.toIntOrNull(string2);
        Integer n2 = newSize = n != null ? Integer.valueOf(RangesKt.coerceIn(n, 1, 500)) : null;
        if (newName == null && newSize == null) {
            return;
        }
        CustomFontInfo customFontInfo = Fonts.INSTANCE.removeCustomFont(fontInfo);
        if (customFontInfo == null) {
            GuiFontManager $this$editFontInfo_u24lambda_u2411 = this;
            boolean bl2 = false;
            $this$editFontInfo_u24lambda_u2411.status = Status.FAILED_TO_REMOVE;
            return;
        }
        CustomFontInfo edited = origin = customFontInfo;
        if (newName != null) {
            edited = CustomFontInfo.copy$default(edited, newName, null, 0, 6, null);
        }
        if (newSize != null) {
            edited = CustomFontInfo.copy$default(edited, null, null, newSize, 3, null);
        }
        this.save(edited);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (!button.enabled) {
            return;
        }
        switch (button.id) {
            case 0: {
                this.mc.displayGuiScreen(this.prevGui);
                break;
            }
            case 10: {
                var4_2 = new FileFilter[]{FileFilters.FONT};
                v0 = MiscUtils.openFileChooser(var4_2, false);
                if (v0 == null) ** GOTO lbl16
                it = var5_5 = v0;
                $i$a$-takeIf-GuiFontManager$actionPerformed$file$1 = false;
                v0 = it.isFile() != false ? var5_5 : null;
                if (v0 != null) ** GOTO lbl20
lbl16:
                // 2 sources

                $this$actionPerformed_u24lambda_u2413 = this;
                $i$a$-run-GuiFontManager$actionPerformed$file$2 = false;
                $this$actionPerformed_u24lambda_u2413.status = Status.FAILED_TO_LOAD;
                return;
lbl20:
                // 1 sources

                file = v0;
                directory = FileManager.INSTANCE.getFontsDir();
                targetFile = new File(directory, file.getName());
                if (!targetFile.exists()) {
                    FilesKt.copyTo$default(file, targetFile, true, 0, 4, null);
                }
                fontFile = FilesKt.relativeTo(targetFile, directory).getPath();
                v1 = file.getName();
                Intrinsics.checkNotNullExpressionValue(v1, "getName(...)");
                Intrinsics.checkNotNull(fontFile);
                defaultInfo = new CustomFontInfo(v1, fontFile, 20);
                this.save(defaultInfo);
                break;
            }
            case 11: {
                v2 = this.fontListView;
                if (v2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    v2 = null;
                }
                it = var4_3 = v2.getSelectedEntry().getKey();
                $i$a$-takeIf-GuiFontManager$actionPerformed$fontInfo$1 = false;
                v3 = it.isCustom() != false ? var4_3 : null;
                if (v3 == null) {
                    return;
                }
                fontInfo = v3;
                Fonts.INSTANCE.removeCustomFont(fontInfo);
                break;
            }
            case 12: {
                v4 = this.fontListView;
                if (v4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fontListView");
                    v4 = null;
                }
                it = var4_4 = v4.getSelectedEntry().getKey();
                $i$a$-takeIf-GuiFontManager$actionPerformed$fontInfo$2 = false;
                v5 = it.isCustom() != false ? var4_4 : null;
                if (v5 == null) {
                    return;
                }
                fontInfo = v5;
                this.editFontInfo(fontInfo);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean initGui$lambda$4$lambda$3(String it) {
        CharSequence charSequence = it;
        if (charSequence == null) return true;
        if (StringsKt.isBlank(charSequence)) {
            return true;
        }
        boolean bl = false;
        if (bl) return true;
        Integer n = StringsKt.toIntOrNull(it);
        if (n == null) return false;
        Integer n2 = n;
        int i2 = ((Number)n2).intValue();
        boolean bl2 = false;
        if (1 > i2) return false;
        if (i2 >= 501) return false;
        boolean bl3 = true;
        if (!bl3) return false;
        Integer n3 = n2;
        if (n3 == null) return false;
        return true;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u000f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0007H\u0014J\b\u0010 \u001a\u00020\u0018H\u0014J8\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0014R$\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006'"}, d2={"Lnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager$GuiList;", "Lnet/minecraft/client/gui/GuiSlot;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager;Lnet/minecraft/client/gui/GuiScreen;)V", "getSize", "", "value", "selectedSlot", "getSelectedSlot", "()I", "setSelectedSlot", "(I)V", "defaultEntry", "net/ccbluex/avocado/ui/client/fontmanager/GuiFontManager$GuiList$defaultEntry$1", "Lnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager$GuiList$defaultEntry$1;", "selectedEntry", "", "Lnet/ccbluex/avocado/ui/font/FontInfo;", "Lnet/minecraft/client/gui/FontRenderer;", "getSelectedEntry", "()Ljava/util/Map$Entry;", "elementClicked", "", "clickedElement", "doubleClick", "", "var3", "var4", "isSelected", "p0", "drawBackground", "drawSlot", "id", "x", "y", "var5", "var6", "Avocado"})
    private final class GuiList
    extends GuiSlot {
        private int selectedSlot;
        @NotNull
        private final defaultEntry.1 defaultEntry;

        public GuiList(GuiScreen prevGui) {
            Intrinsics.checkNotNullParameter(prevGui, "prevGui");
            super(GuiFontManager.this.mc, prevGui.width, prevGui.height, 40, prevGui.height - 40, 30);
            this.selectedSlot = -1;
            this.defaultEntry = new Map.Entry<FontInfo, FontRenderer>(this){
                final /* synthetic */ GuiList this$0;
                {
                    this.this$0 = $receiver;
                }

                public FontInfo getKey() {
                    return Fonts.INSTANCE.getMinecraftFontInfo();
                }

                public FontRenderer getValue() {
                    FontRenderer fontRenderer = GuiList.access$getMc$p$s2037200985((GuiList)this.this$0).fontRendererObj;
                    Intrinsics.checkNotNullExpressionValue(fontRenderer, "fontRendererObj");
                    return fontRenderer;
                }

                public FontRenderer setValue(FontRenderer newValue) {
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                }
            };
        }

        @Override
        protected int getSize() {
            return Fonts.INSTANCE.getCustomFonts().size();
        }

        public final int getSelectedSlot() {
            return this.selectedSlot;
        }

        public final void setSelectedSlot(int value) {
            this.selectedSlot = this.getSize() == 0 ? -1 : (value + this.getSize()) % this.getSize();
        }

        @NotNull
        public final Map.Entry<FontInfo, FontRenderer> getSelectedEntry() {
            return CollectionsKt.elementAtOrElse((Iterable)Fonts.INSTANCE.getCustomFonts().entrySet(), this.selectedSlot, arg_0 -> GuiList._get_selectedEntry_$lambda$0(this, arg_0));
        }

        @Override
        public void elementClicked(int clickedElement, boolean doubleClick, int var3, int var4) {
            this.setSelectedSlot(clickedElement);
        }

        @Override
        protected boolean isSelected(int p0) {
            return p0 == this.selectedSlot;
        }

        @Override
        protected void drawBackground() {
        }

        @Override
        protected void drawSlot(int id, int x, int y, int var4, int var5, int var6) {
            FontInfo fontInfo = (FontInfo)((Map.Entry)CollectionsKt.elementAt((Iterable)Fonts.INSTANCE.getCustomFonts().entrySet(), id)).getKey();
            GameFontRendererKt.drawCenteredString(Fonts.INSTANCE.getMinecraftFont(), fontInfo.getName() + " - " + fontInfo.getSize(), (float)this.width / 2.0f, (float)y + 2.0f, Color.WHITE.getRGB(), true);
        }

        private static final Map.Entry _get_selectedEntry_$lambda$0(GuiList this$0, int it) {
            return this$0.defaultEntry;
        }

        public static final /* synthetic */ Minecraft access$getMc$p$s2037200985(GuiList $this) {
            return $this.mc;
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/ui/client/fontmanager/GuiFontManager$Status;", "", "text", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "IDLE", "FAILED_TO_LOAD", "FAILED_TO_REMOVE", "Avocado"})
    private static final class Status
    extends Enum<Status> {
        @NotNull
        private final String text;
        public static final /* enum */ Status IDLE = new Status("\u00a77Idle...");
        public static final /* enum */ Status FAILED_TO_LOAD = new Status("\u00a7cFailed to load font file!");
        public static final /* enum */ Status FAILED_TO_REMOVE = new Status("\u00a7cFailed to remove font info!");
        private static final /* synthetic */ Status[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private Status(String text) {
            this.text = text;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public static Status[] values() {
            return (Status[])$VALUES.clone();
        }

        public static Status valueOf(String value) {
            return Enum.valueOf(Status.class, value);
        }

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = statusArray = new Status[]{Status.IDLE, Status.FAILED_TO_LOAD, Status.FAILED_TO_REMOVE};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

