/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.io.File;
import java.util.Locale;
import javax.swing.filechooser.FileFilter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.file.configs.models.ClientConfiguration;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.lang.LanguageManager;
import net.ccbluex.avocado.ui.client.GuiSliderMCP;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.io.FileFilters;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.render.shader.Background;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0014J \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0019H\u0014J \u0010!\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0019H\u0016J\b\u0010#\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiClientConfiguration;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "getPrevGui", "()Lnet/minecraft/client/gui/GuiScreen;", "languageButton", "Lnet/minecraft/client/gui/GuiButton;", "backgroundButton", "particlesButton", "altsModeButton", "unformattedAltsButton", "altsSlider", "Lnet/ccbluex/avocado/ui/client/GuiSliderMCP;", "titleButton", "altPrefixField", "Lnet/minecraft/client/gui/GuiTextField;", "initGui", "", "actionPerformed", "button", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "keyTyped", "typedChar", "", "keyCode", "mouseClicked", "mouseButton", "onGuiClosed", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiClientConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiClientConfiguration.kt\nnet/ccbluex/avocado/ui/client/GuiClientConfiguration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1#2:283\n*E\n"})
public final class GuiClientConfiguration
extends AbstractScreen {
    @NotNull
    private final GuiScreen prevGui;
    private GuiButton languageButton;
    private GuiButton backgroundButton;
    private GuiButton particlesButton;
    private GuiButton altsModeButton;
    private GuiButton unformattedAltsButton;
    private GuiSliderMCP altsSlider;
    private GuiButton titleButton;
    private GuiTextField altPrefixField;

    public GuiClientConfiguration(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
    }

    @NotNull
    public final GuiScreen getPrevGui() {
        return this.prevGui;
    }

    @Override
    public void initGui() {
        CharSequence charSequence;
        GuiClientConfiguration guiClientConfiguration;
        GuiClientConfiguration guiClientConfiguration2;
        this.titleButton = this.unaryPlus(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 25, "Client title (" + (ClientConfiguration.INSTANCE.getClientTitle() ? "On" : "Off") + ")"));
        GuiClientConfiguration guiClientConfiguration3 = this;
        GuiClientConfiguration guiClientConfiguration4 = this;
        int n = 7;
        int n2 = this.width / 2 - 100;
        int n3 = this.height / 4 + 50;
        Object object = ClientConfiguration.INSTANCE.getOverrideLanguage();
        if (StringsKt.isBlank((CharSequence)object)) {
            int n4 = n3;
            int n5 = n2;
            int n6 = n;
            guiClientConfiguration2 = guiClientConfiguration4;
            guiClientConfiguration = guiClientConfiguration3;
            boolean bl = false;
            String string = "Game";
            guiClientConfiguration3 = guiClientConfiguration;
            guiClientConfiguration4 = guiClientConfiguration2;
            n = n6;
            n2 = n5;
            n3 = n4;
            charSequence = string;
        } else {
            charSequence = object;
        }
        String string = "Language (" + charSequence + ")";
        int n7 = n3;
        int n8 = n2;
        int n9 = n;
        guiClientConfiguration3.languageButton = guiClientConfiguration4.unaryPlus(new GuiButton(n9, n8, n7, string));
        this.backgroundButton = this.unaryPlus(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 25 + 75, "Enabled (" + (ClientConfiguration.INSTANCE.getCustomBackground() ? "On" : "Off") + ")"));
        this.particlesButton = this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 25 + 75 + 25, "Particles (" + (ClientConfiguration.INSTANCE.getParticles() ? "On" : "Off") + ")"));
        this.unaryPlus(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 25 + 75 + 50, 98, 20, "Change wallpaper"));
        this.unaryPlus(new GuiButton(3, this.width / 2 + 2, this.height / 4 + 25 + 75 + 50, 98, 20, "Reset wallpaper"));
        this.altsModeButton = this.unaryPlus(new GuiButton(6, this.width / 2 - 100, this.height / 4 + 25 + 185, "Random alts mode (" + (ClientConfiguration.INSTANCE.getStylisedAlts() ? "Stylised" : "Legacy") + ")"));
        this.altsSlider = (GuiSliderMCP)this.unaryPlus((GuiButton)new GuiSliderMCP(-1, this.width / 2 - 100, this.height / 4 + 210 + 25, 200, 20, (ClientConfiguration.INSTANCE.getStylisedAlts() && ClientConfiguration.INSTANCE.getUnformattedAlts() ? "Random alt max" : "Random alt") + " length (", ")", 6.0, 16.0, ClientConfiguration.INSTANCE.getAltsLength(), GuiClientConfiguration::initGui$lambda$1));
        Object bl = object = new GuiButton(5, this.width / 2 - 100, this.height / 4 + 235 + 25, "Unformatted alt names (" + (ClientConfiguration.INSTANCE.getUnformattedAlts() ? "On" : "Off") + ")");
        guiClientConfiguration2 = this;
        guiClientConfiguration = this;
        boolean bl2 = false;
        it.enabled = ClientConfiguration.INSTANCE.getStylisedAlts();
        Unit unit = Unit.INSTANCE;
        guiClientConfiguration.unformattedAltsButton = guiClientConfiguration2.unaryPlus(object);
        this.altPrefixField = new GuiTextField(2, Fonts.INSTANCE.getFontProductSans40(), this.width / 2 - 100, this.height / 4 + 260 + 25, 200, 20);
        GuiTextField guiTextField = this.altPrefixField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
            guiTextField = null;
        }
        guiTextField.setMaxStringLength(16);
        this.unaryPlus(new GuiButton(8, this.width / 2 - 100, this.height / 4 + 25 + 25 + 275, "Back"));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        switch (button.id) {
            case 0: {
                ClientConfiguration.INSTANCE.setCustomBackground(!ClientConfiguration.INSTANCE.getCustomBackground());
                GuiButton guiButton = this.backgroundButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundButton");
                    guiButton = null;
                }
                guiButton.displayString = "Enabled (" + (ClientConfiguration.INSTANCE.getCustomBackground() ? "On" : "Off") + ")";
                break;
            }
            case 1: {
                ClientConfiguration.INSTANCE.setParticles(!ClientConfiguration.INSTANCE.getParticles());
                GuiButton guiButton = this.particlesButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("particlesButton");
                    guiButton = null;
                }
                guiButton.displayString = "Particles (" + (ClientConfiguration.INSTANCE.getParticles() ? "On" : "Off") + ")";
                break;
            }
            case 4: {
                ClientConfiguration.INSTANCE.setClientTitle(!ClientConfiguration.INSTANCE.getClientTitle());
                GuiButton guiButton = this.titleButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleButton");
                    guiButton = null;
                }
                guiButton.displayString = "Client title (" + (ClientConfiguration.INSTANCE.getClientTitle() ? "On" : "Off") + ")";
                ClientConfiguration.INSTANCE.updateClientWindow();
                break;
            }
            case 5: {
                ClientConfiguration.INSTANCE.setUnformattedAlts(!ClientConfiguration.INSTANCE.getUnformattedAlts());
                GuiButton guiButton = this.unformattedAltsButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unformattedAltsButton");
                    guiButton = null;
                }
                guiButton.displayString = "Unformatted alt names (" + (ClientConfiguration.INSTANCE.getUnformattedAlts() ? "On" : "Off") + ")";
                GuiSliderMCP guiSliderMCP = this.altsSlider;
                if (guiSliderMCP == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsSlider");
                    guiSliderMCP = null;
                }
                guiSliderMCP.setDispString((ClientConfiguration.INSTANCE.getUnformattedAlts() ? "Max random alt" : "Random alt") + " length (");
                GuiSliderMCP guiSliderMCP2 = this.altsSlider;
                if (guiSliderMCP2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsSlider");
                    guiSliderMCP2 = null;
                }
                guiSliderMCP2.updateSlider();
                break;
            }
            case 6: {
                ClientConfiguration.INSTANCE.setStylisedAlts(!ClientConfiguration.INSTANCE.getStylisedAlts());
                GuiButton guiButton = this.altsModeButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsModeButton");
                    guiButton = null;
                }
                guiButton.displayString = "Random alts mode (" + (ClientConfiguration.INSTANCE.getStylisedAlts() ? "Stylised" : "Legacy") + ")";
                GuiSliderMCP guiSliderMCP = this.altsSlider;
                if (guiSliderMCP == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsSlider");
                    guiSliderMCP = null;
                }
                guiSliderMCP.setDispString((ClientConfiguration.INSTANCE.getStylisedAlts() && ClientConfiguration.INSTANCE.getUnformattedAlts() ? "Max random alt" : "Random alt") + " length (");
                GuiSliderMCP guiSliderMCP3 = this.altsSlider;
                if (guiSliderMCP3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsSlider");
                    guiSliderMCP3 = null;
                }
                guiSliderMCP3.updateSlider();
                GuiButton guiButton2 = this.unformattedAltsButton;
                if (guiButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unformattedAltsButton");
                    guiButton2 = null;
                }
                guiButton2.enabled = ClientConfiguration.INSTANCE.getStylisedAlts();
                break;
            }
            case 2: {
                Object destFile;
                Avocado avocado;
                FileFilter[] fileFilterArray = new FileFilter[]{FileFilters.IMAGE, FileFilters.SHADER};
                File file = MiscUtils.openFileChooser$default(fileFilterArray, false, 2, null);
                if (file == null) {
                    return;
                }
                File file2 = file;
                Avocado.INSTANCE.setBackground(null);
                if (FileManager.INSTANCE.getBackgroundImageFile().exists()) {
                    FilesKt.deleteRecursively(FileManager.INSTANCE.getBackgroundImageFile());
                }
                if (FileManager.INSTANCE.getBackgroundShaderFile().exists()) {
                    FilesKt.deleteRecursively(FileManager.INSTANCE.getBackgroundShaderFile());
                }
                String fileExtension = FilesKt.getExtension(file2);
                Avocado avocado2 = Avocado.INSTANCE;
                try {
                    File file3;
                    avocado = avocado2;
                    String string = fileExtension.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                    switch (string) {
                        case "png": {
                            file3 = FileManager.INSTANCE.getBackgroundImageFile();
                            break;
                        }
                        case "shader": 
                        case "frag": 
                        case "glsl": {
                            file3 = FileManager.INSTANCE.getBackgroundShaderFile();
                            break;
                        }
                        default: {
                            MiscUtils.showMessageDialog$default("Error", "Invalid file extension: " + fileExtension, 0, 4, null);
                            return;
                        }
                    }
                    destFile = file3;
                    FilesKt.copyTo$default(file2, (File)destFile, false, 0, 6, null);
                    destFile = Background.Companion.fromFile((File)destFile);
                }
                catch (Exception exception) {
                    void e2;
                    avocado = avocado2;
                    MiscUtils.showErrorPopup$default((Throwable)e2, null, null, 3, null);
                    if (FileManager.INSTANCE.getBackgroundImageFile().exists()) {
                        FilesKt.deleteRecursively(FileManager.INSTANCE.getBackgroundImageFile());
                    }
                    if (FileManager.INSTANCE.getBackgroundShaderFile().exists()) {
                        FilesKt.deleteRecursively(FileManager.INSTANCE.getBackgroundShaderFile());
                    }
                    destFile = null;
                }
                avocado.setBackground((Background)destFile);
                break;
            }
            case 3: {
                Avocado.INSTANCE.setBackground(null);
                if (FileManager.INSTANCE.getBackgroundImageFile().exists()) {
                    FilesKt.deleteRecursively(FileManager.INSTANCE.getBackgroundImageFile());
                }
                if (!FileManager.INSTANCE.getBackgroundShaderFile().exists()) break;
                FilesKt.deleteRecursively(FileManager.INSTANCE.getBackgroundShaderFile());
                break;
            }
            case 7: {
                CharSequence charSequence;
                CharSequence charSequence2;
                int languageIndex;
                int n = languageIndex = ArraysKt.indexOf(LanguageManager.INSTANCE.getKnownLanguages(), ClientConfiguration.INSTANCE.getOverrideLanguage());
                ClientConfiguration.INSTANCE.setOverrideLanguage(n == -1 ? ArraysKt.first(LanguageManager.INSTANCE.getKnownLanguages()) : (n == LanguageManager.INSTANCE.getKnownLanguages().length - 1 ? "" : LanguageManager.INSTANCE.getKnownLanguages()[languageIndex + 1]));
                GuiButton guiButton = this.languageButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("languageButton");
                    guiButton = null;
                }
                if (StringsKt.isBlank(charSequence2 = (CharSequence)ClientConfiguration.INSTANCE.getOverrideLanguage())) {
                    GuiButton guiButton3 = guiButton;
                    boolean bl = false;
                    charSequence = "Game";
                    guiButton = guiButton3;
                } else {
                    charSequence = charSequence2;
                }
                guiButton.displayString = "Language (" + charSequence + ")";
                break;
            }
            case 8: {
                this.mc.displayGuiScreen(this.prevGui);
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawBackground(0);
        Fonts.INSTANCE.getFontBold180().drawCenteredString(LanguageKt.translationMenu("configuration", new Object[0]), (float)this.width / 2.0f, (float)this.height / 8.0f + 5.0f, 0xFFFFFF, true);
        Fonts.INSTANCE.getFontProductSans45().drawString("Window", (float)this.width / 2.0f - 98.0f, (float)this.height / 4.0f + 15.0f, 0xFFFFFF, true);
        Fonts.INSTANCE.getFontProductSans45().drawString("Background", (float)this.width / 2.0f - 98.0f, (float)this.height / 4.0f + 90.0f, 0xFFFFFF, true);
        Fonts.INSTANCE.getFontProductSans40().drawString("Supported background types: (.png, .frag, .glsl)", (float)this.width / 2.0f - 98.0f, (float)this.height / 4.0f + (float)100 + (float)75, 0xFFFFFF, true);
        Fonts.INSTANCE.getFontProductSans45().drawString(LanguageKt.translationMenu("altManager", new Object[0]), (float)this.width / 2.0f - 98.0f, (float)this.height / 4.0f + 200.0f, 0xFFFFFF, true);
        GuiTextField guiTextField = this.altPrefixField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
            guiTextField = null;
        }
        guiTextField.drawTextBox();
        GuiTextField guiTextField2 = this.altPrefixField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
            guiTextField2 = null;
        }
        String string = guiTextField2.getText();
        Intrinsics.checkNotNullExpressionValue(string, "getText(...)");
        if (((CharSequence)string).length() == 0) {
            GuiTextField guiTextField3 = this.altPrefixField;
            if (guiTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
                guiTextField3 = null;
            }
            if (!guiTextField3.isFocused()) {
                CharSequence charSequence;
                GameFontRenderer gameFontRenderer = Fonts.INSTANCE.getFontProductSans40();
                CharSequence charSequence2 = ClientConfiguration.INSTANCE.getAltsPrefix();
                if (charSequence2.length() == 0) {
                    GameFontRenderer gameFontRenderer2 = gameFontRenderer;
                    boolean bl = false;
                    charSequence = LanguageKt.translationMenu("altManager.typeCustomPrefix", new Object[0]);
                    gameFontRenderer = gameFontRenderer2;
                } else {
                    charSequence = charSequence2;
                }
                String string2 = (String)charSequence;
                GuiTextField guiTextField4 = this.altPrefixField;
                if (guiTextField4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
                    guiTextField4 = null;
                }
                float f = (float)guiTextField4.xPosition + 4.0f;
                GuiTextField guiTextField5 = this.altPrefixField;
                if (guiTextField5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
                    guiTextField5 = null;
                }
                float f2 = guiTextField5.yPosition;
                GuiTextField guiTextField6 = this.altPrefixField;
                if (guiTextField6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
                    guiTextField6 = null;
                }
                gameFontRenderer.drawStringWithShadow(string2, f, f2 + (float)(guiTextField6.height - Fonts.INSTANCE.getFontProductSans40().FONT_HEIGHT) / 2.0f, 0xFFFFFF);
            }
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (1 == keyCode) {
            this.mc.displayGuiScreen(this.prevGui);
            return;
        }
        GuiTextField guiTextField = this.altPrefixField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
            guiTextField = null;
        }
        if (guiTextField.isFocused()) {
            GuiTextField guiTextField2 = this.altPrefixField;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
                guiTextField2 = null;
            }
            guiTextField2.textboxKeyTyped(typedChar, keyCode);
            GuiTextField guiTextField3 = this.altPrefixField;
            if (guiTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
                guiTextField3 = null;
            }
            ClientConfiguration.INSTANCE.setAltsPrefix(guiTextField3.getText());
            FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        GuiTextField guiTextField = this.altPrefixField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("altPrefixField");
            guiTextField = null;
        }
        guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void onGuiClosed() {
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
        super.onGuiClosed();
    }

    private static final Unit initGui$lambda$1(GuiSliderMCP it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ClientConfiguration.INSTANCE.setAltsLength(it.getValueInt());
        return Unit.INSTANCE;
    }
}

