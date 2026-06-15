/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.TickEndEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.timing.TickedActions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.lwjgl.opengl.Display;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u001c\u001a\u00020\u0017H\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0012\u0010\"\u001a\u00020\u00172\b\b\u0002\u0010#\u001a\u00020\u0005H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/ClickRecorder;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "recordRightClick", "", "getRecordRightClick", "()Z", "recordRightClick$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "recordMiddleClick", "getRecordMiddleClick", "recordMiddleClick$delegate", "ticks", "", "", "leftClicks", "rightClicks", "middleClicks", "chart", "Lorg/knowm/xchart/XYChart;", "failed", "onEnable", "", "onTickEnding", "getOnTickEnding", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onDisable", "saveChart", "fileName", "", "mcDir", "Ljava/io/File;", "updateRecordInfo", "wasPreviousTick", "Avocado"})
@SourceDebugExtension(value={"SMAP\nClickRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickRecorder.kt\nnet/ccbluex/avocado/features/module/modules/misc/ClickRecorder\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,129:1\n22#2,7:130\n*S KotlinDebug\n*F\n+ 1 ClickRecorder.kt\nnet/ccbluex/avocado/features/module/modules/misc/ClickRecorder\n*L\n78#1:130,7\n*E\n"})
public final class ClickRecorder
extends Module {
    @NotNull
    public static final ClickRecorder INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue recordRightClick$delegate;
    @NotNull
    private static final BoolValue recordMiddleClick$delegate;
    @NotNull
    private static final List<Integer> ticks;
    @NotNull
    private static final List<Integer> leftClicks;
    @NotNull
    private static final List<Integer> rightClicks;
    @NotNull
    private static final List<Integer> middleClicks;
    @Nullable
    private static XYChart chart;
    private static boolean failed;
    @NotNull
    private static final Unit onTickEnding;

    private ClickRecorder() {
        super("ClickRecorder", Category.MISC, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getRecordRightClick() {
        return (Boolean)recordRightClick$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getRecordMiddleClick() {
        return (Boolean)recordMiddleClick$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    @Override
    public void onEnable() {
        this.updateRecordInfo(true);
        try {
            XYSeries xYSeries;
            XYChart xYChart;
            XYChart $this$onEnable_u24lambda_u243 = xYChart = new XYChart(Display.getWidth() * 2, Display.getHeight() / 2);
            boolean bl = false;
            $this$onEnable_u24lambda_u243.setTitle("Clicks Over Time");
            $this$onEnable_u24lambda_u243.setXAxisTitle("Time (ticks)");
            $this$onEnable_u24lambda_u243.setYAxisTitle("Clicks");
            XYSeries $this$onEnable_u24lambda_u243_u24lambda_u240 = xYSeries = $this$onEnable_u24lambda_u243.addSeries("Left Clicks", ticks, leftClicks);
            boolean bl2 = false;
            $this$onEnable_u24lambda_u243_u24lambda_u240.setXYSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);
            $this$onEnable_u24lambda_u243_u24lambda_u240.setLineColor(Color.RED);
            $this$onEnable_u24lambda_u243_u24lambda_u240.setSmooth(true);
            XYSeries $this$onEnable_u24lambda_u243_u24lambda_u241 = xYSeries = $this$onEnable_u24lambda_u243.addSeries("Right Clicks", ticks, rightClicks);
            boolean bl3 = false;
            $this$onEnable_u24lambda_u243_u24lambda_u241.setXYSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);
            $this$onEnable_u24lambda_u243_u24lambda_u241.setLineColor(Color.BLUE);
            $this$onEnable_u24lambda_u243_u24lambda_u241.setSmooth(true);
            XYSeries $this$onEnable_u24lambda_u243_u24lambda_u242 = xYSeries = $this$onEnable_u24lambda_u243.addSeries("Middle Clicks", ticks, middleClicks);
            boolean bl4 = false;
            $this$onEnable_u24lambda_u243_u24lambda_u242.setXYSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);
            $this$onEnable_u24lambda_u243_u24lambda_u242.setLineColor(Color.GREEN);
            $this$onEnable_u24lambda_u243_u24lambda_u242.setSmooth(true);
            chart = xYChart;
        }
        catch (Exception e2) {
            e2.printStackTrace();
            ClientUtilsKt.chat("Failed to start recording clicks, disabling module");
            TickedActions.nextTick$default(TickedActions.INSTANCE, this, 0, false, ClickRecorder::onEnable$lambda$4, 3, null);
            return;
        }
        ClientUtilsKt.chat("Started recording clicks.");
    }

    @NotNull
    public final Unit getOnTickEnding() {
        return onTickEnding;
    }

    @Override
    public void onDisable() {
        if (!failed) {
            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
            String formattedDateTime = currentDateTime.format(formatter);
            this.saveChart("clicks_" + formattedDateTime + ".png", FileManager.INSTANCE.getDir());
        }
        failed = false;
        ticks.clear();
        leftClicks.clear();
        rightClicks.clear();
        middleClicks.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void saveChart(String fileName, File mcDir) {
        File file = new File(mcDir, fileName);
        try {
            BitmapEncoder.saveBitmap((Chart)chart, file.getAbsolutePath(), BitmapEncoder.BitmapFormat.PNG);
        }
        catch (IOException e2) {
            e2.printStackTrace();
        }
        finally {
            ClientUtilsKt.chat("Saved as " + fileName + " in " + mcDir);
        }
    }

    private final void updateRecordInfo(boolean wasPreviousTick) {
        int runTimeTicks = ClientUtils.INSTANCE.getRunTimeTicks() - (wasPreviousTick ? 1 : 0);
        Integer n = runTimeTicks;
        ((Collection)ticks).add(n);
        ((Collection)leftClicks).add(CPSCounter.INSTANCE.getCPS(CPSCounter.MouseButton.LEFT, runTimeTicks));
        ((Collection)rightClicks).add(this.getRecordRightClick() ? CPSCounter.INSTANCE.getCPS(CPSCounter.MouseButton.RIGHT, runTimeTicks) : 0);
        ((Collection)middleClicks).add(this.getRecordMiddleClick() ? CPSCounter.INSTANCE.getCPS(CPSCounter.MouseButton.MIDDLE, runTimeTicks) : 0);
    }

    static /* synthetic */ void updateRecordInfo$default(ClickRecorder clickRecorder, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        clickRecorder.updateRecordInfo(bl);
    }

    private static final void onEnable$lambda$4() {
        failed = true;
        INSTANCE.setState(false);
    }

    private static final Unit onTickEnding$lambda$5(TickEndEvent it) {
        block2: {
            Intrinsics.checkNotNullParameter(it, "it");
            ClickRecorder.updateRecordInfo$default(INSTANCE, false, 1, null);
            XYChart xYChart = chart;
            if (xYChart != null) {
                xYChart.updateXYSeries("Left Clicks", ticks, leftClicks, null);
            }
            XYChart xYChart2 = chart;
            if (xYChart2 != null) {
                xYChart2.updateXYSeries("Right Clicks", ticks, rightClicks, null);
            }
            XYChart xYChart3 = chart;
            if (xYChart3 == null) break block2;
            xYChart3.updateXYSeries("Middle Clicks", ticks, middleClicks, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ClickRecorder.class, "recordRightClick", "getRecordRightClick()Z", 0)), Reflection.property1(new PropertyReference1Impl(ClickRecorder.class, "recordMiddleClick", "getRecordMiddleClick()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ClickRecorder();
        recordRightClick$delegate = Configurable.boolean$default(INSTANCE, "RecordRightClick", false, null, 4, null);
        recordMiddleClick$delegate = Configurable.boolean$default(INSTANCE, "RecordMiddleClick", false, null, 4, null);
        ticks = new ArrayList();
        leftClicks = new ArrayList();
        rightClicks = new ArrayList();
        middleClicks = new ArrayList();
        object = INSTANCE;
        Function1<TickEndEvent, Unit> action$iv = ClickRecorder::onTickEnding$lambda$5;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(TickEndEvent.class, new EventHook<TickEndEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTickEnding = Unit.INSTANCE;
    }
}

