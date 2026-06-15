/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.tools;

import java.awt.Color;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileFilter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.TabUtils;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0016J \u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0010H\u0014J\b\u0010'\u001a\u00020\u001fH\u0002J\b\u0010(\u001a\u00020\u001fH\u0002J\u0018\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\bH\u0014J \u0010-\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010.\u001a\u00020\bH\u0014J\b\u0010/\u001a\u00020\u001fH\u0016J\b\u00100\u001a\u00020\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lnet/ccbluex/avocado/ui/client/tools/GuiPortScanner;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "ports", "Ljava/util/LinkedHashSet;", "", "Lkotlin/collections/LinkedHashSet;", "hostField", "Lnet/minecraft/client/gui/GuiTextField;", "minPortField", "maxPortField", "parallelismField", "buttonToggle", "Lnet/minecraft/client/gui/GuiButton;", "status", "", "host", "maxPort", "minPort", "scanJob", "Lkotlinx/coroutines/Job;", "running", "", "getRunning", "()Z", "checkedPort", "Ljava/util/concurrent/atomic/AtomicInteger;", "initGui", "", "drawScreen", "mouseX", "mouseY", "partialTicks", "", "actionPerformed", "button", "togglePortScanning", "exportPorts", "keyTyped", "typedChar", "", "keyCode", "mouseClicked", "mouseButton", "updateScreen", "onGuiClosed", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiPortScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiPortScanner.kt\nnet/ccbluex/avocado/ui/client/tools/GuiPortScanner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n1863#2,2:246\n*S KotlinDebug\n*F\n+ 1 GuiPortScanner.kt\nnet/ccbluex/avocado/ui/client/tools/GuiPortScanner\n*L\n192#1:246,2\n*E\n"})
public final class GuiPortScanner
extends AbstractScreen {
    @NotNull
    private final GuiScreen prevGui;
    @NotNull
    private final LinkedHashSet<Integer> ports;
    private GuiTextField hostField;
    private GuiTextField minPortField;
    private GuiTextField maxPortField;
    private GuiTextField parallelismField;
    private GuiButton buttonToggle;
    @NotNull
    private String status;
    @NotNull
    private String host;
    private int maxPort;
    private int minPort;
    @Nullable
    private Job scanJob;
    @NotNull
    private AtomicInteger checkedPort;

    public GuiPortScanner(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
        this.ports = new LinkedHashSet();
        this.status = "\u00a77Waiting...";
        this.host = "";
        this.checkedPort = new AtomicInteger(0);
    }

    private final boolean getRunning() {
        Job job = this.scanJob;
        return job != null ? job.isActive() : false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void initGui() {
        void $this$initGui_u24lambda_u246;
        GuiTextField $this$initGui_u24lambda_u244;
        GuiTextField $this$initGui_u24lambda_u242;
        GuiTextField $this$initGui_u24lambda_u240;
        GuiTextField guiTextField;
        Keyboard.enableRepeatEvents(true);
        GuiTextField guiTextField2 = guiTextField = new GuiTextField(0, Fonts.INSTANCE.getMinecraftFont(), this.width / 2 - 100, 60, 200, 20);
        GuiPortScanner guiPortScanner = this;
        boolean bl = false;
        $this$initGui_u24lambda_u240.setFocused(true);
        $this$initGui_u24lambda_u240.setMaxStringLength(Integer.MAX_VALUE);
        $this$initGui_u24lambda_u240.setText("localhost");
        guiPortScanner.hostField = guiTextField;
        $this$initGui_u24lambda_u240 = guiTextField = new GuiTextField(1, Fonts.INSTANCE.getMinecraftFont(), this.width / 2 - 100, 90, 90, 20);
        guiPortScanner = this;
        boolean bl2 = false;
        $this$initGui_u24lambda_u242.setMaxStringLength(5);
        $this$initGui_u24lambda_u242.setText("1");
        $this$initGui_u24lambda_u242.setValidator(arg_0 -> GuiPortScanner.initGui$lambda$2$lambda$1(this, arg_0));
        guiPortScanner.minPortField = guiTextField;
        $this$initGui_u24lambda_u242 = guiTextField = new GuiTextField(2, Fonts.INSTANCE.getMinecraftFont(), this.width / 2 + 10, 90, 90, 20);
        guiPortScanner = this;
        boolean bl3 = false;
        $this$initGui_u24lambda_u244.setMaxStringLength(5);
        $this$initGui_u24lambda_u244.setText("65535");
        $this$initGui_u24lambda_u244.setValidator(arg_0 -> GuiPortScanner.initGui$lambda$4$lambda$3(this, arg_0));
        guiPortScanner.maxPortField = guiTextField;
        $this$initGui_u24lambda_u244 = guiTextField = new GuiTextField(3, Fonts.INSTANCE.getMinecraftFont(), this.width / 2 - 100, 120, 200, 20);
        guiPortScanner = this;
        boolean bl4 = false;
        $this$initGui_u24lambda_u246.setMaxStringLength(Integer.MAX_VALUE);
        $this$initGui_u24lambda_u246.setText("64");
        $this$initGui_u24lambda_u246.setValidator(GuiPortScanner::initGui$lambda$6$lambda$5);
        guiPortScanner.parallelismField = guiTextField;
        this.buttonToggle = this.unaryPlus(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 95, this.getRunning() ? "Stop" : "Start"));
        this.unaryPlus(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120, "Back"));
        this.unaryPlus(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 155, "Export"));
        super.initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawBackground(0);
        Fonts.INSTANCE.getFontProductSans45().drawCenteredString("Port Scanner", this.width / 2, 34.0f, 0xFFFFFF);
        Fonts.INSTANCE.getFontProductSans40().drawCenteredString((String)(this.getRunning() ? "\u00a77" + this.checkedPort + " \u00a78/ \u00a77" + this.maxPort : this.status), this.width / 2, this.height / 4 + 80, 0xFFFFFF);
        GuiButton guiButton = this.buttonToggle;
        if (guiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonToggle");
            guiButton = null;
        }
        guiButton.displayString = this.getRunning() ? "Stop" : "Start";
        GuiTextField guiTextField = this.hostField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostField");
            guiTextField = null;
        }
        guiTextField.drawTextBox();
        GuiTextField guiTextField2 = this.minPortField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minPortField");
            guiTextField2 = null;
        }
        guiTextField2.drawTextBox();
        GuiTextField guiTextField3 = this.maxPortField;
        if (guiTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
            guiTextField3 = null;
        }
        guiTextField3.drawTextBox();
        GuiTextField guiTextField4 = this.parallelismField;
        if (guiTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parallelismField");
            guiTextField4 = null;
        }
        guiTextField4.drawTextBox();
        Fonts.INSTANCE.getFontProductSans45().drawString("\u00a7c\u00a7lPorts:", 2, 2, Color.WHITE.hashCode());
        int yOffset = 12;
        Iterator iterator2 = this.ports.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            int port = ((Number)iterator3.next()).intValue();
            Fonts.INSTANCE.getMinecraftFont().drawString(String.valueOf(port), 2, yOffset, Color.WHITE.hashCode());
            yOffset += Fonts.INSTANCE.getMinecraftFont().FONT_HEIGHT;
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        switch (button.id) {
            case 0: {
                this.mc.displayGuiScreen(this.prevGui);
                break;
            }
            case 1: {
                this.togglePortScanning();
                break;
            }
            case 2: {
                this.exportPorts();
            }
        }
        super.actionPerformed(button);
    }

    private final void togglePortScanning() {
        String string;
        GuiButton guiButton = this.buttonToggle;
        if (guiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonToggle");
            guiButton = null;
        }
        if (this.getRunning()) {
            Job job = this.scanJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
            string = "Start";
        } else {
            GuiTextField guiTextField = this.hostField;
            if (guiTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hostField");
                guiTextField = null;
            }
            this.host = guiTextField.getText();
            if (((CharSequence)this.host).length() == 0) {
                this.status = "\u00a7cInvalid host";
                return;
            }
            GuiTextField guiTextField2 = this.minPortField;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minPortField");
                guiTextField2 = null;
            }
            String string2 = guiTextField2.getText();
            Intrinsics.checkNotNullExpressionValue(string2, "getText(...)");
            Integer n = StringsKt.toIntOrNull(string2);
            if (n == null) {
                GuiPortScanner guiPortScanner = this;
                boolean bl = false;
                $this$togglePortScanning_u24lambda_u247.status = "\u00a7cInvalid min port";
                return;
            }
            this.minPort = n;
            GuiTextField guiTextField3 = this.maxPortField;
            if (guiTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
                guiTextField3 = null;
            }
            String string3 = guiTextField3.getText();
            Intrinsics.checkNotNullExpressionValue(string3, "getText(...)");
            Integer n2 = StringsKt.toIntOrNull(string3);
            if (n2 == null) {
                GuiPortScanner $this$togglePortScanning_u24lambda_u247 = this;
                boolean bl = false;
                $this$togglePortScanning_u24lambda_u248.status = "\u00a7cInvalid max port";
                return;
            }
            this.maxPort = n2;
            GuiTextField guiTextField4 = this.parallelismField;
            if (guiTextField4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parallelismField");
                guiTextField4 = null;
            }
            String string4 = guiTextField4.getText();
            Intrinsics.checkNotNullExpressionValue(string4, "getText(...)");
            Integer n3 = StringsKt.toIntOrNull(string4);
            if (n3 == null) {
                GuiPortScanner $this$togglePortScanning_u24lambda_u249 = this;
                boolean bl = false;
                $this$togglePortScanning_u24lambda_u249.status = "\u00a7cInvalid parallelism";
                return;
            }
            int parallelism = n3;
            this.scanJob = BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, parallelism, null){
                int label;
                private /* synthetic */ Object L$0;
                final /* synthetic */ GuiPortScanner this$0;
                final /* synthetic */ int $parallelism;
                {
                    this.this$0 = $receiver;
                    this.$parallelism = $parallelism;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object var1_1) {
                    var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure(var1_1);
                            $this$launch = (CoroutineScope)this.L$0;
                            GuiPortScanner.access$getPorts$p(this.this$0).clear();
                            GuiPortScanner.access$getCheckedPort$p(this.this$0).set(GuiPortScanner.access$getMinPort$p(this.this$0));
                            semaphore = SemaphoreKt.Semaphore$default(this.$parallelism, 0, 2, null);
                            var4_5 = new IntRange(GuiPortScanner.access$getMinPort$p(this.this$0), GuiPortScanner.access$getMaxPort$p(this.this$0));
                            var5_6 = this.this$0;
                            $i$f$map = false;
                            var7_8 = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            $i$f$mapTo = false;
                            var10_11 = $this$mapTo$iv$iv.iterator();
                            while (var10_11.hasNext()) {
                                var12_13 = item$iv$iv = ((IntIterator)var10_11).nextInt();
                                var14_15 = destination$iv$iv;
                                $i$a$-map-GuiPortScanner$togglePortScanning$3$1 = false;
                                var14_15.add(BuildersKt.launch$default($this$launch, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(semaphore, var5_6, (int)port, null){
                                    Object L$0;
                                    Object L$1;
                                    int I$0;
                                    int label;
                                    final /* synthetic */ Semaphore $semaphore;
                                    final /* synthetic */ GuiPortScanner this$0;
                                    final /* synthetic */ int $port;
                                    {
                                        this.$semaphore = $semaphore;
                                        this.this$0 = $receiver;
                                        this.$port = $port;
                                        super(2, $completion);
                                    }

                                    /*
                                     * WARNING - Removed try catching itself - possible behaviour change.
                                     * Unable to fully structure code
                                     */
                                    public final Object invokeSuspend(Object var1_1) {
                                        var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure(var1_1);
                                                var2_3 = this.$semaphore;
                                                var3_4 = this.this$0;
                                                var4_5 = this.$port;
                                                $i$f$withPermit = false;
                                                this.L$0 = $this$withPermit$iv;
                                                this.L$1 = var3_4;
                                                this.I$0 = var4_5;
                                                this.label = 1;
                                                v0 = $this$withPermit$iv.acquire(this);
                                                if (v0 == var13_2) {
                                                    return var13_2;
                                                }
                                                ** GOTO lbl26
                                            }
                                            case 1: {
                                                $i$f$withPermit = false;
                                                var4_5 = this.I$0;
                                                var3_4 = (GuiPortScanner)this.L$1;
                                                $this$withPermit$iv = (Semaphore)this.L$0;
                                                ResultKt.throwOnFailure($result);
                                                v0 = $result;
lbl26:
                                                // 3 sources

                                                $i$a$-withPermit-GuiPortScanner$togglePortScanning$3$1$1$1 = false;
                                                var7_11 = new Socket();
                                                var8_12 = null;
                                                try {
                                                    socket = (Socket)var7_11;
                                                    $i$a$-use-GuiPortScanner$togglePortScanning$3$1$1$1$1 = false;
                                                    socket.connect(new InetSocketAddress(GuiPortScanner.access$getHost$p(var3_4), var4_5), 500);
                                                    var9_14 = Unit.INSTANCE;
                                                }
                                                catch (Throwable var9_15) {
                                                    var8_12 = var9_15;
                                                    throw var9_15;
                                                }
                                                finally {
                                                    CloseableKt.closeFinally(var7_11, var8_12);
                                                }
                                                this.L$0 = $this$withPermit$iv;
                                                this.L$1 = var3_4;
                                                this.I$0 = var4_5;
                                                this.label = 2;
                                                v1 = BuildersKt.withContext(Dispatchers.getMain(), (Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(var3_4, var4_5, null){
                                                    int label;
                                                    final /* synthetic */ GuiPortScanner this$0;
                                                    final /* synthetic */ int $port;
                                                    {
                                                        this.this$0 = $receiver;
                                                        this.$port = $port;
                                                        super(2, $completion);
                                                    }

                                                    public final Object invokeSuspend(Object object) {
                                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        switch (this.label) {
                                                            case 0: {
                                                                ResultKt.throwOnFailure(object);
                                                                return Boxing.boxBoolean(GuiPortScanner.access$getPorts$p(this.this$0).add(Boxing.boxInt(this.$port)));
                                                            }
                                                        }
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }

                                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                        return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                                                    }

                                                    public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                                    }
                                                }, this);
                                                ** if (v1 != var13_2) goto lbl53
lbl52:
                                                // 1 sources

                                                return var13_2;
lbl53:
                                                // 1 sources

                                                ** GOTO lbl68
                                            }
                                            case 2: {
                                                $i$f$withPermit = false;
                                                $i$a$-withPermit-GuiPortScanner$togglePortScanning$3$1$1$1 = false;
                                                var4_5 = this.I$0;
                                                var3_4 = (GuiPortScanner)this.L$1;
                                                $this$withPermit$iv = (Semaphore)this.L$0;
                                                try {
                                                    ResultKt.throwOnFailure($result);
                                                    v1 = $result;
                                                    {
                                                        catch (Exception var8_13) {
                                                            // empty catch block
                                                        }
                                                    }
lbl68:
                                                    // 3 sources

                                                    GuiPortScanner.access$getCheckedPort$p(var3_4).set(var4_5);
                                                    var11_18 = Unit.INSTANCE;
                                                }
                                                catch (Throwable var12_19) {
                                                    throw var12_19;
                                                }
                                                finally {
                                                    $this$withPermit$iv.release();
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
                                }, 3, null));
                            }
                            this.label = 1;
                            v0 = AwaitKt.joinAll((List)destination$iv$iv, (Continuation<? super Unit>)this);
                            if (v0 == var15_2) {
                                return var15_2;
                            }
                            ** GOTO lbl32
                        }
                        case 1: {
                            ResultKt.throwOnFailure($result);
                            v0 = $result;
lbl32:
                            // 2 sources

                            if ((v1 = GuiPortScanner.access$getButtonToggle$p(this.this$0)) == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("buttonToggle");
                                v1 = null;
                            }
                            v1.displayString = "Start";
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    var var3_3 = new /* invalid duplicate definition of identical inner class */;
                    var3_3.L$0 = value;
                    return var3_3;
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }, 3, null);
            string = "Stop";
        }
        guiButton.displayString = string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void exportPorts() {
        File file = MiscUtils.saveFileChooser$default(new FileFilter[0], false, 2, null);
        if (file == null) {
            return;
        }
        File selectedFile = file;
        if (selectedFile.isDirectory()) {
            return;
        }
        try {
            if (!selectedFile.exists()) {
                selectedFile.createNewFile();
            }
            Object object = selectedFile;
            Object object2 = Charsets.UTF_8;
            int n = 8192;
            Object object3 = object;
            object = (object3 = (Writer)new OutputStreamWriter((OutputStream)new FileOutputStream((File)object3), (Charset)object2)) instanceof BufferedWriter ? (BufferedWriter)object3 : new BufferedWriter((Writer)object3, n);
            object2 = null;
            try {
                BufferedWriter fileWriter = (BufferedWriter)object;
                boolean bl = false;
                fileWriter.write("PortScanner Result\r\n");
                fileWriter.write("Host: " + this.host + "\r\n\r\n");
                fileWriter.write("Ports (" + this.minPort + " - " + this.maxPort + "):\r\n");
                Iterable $this$forEach$iv = this.ports;
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    int port = ((Number)element$iv).intValue();
                    boolean bl2 = false;
                    fileWriter.write(port + "\r\n");
                }
                Unit unit = Unit.INSTANCE;
            }
            catch (Throwable throwable) {
                object2 = throwable;
                throw throwable;
            }
            finally {
                CloseableKt.closeFinally((Closeable)object, (Throwable)object2);
            }
            JOptionPane.showMessageDialog(null, "Exported successfully!", "Port Scanner", 1);
        }
        catch (Exception e2) {
            e2.printStackTrace();
            MiscUtils.showMessageDialog$default("Error", "Exception class: " + e2.getClass().getName() + "\nMessage: " + e2.getMessage(), 0, 4, null);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (keyCode == 1) {
            this.mc.displayGuiScreen(this.prevGui);
            return;
        }
        if (keyCode == 15) {
            GuiTextField guiTextField;
            GuiTextField guiTextField2;
            GuiTextField guiTextField3;
            GuiTextField[] guiTextFieldArray = new GuiTextField[4];
            GuiTextField guiTextField4 = this.hostField;
            if (guiTextField4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hostField");
                guiTextField4 = guiTextFieldArray[0] = null;
            }
            if ((guiTextField3 = this.minPortField) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minPortField");
                guiTextField3 = guiTextFieldArray[1] = null;
            }
            if ((guiTextField2 = this.maxPortField) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
                guiTextField2 = guiTextFieldArray[2] = null;
            }
            if ((guiTextField = this.parallelismField) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parallelismField");
                guiTextField = null;
            }
            guiTextFieldArray[3] = guiTextField;
            TabUtils.INSTANCE.tab(guiTextFieldArray);
        }
        if (this.getRunning()) {
            return;
        }
        GuiTextField guiTextField = this.hostField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostField");
            guiTextField = null;
        }
        if (guiTextField.isFocused()) {
            GuiTextField guiTextField5 = this.hostField;
            if (guiTextField5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hostField");
                guiTextField5 = null;
            }
            guiTextField5.textboxKeyTyped(typedChar, keyCode);
        } else {
            GuiTextField guiTextField6 = this.minPortField;
            if (guiTextField6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minPortField");
                guiTextField6 = null;
            }
            if (guiTextField6.isFocused() && !Character.isLetter(typedChar)) {
                GuiTextField guiTextField7 = this.minPortField;
                if (guiTextField7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("minPortField");
                    guiTextField7 = null;
                }
                guiTextField7.textboxKeyTyped(typedChar, keyCode);
            } else {
                GuiTextField guiTextField8 = this.maxPortField;
                if (guiTextField8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
                    guiTextField8 = null;
                }
                if (guiTextField8.isFocused() && !Character.isLetter(typedChar)) {
                    GuiTextField guiTextField9 = this.maxPortField;
                    if (guiTextField9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
                        guiTextField9 = null;
                    }
                    guiTextField9.textboxKeyTyped(typedChar, keyCode);
                } else {
                    GuiTextField guiTextField10 = this.parallelismField;
                    if (guiTextField10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parallelismField");
                        guiTextField10 = null;
                    }
                    if (guiTextField10.isFocused() && !Character.isLetter(typedChar)) {
                        GuiTextField guiTextField11 = this.parallelismField;
                        if (guiTextField11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parallelismField");
                            guiTextField11 = null;
                        }
                        guiTextField11.textboxKeyTyped(typedChar, keyCode);
                    }
                }
            }
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        GuiTextField guiTextField = this.hostField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostField");
            guiTextField = null;
        }
        guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        GuiTextField guiTextField2 = this.minPortField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minPortField");
            guiTextField2 = null;
        }
        guiTextField2.mouseClicked(mouseX, mouseY, mouseButton);
        GuiTextField guiTextField3 = this.maxPortField;
        if (guiTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
            guiTextField3 = null;
        }
        guiTextField3.mouseClicked(mouseX, mouseY, mouseButton);
        GuiTextField guiTextField4 = this.parallelismField;
        if (guiTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parallelismField");
            guiTextField4 = null;
        }
        guiTextField4.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void updateScreen() {
        GuiTextField guiTextField = this.hostField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostField");
            guiTextField = null;
        }
        guiTextField.updateCursorCounter();
        GuiTextField guiTextField2 = this.minPortField;
        if (guiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minPortField");
            guiTextField2 = null;
        }
        guiTextField2.updateCursorCounter();
        GuiTextField guiTextField3 = this.maxPortField;
        if (guiTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
            guiTextField3 = null;
        }
        guiTextField3.updateCursorCounter();
        GuiTextField guiTextField4 = this.parallelismField;
        if (guiTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parallelismField");
            guiTextField4 = null;
        }
        guiTextField4.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        Job job = this.scanJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        super.onGuiClosed();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean initGui$lambda$2$lambda$1(GuiPortScanner this$0, String it) {
        String string = it;
        Object object = string;
        if (string == null) return false;
        Integer n = StringsKt.toIntOrNull((String)object);
        object = n;
        if (n == null) return false;
        int intValue = (Integer)object;
        if (intValue < 0) return false;
        GuiTextField guiTextField = this$0.maxPortField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maxPortField");
            guiTextField = null;
        }
        String string2 = guiTextField.getText();
        Intrinsics.checkNotNullExpressionValue(string2, "getText(...)");
        if (intValue >= Integer.parseInt(string2)) return false;
        return true;
    }

    private static final boolean initGui$lambda$4$lambda$3(GuiPortScanner this$0, String it) {
        Object object = it;
        if (object == null || (object = StringsKt.toIntOrNull((String)object)) == null) {
            return false;
        }
        int intValue = (Integer)object;
        GuiTextField guiTextField = this$0.minPortField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("minPortField");
            guiTextField = null;
        }
        String string = guiTextField.getText();
        Intrinsics.checkNotNullExpressionValue(string, "getText(...)");
        return intValue > Integer.parseInt(string) && intValue < 65536;
    }

    private static final boolean initGui$lambda$6$lambda$5(String it) {
        Object object = it;
        if (object == null || (object = StringsKt.toIntOrNull((String)object)) == null) {
            return false;
        }
        int intValue = (Integer)object;
        return intValue > 0;
    }

    public static final /* synthetic */ LinkedHashSet access$getPorts$p(GuiPortScanner $this) {
        return $this.ports;
    }

    public static final /* synthetic */ AtomicInteger access$getCheckedPort$p(GuiPortScanner $this) {
        return $this.checkedPort;
    }

    public static final /* synthetic */ int access$getMinPort$p(GuiPortScanner $this) {
        return $this.minPort;
    }

    public static final /* synthetic */ int access$getMaxPort$p(GuiPortScanner $this) {
        return $this.maxPort;
    }

    public static final /* synthetic */ GuiButton access$getButtonToggle$p(GuiPortScanner $this) {
        return $this.buttonToggle;
    }

    public static final /* synthetic */ String access$getHost$p(GuiPortScanner $this) {
        return $this.host;
    }
}

