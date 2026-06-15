/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.altmanager.menus;

import java.net.BindException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.liuli.elixir.account.MicrosoftAccount;
import me.liuli.elixir.compat.OAuthServer;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0013\u001a\u00020\u0005H\u0016J \u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0004H\u0002R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/menus/GuiMicrosoftLoginProgress;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "updateStatus", "Lkotlin/Function1;", "", "", "done", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getUpdateStatus", "()Lkotlin/jvm/functions/Function1;", "getDone", "()Lkotlin/jvm/functions/Function0;", "oAuthServer", "Lme/liuli/elixir/compat/OAuthServer;", "loginUrl", "serverStopAlreadyCalled", "", "initGui", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "actionPerformed", "button", "Lnet/minecraft/client/gui/GuiButton;", "onGuiClosed", "successAndDone", "errorAndDone", "error", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiMicrosoftLoginProgress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiMicrosoftLoginProgress.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiMicrosoftLoginProgress\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n47#2,7:132\n1#3:139\n*S KotlinDebug\n*F\n+ 1 GuiMicrosoftLoginProgress.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiMicrosoftLoginProgress\n*L\n85#1:132,7\n*E\n"})
public final class GuiMicrosoftLoginProgress
extends AbstractScreen {
    @NotNull
    private final Function1<String, Unit> updateStatus;
    @NotNull
    private final Function0<Unit> done;
    @Nullable
    private OAuthServer oAuthServer;
    @Nullable
    private String loginUrl;
    private boolean serverStopAlreadyCalled;

    public GuiMicrosoftLoginProgress(@NotNull Function1<? super String, Unit> updateStatus, @NotNull Function0<Unit> done) {
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(done, "done");
        this.updateStatus = updateStatus;
        this.done = done;
    }

    @NotNull
    public final Function1<String, Unit> getUpdateStatus() {
        return this.updateStatus;
    }

    @NotNull
    public final Function0<Unit> getDone() {
        return this.done;
    }

    @Override
    public void initGui() {
        try {
            this.oAuthServer = MicrosoftAccount.Companion.buildFromOpenBrowser$default(MicrosoftAccount.Companion, new MicrosoftAccount.OAuthHandler(this){
                final /* synthetic */ GuiMicrosoftLoginProgress this$0;
                {
                    this.this$0 = $receiver;
                }

                public void authError(String error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    GuiMicrosoftLoginProgress.access$setServerStopAlreadyCalled$p(this.this$0, true);
                    GuiMicrosoftLoginProgress.access$errorAndDone(this.this$0, error);
                    GuiMicrosoftLoginProgress.access$setLoginUrl$p(this.this$0, null);
                }

                public void authResult(MicrosoftAccount account) {
                    Intrinsics.checkNotNullParameter(account, "account");
                    GuiMicrosoftLoginProgress.access$setServerStopAlreadyCalled$p(this.this$0, true);
                    GuiMicrosoftLoginProgress.access$setLoginUrl$p(this.this$0, null);
                    if (FileManager.INSTANCE.getAccountsConfig().accountExists(account)) {
                        GuiMicrosoftLoginProgress.access$errorAndDone(this.this$0, "The account has already been added.");
                        return;
                    }
                    FileManager.INSTANCE.getAccountsConfig().addAccount(account);
                    FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getAccountsConfig(), false, 2, null);
                    GuiMicrosoftLoginProgress.access$successAndDone(this.this$0);
                }

                public void openUrl(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    GuiMicrosoftLoginProgress.access$setLoginUrl$p(this.this$0, url);
                    MiscUtils.showURL(url);
                }
            }, null, 2, null);
        }
        catch (BindException bindException) {
            this.errorAndDone("Failed to start login server. (Port already in use)");
            ClientUtils.INSTANCE.getLOGGER().error("Failed to start login server.", (Throwable)bindException);
        }
        catch (Exception e2) {
            this.errorAndDone("Failed to start login server.");
            ClientUtils.INSTANCE.getLOGGER().error("Failed to start login server.", (Throwable)e2);
        }
        this.unaryPlus(new GuiButton(0, this.width / 2 - 100, this.height / 2 + 60, LanguageKt.translationButton("openURL", new Object[0])));
        this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 2 + 90, LanguageKt.translationButton("cancel", new Object[0])));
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
            this.drawDefaultBackground();
            RenderUtils.INSTANCE.drawLoadingCircle((float)this.width / 2.0f, (float)this.height / 4.0f + (float)70);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString(LanguageKt.translationText("Loggingintoaccount", new Object[0]), (float)this.width / 2.0f, (float)(this.height / 2) - 60.0f, 0xFFFFFF);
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
                String string = this.loginUrl;
                if (string != null) {
                    String it = string;
                    boolean bl = false;
                    MiscUtils.showURL(it);
                }
                break;
            }
            case 1: {
                this.errorAndDone("Login cancelled.");
            }
        }
        super.actionPerformed(button);
    }

    @Override
    public void onGuiClosed() {
        if (!this.serverStopAlreadyCalled) {
            OAuthServer oAuthServer = this.oAuthServer;
            if (oAuthServer != null) {
                oAuthServer.stop(false);
            }
        }
        super.onGuiClosed();
    }

    private final void successAndDone() {
        this.updateStatus.invoke("\u00a7aSuccessfully logged in.");
        this.done.invoke();
    }

    private final void errorAndDone(String error) {
        this.updateStatus.invoke("\u00a7c" + error);
        this.done.invoke();
    }

    public static final /* synthetic */ void access$setServerStopAlreadyCalled$p(GuiMicrosoftLoginProgress $this, boolean bl) {
        $this.serverStopAlreadyCalled = bl;
    }

    public static final /* synthetic */ void access$errorAndDone(GuiMicrosoftLoginProgress $this, String error) {
        $this.errorAndDone(error);
    }

    public static final /* synthetic */ void access$setLoginUrl$p(GuiMicrosoftLoginProgress $this, String string) {
        $this.loginUrl = string;
    }

    public static final /* synthetic */ void access$successAndDone(GuiMicrosoftLoginProgress $this) {
        $this.successAndDone();
    }
}

