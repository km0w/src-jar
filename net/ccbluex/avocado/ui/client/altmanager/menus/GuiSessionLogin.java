/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.altmanager.menus;

import com.thealtening.AltService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.altmanager.GuiAltManager;
import net.ccbluex.avocado.ui.client.altmanager.menus.GuiSessionLogin;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.ccbluex.avocado.utils.login.LoginUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H\u0014J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J \u0010\u001a\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010H\u0014J\b\u0010\u001c\u001a\u00020\rH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/menus/GuiSessionLogin;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;", "<init>", "(Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;)V", "loginButton", "Lnet/minecraft/client/gui/GuiButton;", "sessionTokenField", "Lnet/minecraft/client/gui/GuiTextField;", "status", "", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "actionPerformed", "button", "keyTyped", "typedChar", "", "keyCode", "mouseClicked", "mouseButton", "updateScreen", "onGuiClosed", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiSessionLogin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiSessionLogin.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiSessionLogin\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,179:1\n47#2,7:180\n*S KotlinDebug\n*F\n+ 1 GuiSessionLogin.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiSessionLogin\n*L\n59#1:180,7\n*E\n"})
public final class GuiSessionLogin
extends AbstractScreen {
    @NotNull
    private final GuiAltManager prevGui;
    private GuiButton loginButton;
    private GuiTextField sessionTokenField;
    @NotNull
    private String status;

    public GuiSessionLogin(@NotNull GuiAltManager prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
        this.status = "";
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.loginButton = this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 2 - 60, LanguageKt.translationButton("altManager.login", new Object[0])));
        this.unaryPlus(new GuiButton(0, this.width / 2 - 100, this.height / 2 - 30, LanguageKt.translationButton("back", new Object[0])));
        this.sessionTokenField = new GuiTextField(666, Fonts.INSTANCE.getFontProductSans45(), this.width / 2 - 100, this.height / 2 - 90, 200, 20);
        GuiTextField guiTextField = this.sessionTokenField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
            guiTextField = null;
        }
        guiTextField.setFocused(false);
        GuiTextField guiTextField2 = this.sessionTokenField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
            guiTextField2 = null;
        }
        guiTextField2.setMaxStringLength(1000);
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
            boolean bl = false;
            this.drawBackground(0);
            RenderUtils.INSTANCE.drawRect(30.0f, 30.0f, (float)this.width - 30.0f, (float)this.height - 30.0f, Integer.MIN_VALUE);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString("Session Login", (float)this.width / 2.0f, (float)(this.height / 2) - 150.0f, 0xFFFFFF);
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString(this.status, (float)this.width / 2.0f, (float)this.height / 2.0f, 0xFFFFFF);
            GuiTextField guiTextField = this.sessionTokenField;
            if (guiTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
                guiTextField = null;
            }
            guiTextField.drawTextBox();
            GuiTextField guiTextField2 = this.sessionTokenField;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
                guiTextField2 = null;
            }
            String string = guiTextField2.getText();
            Intrinsics.checkNotNullExpressionValue(string, "getText(...)");
            if (((CharSequence)string).length() == 0) {
                GuiTextField guiTextField3 = this.sessionTokenField;
                if (guiTextField3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
                    guiTextField3 = null;
                }
                if (!guiTextField3.isFocused()) {
                    Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a77Session Token", (float)this.width / 2.0f - 60.0f, (float)(this.height / 2) - 84.0f, 0xFFFFFF);
                }
            }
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
                this.status = "\u00a7aLogging in...";
                BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                    int label;
                    final /* synthetic */ GuiSessionLogin this$0;
                    {
                        this.this$0 = $receiver;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure(object);
                                GuiTextField guiTextField = GuiSessionLogin.access$getSessionTokenField$p(this.this$0);
                                if (guiTextField == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
                                    guiTextField = null;
                                }
                                String string = guiTextField.getText();
                                Intrinsics.checkNotNullExpressionValue(string, "getText(...)");
                                LoginUtils.LoginResult loginResult = LoginUtils.INSTANCE.loginSessionId(string);
                                GuiSessionLogin guiSessionLogin = this.this$0;
                                LoginUtils.LoginResult loginResult2 = loginResult;
                                GuiSessionLogin.access$setStatus$p(guiSessionLogin, (String)(switch (actionPerformed.WhenMappings.$EnumSwitchMapping$0[loginResult2.ordinal()]) {
                                    case 1 -> {
                                        if (GuiAltManager.Companion.getAltService().getCurrentService() != AltService.EnumAltService.MOJANG) {
                                            GuiSessionLogin var5_4 = guiSessionLogin;
                                            try {
                                                guiSessionLogin = var5_4;
                                                GuiAltManager.Companion.getAltService().switchService(AltService.EnumAltService.MOJANG);
                                            }
                                            catch (NoSuchFieldException var4_5) {
                                                void e;
                                                guiSessionLogin = var5_4;
                                                ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to switch alt service.", (Throwable)e);
                                            }
                                            catch (IllegalAccessException e) {
                                                guiSessionLogin = var5_4;
                                                ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to switch alt service.", (Throwable)e);
                                            }
                                        }
                                        yield "\u00a7aLogged into \u00a7f\u00a7l" + GuiSessionLogin.access$getMc$p$s-640989394((GuiSessionLogin)this.this$0).session.getUsername() + "\u00a7a.";
                                    }
                                    case 2 -> "\u00a7cFailed to parse Session ID!";
                                    case 3 -> "\u00a7cInvalid Session ID!";
                                    default -> throw new NoWhenBranchMatchedException();
                                }));
                                GuiButton guiButton = GuiSessionLogin.access$getLoginButton$p(this.this$0);
                                if (guiButton == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                                    guiButton = null;
                                }
                                guiButton.enabled = true;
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
            }
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        switch (keyCode) {
            case 1: {
                this.mc.displayGuiScreen(this.prevGui);
                return;
            }
            case 15: {
                GuiTextField guiTextField = this.sessionTokenField;
                if (guiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
                    guiTextField = null;
                }
                guiTextField.setFocused(true);
                return;
            }
            case 28: {
                GuiButton guiButton = this.loginButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                    guiButton = null;
                }
                this.actionPerformed(guiButton);
                return;
            }
        }
        GuiTextField guiTextField = this.sessionTokenField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
            guiTextField = null;
        }
        if (guiTextField.isFocused()) {
            GuiTextField guiTextField2 = this.sessionTokenField;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
                guiTextField2 = null;
            }
            guiTextField2.textboxKeyTyped(typedChar, keyCode);
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        GuiTextField guiTextField = this.sessionTokenField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
            guiTextField = null;
        }
        guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void updateScreen() {
        GuiTextField guiTextField = this.sessionTokenField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionTokenField");
            guiTextField = null;
        }
        guiTextField.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        super.onGuiClosed();
    }

    public static final /* synthetic */ GuiTextField access$getSessionTokenField$p(GuiSessionLogin $this) {
        return $this.sessionTokenField;
    }

    public static final /* synthetic */ void access$setStatus$p(GuiSessionLogin $this, String string) {
        $this.status = string;
    }

    public static final /* synthetic */ Minecraft access$getMc$p$s-640989394(GuiSessionLogin $this) {
        return $this.mc;
    }

    public static final /* synthetic */ GuiButton access$getLoginButton$p(GuiSessionLogin $this) {
        return $this.loginButton;
    }
}

