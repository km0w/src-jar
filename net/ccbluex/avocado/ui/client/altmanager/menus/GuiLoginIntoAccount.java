/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.altmanager.menus;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.liuli.elixir.account.CrackedAccount;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.SessionUpdateEvent;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.altmanager.GuiAltManager;
import net.ccbluex.avocado.ui.client.altmanager.menus.GuiMicrosoftLoginProgress;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016J \u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014H\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\b\u0010!\u001a\u00020\u0011H\u0016J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/menus/GuiLoginIntoAccount;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;", "directLogin", "", "<init>", "(Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;Z)V", "getDirectLogin", "()Z", "addButton", "Lnet/minecraft/client/gui/GuiButton;", "username", "Lnet/minecraft/client/gui/GuiTextField;", "status", "", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "actionPerformed", "button", "keyTyped", "typedChar", "", "keyCode", "mouseClicked", "mouseButton", "updateScreen", "onGuiClosed", "checkAndAddAccount", "usernameText", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiLoginIntoAccount.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiLoginIntoAccount.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiLoginIntoAccount\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,185:1\n47#2,7:186\n*S KotlinDebug\n*F\n+ 1 GuiLoginIntoAccount.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiLoginIntoAccount\n*L\n52#1:186,7\n*E\n"})
public final class GuiLoginIntoAccount
extends AbstractScreen {
    @NotNull
    private final GuiAltManager prevGui;
    private final boolean directLogin;
    private GuiButton addButton;
    private GuiTextField username;
    @NotNull
    private String status;

    public GuiLoginIntoAccount(@NotNull GuiAltManager prevGui, boolean directLogin) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
        this.directLogin = directLogin;
        this.status = "";
    }

    public /* synthetic */ GuiLoginIntoAccount(GuiAltManager guiAltManager, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            bl = false;
        }
        this(guiAltManager, bl);
    }

    public final boolean getDirectLogin() {
        return this.directLogin;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.addButton = this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 2 - 60, this.directLogin ? "Login" : "Add"));
        this.unaryPlus(new GuiButton(2, this.width / 2 + 105, this.height / 2 - 90, 40, 20, "Random"));
        this.unaryPlus(new GuiButton(3, this.width / 2 - 100, this.height / 2, (this.directLogin ? "Login to" : "Add") + " a Microsoft account"));
        this.unaryPlus(new GuiButton(0, this.width / 2 - 100, this.height / 2 + 30, "Back"));
        this.username = new GuiTextField(2, Fonts.INSTANCE.getFontProductSans45(), this.width / 2 - 100, this.height / 2 - 90, 200, 20);
        GuiTextField guiTextField = this.username;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("username");
            guiTextField = null;
        }
        guiTextField.setFocused(false);
        GuiTextField guiTextField2 = this.username;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("username");
            guiTextField2 = null;
        }
        guiTextField2.setMaxStringLength(16);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            boolean bl = false;
            this.drawBackground(0);
            GuiScreen.drawRect(30, 30, this.width - 30, this.height - 30, Integer.MIN_VALUE);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString(this.directLogin ? "Direct Login" : "Add Account", (float)this.width / 2.0f, (float)(this.height / 2) - 170.0f, 0xFFFFFF);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a77" + (this.directLogin ? "Login to" : "Add") + " an offline account", (float)this.width / 2.0f, (float)(this.height / 2) - 110.0f, 0xFFFFFF);
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString(this.status, (float)this.width / 2.0f, (float)this.height / 2.0f - (float)30, 0xFFFFFF);
            GuiTextField guiTextField = this.username;
            if (guiTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("username");
                guiTextField = null;
            }
            guiTextField.drawTextBox();
            GuiTextField guiTextField2 = this.username;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("username");
                guiTextField2 = null;
            }
            String string = guiTextField2.getText();
            Intrinsics.checkNotNullExpressionValue(string, "getText(...)");
            if (((CharSequence)string).length() == 0) {
                GuiTextField guiTextField3 = this.username;
                if (guiTextField3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("username");
                    guiTextField3 = null;
                }
                if (!guiTextField3.isFocused()) {
                    Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a77Username", (float)(this.width / 2) - 72.0f, (float)(this.height / 2) - 84.0f, 0xFFFFFF);
                }
            }
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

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
            case 1: {
                GuiTextField guiTextField = this.username;
                if (guiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("username");
                    guiTextField = null;
                }
                String usernameText = guiTextField.getText();
                Intrinsics.checkNotNull(usernameText);
                this.checkAndAddAccount(usernameText);
                break;
            }
            case 2: {
                GuiTextField guiTextField = this.username;
                if (guiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("username");
                    guiTextField = null;
                }
                guiTextField.setText(RandomUtils.randomUsername$default(RandomUtils.INSTANCE, null, 0, false, 7, null));
                break;
            }
            case 3: {
                this.mc.displayGuiScreen(new GuiMicrosoftLoginProgress(arg_0 -> GuiLoginIntoAccount.actionPerformed$lambda$1(this, arg_0), () -> GuiLoginIntoAccount.actionPerformed$lambda$2(this)));
            }
        }
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) throws IOException {
        switch (keyCode) {
            case 1: {
                this.mc.displayGuiScreen(this.prevGui);
                return;
            }
            case 28: {
                GuiButton guiButton = this.addButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addButton");
                    guiButton = null;
                }
                this.actionPerformed(guiButton);
                return;
            }
            case 15: {
                GuiTextField guiTextField = this.username;
                if (guiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("username");
                    guiTextField = null;
                }
                guiTextField.setFocused(true);
                return;
            }
        }
        GuiTextField guiTextField = this.username;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("username");
            guiTextField = null;
        }
        if (guiTextField.isFocused()) {
            GuiTextField guiTextField2 = this.username;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("username");
                guiTextField2 = null;
            }
            guiTextField2.textboxKeyTyped(typedChar, keyCode);
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        GuiTextField guiTextField = this.username;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("username");
            guiTextField = null;
        }
        guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void updateScreen() {
        GuiTextField guiTextField = this.username;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("username");
            guiTextField = null;
        }
        guiTextField.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    private final void checkAndAddAccount(String usernameText) {
        if (((CharSequence)usernameText).length() == 0 || usernameText.length() < 3) {
            this.status = "\u00a7cInput at least 3 characters long username.";
            return;
        }
        CrackedAccount crackedAccount = new CrackedAccount();
        crackedAccount.setName(usernameText);
        if (FileManager.INSTANCE.getAccountsConfig().accountExists(crackedAccount)) {
            this.status = "\u00a7cThis account already exists.";
            return;
        }
        GuiButton guiButton = this.addButton;
        if (guiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addButton");
            guiButton = null;
        }
        guiButton.enabled = false;
        if (this.directLogin) {
            this.mc.session = new Session(crackedAccount.getSession().getUsername(), crackedAccount.getSession().getUuid(), crackedAccount.getSession().getToken(), crackedAccount.getSession().getType());
            EventManager.INSTANCE.call((Event)SessionUpdateEvent.INSTANCE);
            this.status = "\u00a7aLogged into \u00a7f\u00a7l" + this.mc.session.getUsername() + "\u00a7a.";
        } else {
            FileManager.INSTANCE.getAccountsConfig().addAccount(crackedAccount);
            FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getAccountsConfig(), false, 2, null);
            this.status = "\u00a7aThe account has been added.";
        }
        this.prevGui.setStatus(this.status);
        this.mc.displayGuiScreen(this.prevGui);
    }

    private static final Unit actionPerformed$lambda$1(GuiLoginIntoAccount this$0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.status = it;
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$2(GuiLoginIntoAccount this$0) {
        this$0.prevGui.setStatus(this$0.status);
        this$0.mc.displayGuiScreen(this$0.prevGui);
        return Unit.INSTANCE;
    }
}

