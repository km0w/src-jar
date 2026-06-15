/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.awt.Color;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.io.HttpUtilsKt;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R.\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiServerStatus;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "status", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "loadInformation", "actionPerformed", "button", "Lnet/minecraft/client/gui/GuiButton;", "keyTyped", "typedChar", "", "keyCode", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiServerStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiServerStatus.kt\nnet/ccbluex/avocado/ui/client/GuiServerStatus\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,118:1\n47#2,7:119\n*S KotlinDebug\n*F\n+ 1 GuiServerStatus.kt\nnet/ccbluex/avocado/ui/client/GuiServerStatus\n*L\n43#1:119,7\n*E\n"})
public final class GuiServerStatus
extends AbstractScreen {
    @NotNull
    private final GuiScreen prevGui;
    @NotNull
    private final HashMap<String, String> status;

    public GuiServerStatus(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
        Pair[] pairArray = new Pair[]{TuplesKt.to("https://api.mojang.com", null), TuplesKt.to("https://session.minecraft.net", null), TuplesKt.to("https://textures.minecraft.net", null), TuplesKt.to("https://minecraft.net", null), TuplesKt.to("https://account.mojang.com", null), TuplesKt.to("https://sessionserver.mojang.com", null), TuplesKt.to("https://mojang.com", null)};
        this.status = MapsKt.hashMapOf(pairArray);
    }

    @Override
    public void initGui() {
        this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 145, "Back"));
        this.loadInformation();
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
            int i2 = this.height / 4 + 40;
            RenderUtils.INSTANCE.drawRect((float)this.width / 2.0f - (float)115, (float)i2 - 5.0f, (float)this.width / 2.0f + (float)115, (float)this.height / 4.0f + (float)43 + (float)(this.status.keySet().isEmpty() ? 10 : this.status.keySet().size() * Fonts.INSTANCE.getFontProductSans45().getFontHeight()), Integer.MIN_VALUE);
            for (String server : this.status.keySet()) {
                String string = this.status.get(server);
                if (string == null) {
                    string = "yellow";
                }
                String color = string;
                CharSequence charSequence = server;
                Regex regex = new Regex("^http[s]?://");
                String string2 = "";
                Fonts.INSTANCE.getFontProductSans45().drawCenteredString(regex.replaceFirst(charSequence, string2) + ": " + (StringsKt.equals(color, "red", true) ? "\u00a7c" : (StringsKt.equals(color, "yellow", true) ? "\u00a7e" : "\u00a7a")) + (StringsKt.equals(color, "red", true) ? "Offline" : (StringsKt.equals(color, "yellow", true) ? "Loading..." : "Online")), (float)this.width / 2.0f, i2, Color.WHITE.getRGB());
                i2 += Fonts.INSTANCE.getFontProductSans45().getFontHeight();
            }
            Fonts.INSTANCE.getFontBold180().drawCenteredString(LanguageKt.translationMenu("serverStatus", new Object[0]), (float)this.width / 2.0f, (float)this.height / 8.0f + 5.0f, 0xFFFFFF, true);
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private final void loadInformation() {
        for (String url : this.status.keySet()) {
            ((Map)this.status).put(url, null);
            BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, url, null){
                int label;
                final /* synthetic */ GuiServerStatus this$0;
                final /* synthetic */ String $url;
                {
                    this.this$0 = $receiver;
                    this.$url = $url;
                    super(2, $completion);
                }

                /*
                 * WARNING - Removed try catching itself - possible behaviour change.
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object object) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure(object);
                            try {
                                String string;
                                void $this$invokeSuspend_u24lambda_u240;
                                void $this$newCall$iv;
                                Request.Builder builder;
                                Map map2 = GuiServerStatus.access$getStatus$p(this.this$0);
                                String string2 = this.$url;
                                Object object2 = HttpUtilsKt.getHttpClient();
                                Object object3 = this.$url;
                                boolean $i$f$newCall = false;
                                Request.Builder builder2 = builder = new Request.Builder();
                                void var10_15 = $this$newCall$iv;
                                boolean bl = false;
                                HttpUtilsKt.defaultAgent($this$invokeSuspend_u24lambda_u240.url((String)object3).head());
                                object2 = var10_15.newCall(builder.build()).execute();
                                object3 = null;
                                try {
                                    Response it = (Response)object2;
                                    boolean bl2 = false;
                                    int n = it.code();
                                    string = (200 <= n ? n < 500 : false) ? "green" : "red";
                                }
                                catch (Throwable throwable) {
                                    object3 = throwable;
                                    throw throwable;
                                }
                                finally {
                                    CloseableKt.closeFinally((Closeable)object2, (Throwable)object3);
                                }
                                object2 = string;
                                map2.put(string2, object2);
                            }
                            catch (IOException iOException) {
                                ((Map)GuiServerStatus.access$getStatus$p(this.this$0)).put(this.$url, "red");
                            }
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

    @Override
    protected void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (button.id == 1) {
            this.mc.displayGuiScreen(this.prevGui);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (1 == keyCode) {
            this.mc.displayGuiScreen(this.prevGui);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    public static final /* synthetic */ HashMap access$getStatus$p(GuiServerStatus $this) {
        return $this.status;
    }
}

