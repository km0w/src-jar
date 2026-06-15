/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.altmanager.menus.altgenerator;

import com.mojang.authlib.Agent;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import com.thealtening.AltService;
import com.thealtening.api.TheAltening;
import com.thealtening.api.data.AccountData;
import java.net.Proxy;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.SessionUpdateEvent;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.altmanager.GuiAltManager;
import net.ccbluex.avocado.ui.elements.GuiPasswordField;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.TabUtils;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0014J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0012H\u0014J \u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0012H\u0014J\b\u0010\u001e\u001a\u00020\u000fH\u0016J\b\u0010\u001f\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/menus/altgenerator/GuiTheAltening;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;", "<init>", "(Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;)V", "loginButton", "Lnet/minecraft/client/gui/GuiButton;", "generateButton", "apiKeyField", "Lnet/minecraft/client/gui/GuiTextField;", "tokenField", "status", "", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "actionPerformed", "button", "keyTyped", "typedChar", "", "keyCode", "mouseClicked", "mouseButton", "updateScreen", "onGuiClosed", "Companion", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiTheAltening.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiTheAltening.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/altgenerator/GuiTheAltening\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,300:1\n47#2,7:301\n*S KotlinDebug\n*F\n+ 1 GuiTheAltening.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/altgenerator/GuiTheAltening\n*L\n86#1:301,7\n*E\n"})
public final class GuiTheAltening
extends AbstractScreen {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final GuiAltManager prevGui;
    private GuiButton loginButton;
    private GuiButton generateButton;
    private GuiTextField apiKeyField;
    private GuiTextField tokenField;
    @NotNull
    private String status;
    @NotNull
    private static String apiKey = "";

    public GuiTheAltening(@NotNull GuiAltManager prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
        this.status = "";
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.loginButton = this.unaryPlus(new GuiButton(2, this.width / 2 - 100, this.height / 2 - 90, LanguageKt.translationButton("altManager.login", new Object[0])));
        this.generateButton = this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 2, "Generate"));
        this.unaryPlus(new GuiButton(3, this.width / 2 - 100, this.height / 2 + 70, 98, 20, LanguageKt.translationButton("altManager.buy", new Object[0])));
        this.unaryPlus(new GuiButton(0, this.width / 2 + 2, this.height / 2 + 70, 98, 20, LanguageKt.translationButton("back", new Object[0])));
        this.tokenField = new GuiTextField(666, Fonts.INSTANCE.getFontProductSans45(), this.width / 2 - 100, this.height / 2 - 120, 200, 20);
        GuiTextField guiTextField = this.tokenField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
            guiTextField = null;
        }
        guiTextField.setFocused(false);
        GuiTextField guiTextField2 = this.tokenField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
            guiTextField2 = null;
        }
        guiTextField2.setMaxStringLength(64);
        this.apiKeyField = new GuiPasswordField(1337, Fonts.INSTANCE.getFontProductSans45(), this.width / 2 - 100, this.height / 2 - 30, 200, 20);
        GuiTextField guiTextField3 = this.apiKeyField;
        if (guiTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
            guiTextField3 = null;
        }
        guiTextField3.setMaxStringLength(18);
        GuiTextField guiTextField4 = this.apiKeyField;
        if (guiTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
            guiTextField4 = null;
        }
        guiTextField4.setText(apiKey);
        super.initGui();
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
            GuiTextField guiTextField;
            boolean bl = false;
            this.drawBackground(0);
            RenderUtils.INSTANCE.drawRect(30.0f, 30.0f, (float)this.width - 30.0f, (float)this.height - 30.0f, Integer.MIN_VALUE);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString("TheAltening", (float)this.width / 2.0f, (float)(this.height / 2) - 180.0f, 0xFFFFFF);
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString(this.status, (float)this.width / 2.0f, (float)(this.height / 2) + 30.0f, 0xFFFFFF);
            GuiTextField guiTextField2 = this.apiKeyField;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
                guiTextField2 = null;
            }
            guiTextField2.drawTextBox();
            GuiTextField guiTextField3 = this.tokenField;
            if (guiTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                guiTextField3 = null;
            }
            guiTextField3.drawTextBox();
            GuiTextField guiTextField4 = this.tokenField;
            if (guiTextField4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                guiTextField4 = null;
            }
            String string = guiTextField4.getText();
            Intrinsics.checkNotNullExpressionValue(string, "getText(...)");
            if (((CharSequence)string).length() == 0) {
                GuiTextField guiTextField5 = this.tokenField;
                if (guiTextField5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                    guiTextField5 = null;
                }
                if (!guiTextField5.isFocused()) {
                    Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a77Token", (float)this.width / 2.0f - (float)82, (float)(this.height / 2) - 114.0f, 0xFFFFFF);
                }
            }
            if ((guiTextField = this.apiKeyField) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
                guiTextField = null;
            }
            String string2 = guiTextField.getText();
            Intrinsics.checkNotNullExpressionValue(string2, "getText(...)");
            if (((CharSequence)string2).length() == 0) {
                GuiTextField guiTextField6 = this.apiKeyField;
                if (guiTextField6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
                    guiTextField6 = null;
                }
                if (!guiTextField6.isFocused()) {
                    Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a77API-Key", (float)this.width / 2.0f - (float)78, (float)(this.height / 2) - 24.0f, 0xFFFFFF);
                }
            }
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a77Use coupon code 'avocado' for 20% off!", (float)this.width / 2.0f, (float)(this.height / 2) + 55.0f, 0xFFFFFF);
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(@NotNull GuiButton button) {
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
                GuiButton guiButton = this.loginButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                    guiButton = null;
                }
                guiButton.enabled = false;
                GuiButton guiButton2 = this.generateButton;
                if (guiButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("generateButton");
                    guiButton2 = null;
                }
                guiButton2.enabled = false;
                GuiTextField guiTextField = this.apiKeyField;
                if (guiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
                    guiTextField = null;
                }
                apiKey = guiTextField.getText();
                TheAltening altening = new TheAltening(apiKey);
                TheAltening.Asynchronous asynchronous = new TheAltening.Asynchronous(altening);
                this.status = "\u00a7cGenerating account...";
                ((CompletableFuture)((CompletableFuture)asynchronous.getAccountData().thenAccept(arg_0 -> GuiTheAltening.actionPerformed$lambda$2(arg_0 -> GuiTheAltening.actionPerformed$lambda$1(this, arg_0), arg_0))).handle((arg_0, arg_1) -> GuiTheAltening.actionPerformed$lambda$4((arg_0, arg_1) -> GuiTheAltening.actionPerformed$lambda$3(this, arg_0, arg_1), arg_0, arg_1))).whenComplete((arg_0, arg_1) -> GuiTheAltening.actionPerformed$lambda$6((arg_0, arg_1) -> GuiTheAltening.actionPerformed$lambda$5(this, arg_0, arg_1), arg_0, arg_1));
                break;
            }
            case 2: {
                GuiButton guiButton = this.loginButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                    guiButton = null;
                }
                guiButton.enabled = false;
                GuiButton guiButton3 = this.generateButton;
                if (guiButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("generateButton");
                    guiButton3 = null;
                }
                guiButton3.enabled = false;
                BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                    int label;
                    final /* synthetic */ GuiTheAltening this$0;
                    {
                        this.this$0 = $receiver;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                GuiButton guiButton;
                                ResultKt.throwOnFailure(object);
                                try {
                                    String string;
                                    GuiTheAltening guiTheAltening;
                                    GuiTheAltening.access$setStatus$p(this.this$0, "\u00a7cSwitching Alt Service...");
                                    GuiAltManager.Companion.getAltService().switchService(AltService.EnumAltService.THEALTENING);
                                    GuiTheAltening.access$setStatus$p(this.this$0, "\u00a7cLogging in...");
                                    YggdrasilUserAuthentication yggdrasilUserAuthentication = new YggdrasilUserAuthentication(new YggdrasilAuthenticationService(Proxy.NO_PROXY, ""), Agent.MINECRAFT);
                                    GuiTextField guiTextField = GuiTheAltening.access$getTokenField$p(this.this$0);
                                    if (guiTextField == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                                        guiTextField = null;
                                    }
                                    yggdrasilUserAuthentication.setUsername(guiTextField.getText());
                                    yggdrasilUserAuthentication.setPassword("Avocado");
                                    GuiTheAltening guiTheAltening2 = this.this$0;
                                    try {
                                        guiTheAltening = guiTheAltening2;
                                        yggdrasilUserAuthentication.logIn();
                                        GuiTheAltening.access$getMc$p$s-484144634((GuiTheAltening)this.this$0).session = new Session(yggdrasilUserAuthentication.getSelectedProfile().getName(), yggdrasilUserAuthentication.getSelectedProfile().getId().toString(), yggdrasilUserAuthentication.getAuthenticatedToken(), "microsoft");
                                        EventManager.INSTANCE.call((Event)SessionUpdateEvent.INSTANCE);
                                        GuiTheAltening.access$getPrevGui$p(this.this$0).setStatus("\u00a7aYour name is now \u00a7b\u00a7l" + yggdrasilUserAuthentication.getSelectedProfile().getName() + "\u00a7c.");
                                        GuiTheAltening.access$getMc$p$s-484144634(this.this$0).displayGuiScreen(GuiTheAltening.access$getPrevGui$p(this.this$0));
                                        string = "\u00a7aYour name is now \u00a7b\u00a7l" + yggdrasilUserAuthentication.getSelectedProfile().getName() + "\u00a7c.";
                                    }
                                    catch (AuthenticationException authenticationException) {
                                        void e2;
                                        guiTheAltening = guiTheAltening2;
                                        GuiAltManager.Companion.getAltService().switchService(AltService.EnumAltService.MOJANG);
                                        ClientUtils.INSTANCE.getLOGGER().error("Failed to login.", (Throwable)e2);
                                        string = "\u00a7cFailed to login: " + e2.getMessage();
                                    }
                                    GuiTheAltening.access$setStatus$p(guiTheAltening, string);
                                }
                                catch (Throwable throwable) {
                                    ClientUtils.INSTANCE.getLOGGER().error("Failed to login.", throwable);
                                    GuiTheAltening.access$setStatus$p(this.this$0, "\u00a7cFailed to login. Unknown error.");
                                }
                                if ((guiButton = GuiTheAltening.access$getLoginButton$p(this.this$0)) == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                                    guiButton = null;
                                }
                                guiButton.enabled = true;
                                GuiButton guiButton2 = GuiTheAltening.access$getGenerateButton$p(this.this$0);
                                if (guiButton2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("generateButton");
                                    guiButton2 = null;
                                }
                                guiButton2.enabled = true;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }, 3, null);
                break;
            }
            case 3: {
                MiscUtils.showURL("https://thealtening.com/?ref=liquidbounce");
            }
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        GuiTextField guiTextField;
        switch (keyCode) {
            case 1: {
                this.mc.displayGuiScreen(this.prevGui);
                return;
            }
            case 15: {
                GuiTextField guiTextField2;
                GuiTextField[] guiTextFieldArray = new GuiTextField[2];
                GuiTextField guiTextField3 = this.tokenField;
                if (guiTextField3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                    guiTextField3 = guiTextFieldArray[0] = null;
                }
                if ((guiTextField2 = this.apiKeyField) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
                    guiTextField2 = null;
                }
                guiTextFieldArray[1] = guiTextField2;
                TabUtils.INSTANCE.tab(guiTextFieldArray);
                return;
            }
            case 28: {
                GuiButton guiButton;
                GuiTextField guiTextField4 = this.apiKeyField;
                if (guiTextField4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
                    guiTextField4 = null;
                }
                if (guiTextField4.isFocused()) {
                    guiButton = this.generateButton;
                    if (guiButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("generateButton");
                        guiButton = null;
                    }
                } else {
                    guiButton = this.loginButton;
                    if (guiButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                        guiButton = null;
                    }
                }
                this.actionPerformed(guiButton);
                return;
            }
        }
        GuiTextField guiTextField5 = this.apiKeyField;
        if (guiTextField5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
            guiTextField5 = null;
        }
        if (guiTextField5.isFocused()) {
            GuiTextField guiTextField6 = this.apiKeyField;
            if (guiTextField6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
                guiTextField6 = null;
            }
            guiTextField6.textboxKeyTyped(typedChar, keyCode);
        }
        if ((guiTextField = this.tokenField) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
            guiTextField = null;
        }
        if (guiTextField.isFocused()) {
            GuiTextField guiTextField7 = this.tokenField;
            if (guiTextField7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                guiTextField7 = null;
            }
            guiTextField7.textboxKeyTyped(typedChar, keyCode);
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        GuiTextField guiTextField = this.apiKeyField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
            guiTextField = null;
        }
        guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        GuiTextField guiTextField2 = this.tokenField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
            guiTextField2 = null;
        }
        guiTextField2.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void updateScreen() {
        GuiTextField guiTextField = this.apiKeyField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
            guiTextField = null;
        }
        guiTextField.updateCursorCounter();
        GuiTextField guiTextField2 = this.tokenField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
            guiTextField2 = null;
        }
        guiTextField2.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        GuiTextField guiTextField = this.apiKeyField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiKeyField");
            guiTextField = null;
        }
        apiKey = guiTextField.getText();
        super.onGuiClosed();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit actionPerformed$lambda$1(GuiTheAltening this$0, AccountData account) {
        GuiButton guiButton;
        this$0.status = "\u00a7aGenerated account: \u00a7b\u00a7l" + account.getUsername();
        try {
            Object object;
            GuiTheAltening guiTheAltening;
            this$0.status = "\u00a7cSwitching Alt Service...";
            GuiAltManager.Companion.getAltService().switchService(AltService.EnumAltService.THEALTENING);
            this$0.status = "\u00a7cLogging in...";
            YggdrasilUserAuthentication yggdrasilUserAuthentication = new YggdrasilUserAuthentication(new YggdrasilAuthenticationService(Proxy.NO_PROXY, ""), Agent.MINECRAFT);
            yggdrasilUserAuthentication.setUsername(account.getToken());
            yggdrasilUserAuthentication.setPassword("Avocado");
            GuiTheAltening guiTheAltening2 = this$0;
            try {
                guiTheAltening = guiTheAltening2;
                yggdrasilUserAuthentication.logIn();
                this$0.mc.session = new Session(yggdrasilUserAuthentication.getSelectedProfile().getName(), yggdrasilUserAuthentication.getSelectedProfile().getId().toString(), yggdrasilUserAuthentication.getAuthenticatedToken(), "microsoft");
                EventManager.INSTANCE.call((Event)SessionUpdateEvent.INSTANCE);
                this$0.prevGui.setStatus("\u00a7aYour name is now \u00a7b\u00a7l" + yggdrasilUserAuthentication.getSelectedProfile().getName() + "\u00a7c.");
                this$0.mc.displayGuiScreen(this$0.prevGui);
                object = "";
            }
            catch (AuthenticationException authenticationException) {
                void e2;
                guiTheAltening = guiTheAltening2;
                GuiAltManager.Companion.getAltService().switchService(AltService.EnumAltService.MOJANG);
                ClientUtils.INSTANCE.getLOGGER().error("Failed to login.", (Throwable)e2);
                object = "\u00a7cFailed to login: " + e2.getMessage();
            }
            guiTheAltening.status = object;
        }
        catch (Throwable throwable) {
            this$0.status = "\u00a7cFailed to login. Unknown error.";
            ClientUtils.INSTANCE.getLOGGER().error("Failed to login.", throwable);
        }
        if ((guiButton = this$0.loginButton) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginButton");
            guiButton = null;
        }
        guiButton.enabled = true;
        GuiButton guiButton2 = this$0.generateButton;
        if (guiButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generateButton");
            guiButton2 = null;
        }
        guiButton2.enabled = true;
        return Unit.INSTANCE;
    }

    private static final void actionPerformed$lambda$2(Function1 $tmp0, Object p0) {
        $tmp0.invoke(p0);
    }

    private static final Unit actionPerformed$lambda$3(GuiTheAltening this$0, Void void_, Throwable err) {
        this$0.status = "\u00a7cFailed to generate account.";
        ClientUtils.INSTANCE.getLOGGER().error("Failed to generate account.", err);
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$4(Function2 $tmp0, Object p0, Throwable p1) {
        return (Unit)$tmp0.invoke(p0, p1);
    }

    private static final Unit actionPerformed$lambda$5(GuiTheAltening this$0, Unit unit, Throwable throwable) {
        GuiButton guiButton = this$0.loginButton;
        if (guiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginButton");
            guiButton = null;
        }
        guiButton.enabled = true;
        GuiButton guiButton2 = this$0.generateButton;
        if (guiButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generateButton");
            guiButton2 = null;
        }
        guiButton2.enabled = true;
        return Unit.INSTANCE;
    }

    private static final void actionPerformed$lambda$6(Function2 $tmp0, Object p0, Object p1) {
        $tmp0.invoke(p0, p1);
    }

    public static final /* synthetic */ void access$setStatus$p(GuiTheAltening $this, String string) {
        $this.status = string;
    }

    public static final /* synthetic */ GuiTextField access$getTokenField$p(GuiTheAltening $this) {
        return $this.tokenField;
    }

    public static final /* synthetic */ Minecraft access$getMc$p$s-484144634(GuiTheAltening $this) {
        return $this.mc;
    }

    public static final /* synthetic */ GuiAltManager access$getPrevGui$p(GuiTheAltening $this) {
        return $this.prevGui;
    }

    public static final /* synthetic */ GuiButton access$getLoginButton$p(GuiTheAltening $this) {
        return $this.loginButton;
    }

    public static final /* synthetic */ GuiButton access$getGenerateButton$p(GuiTheAltening $this) {
        return $this.generateButton;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/menus/altgenerator/GuiTheAltening$Companion;", "", "<init>", "()V", "apiKey", "", "getApiKey", "()Ljava/lang/String;", "setApiKey", "(Ljava/lang/String;)V", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getApiKey() {
            return apiKey;
        }

        public final void setApiKey(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            apiKey = string;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

