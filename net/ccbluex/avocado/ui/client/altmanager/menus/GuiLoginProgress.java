/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.altmanager.menus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.liuli.elixir.account.MinecraftAccount;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.altmanager.GuiAltManager;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/menus/GuiLoginProgress;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "minecraftAccount", "Lme/liuli/elixir/account/MinecraftAccount;", "success", "Lkotlin/Function0;", "", "error", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "done", "<init>", "(Lme/liuli/elixir/account/MinecraftAccount;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiLoginProgress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiLoginProgress.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiLoginProgress\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,37:1\n47#2,7:38\n*S KotlinDebug\n*F\n+ 1 GuiLoginProgress.kt\nnet/ccbluex/avocado/ui/client/altmanager/menus/GuiLoginProgress\n*L\n27#1:38,7\n*E\n"})
public final class GuiLoginProgress
extends AbstractScreen {
    public GuiLoginProgress(@NotNull MinecraftAccount minecraftAccount, @NotNull Function0<Unit> success, @NotNull Function1<? super Exception, Unit> error, @NotNull Function0<Unit> done) {
        Intrinsics.checkNotNullParameter(minecraftAccount, "minecraftAccount");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(done, "done");
        GuiAltManager.Companion.login(minecraftAccount, success, error, done);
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
            this.drawCenteredString(this.fontRendererObj, LanguageKt.translationText("Loggingintoaccount", new Object[0]), this.width / 2, this.height / 2 - 60, 0xFFFFFF);
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}

