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
import kotlin.collections.CollectionsKt;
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
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.TickedActions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.lwjgl.opengl.Display;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u0005H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006 "}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/RotationRecorder;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "captureNegativeNumbers", "", "getCaptureNegativeNumbers", "()Z", "captureNegativeNumbers$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "ticks", "", "", "yawDiffs", "pitchDiffs", "chart", "Lorg/knowm/xchart/XYChart;", "failed", "onEnable", "", "onMotion", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onDisable", "saveChart", "fileName", "", "mcDir", "Ljava/io/File;", "updateRecordInfo", "wasPreviousTick", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRotationRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotationRecorder.kt\nnet/ccbluex/avocado/features/module/modules/misc/RotationRecorder\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,131:1\n22#2,7:132\n*S KotlinDebug\n*F\n+ 1 RotationRecorder.kt\nnet/ccbluex/avocado/features/module/modules/misc/RotationRecorder\n*L\n77#1:132,7\n*E\n"})
public final class RotationRecorder
extends Module {
    @NotNull
    public static final RotationRecorder INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue captureNegativeNumbers$delegate;
    @NotNull
    private static final List<Double> ticks;
    @NotNull
    private static final List<Double> yawDiffs;
    @NotNull
    private static final List<Double> pitchDiffs;
    @Nullable
    private static XYChart chart;
    private static boolean failed;
    @NotNull
    private static final Unit onMotion;

    private RotationRecorder() {
        super("RotationRecorder", Category.MISC, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getCaptureNegativeNumbers() {
        return (Boolean)captureNegativeNumbers$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    @Override
    public void onEnable() {
        this.updateRecordInfo(true);
        try {
            XYSeries xYSeries;
            XYChart xYChart;
            XYChart $this$onEnable_u24lambda_u242 = xYChart = new XYChart(Display.getWidth(), Display.getHeight());
            boolean bl = false;
            $this$onEnable_u24lambda_u242.setTitle("Yaw and Pitch Differences Over Time");
            $this$onEnable_u24lambda_u242.setXAxisTitle("Time (ticks)");
            $this$onEnable_u24lambda_u242.setYAxisTitle("Differences (degrees)");
            XYSeries $this$onEnable_u24lambda_u242_u24lambda_u240 = xYSeries = $this$onEnable_u24lambda_u242.addSeries("Yaw Differences", CollectionsKt.toDoubleArray((Collection<Double>)ticks), CollectionsKt.toDoubleArray((Collection<Double>)yawDiffs));
            boolean bl2 = false;
            $this$onEnable_u24lambda_u242_u24lambda_u240.setXYSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);
            $this$onEnable_u24lambda_u242_u24lambda_u240.setLineColor(Color.BLUE);
            $this$onEnable_u24lambda_u242_u24lambda_u240.setSmooth(true);
            XYSeries $this$onEnable_u24lambda_u242_u24lambda_u241 = xYSeries = $this$onEnable_u24lambda_u242.addSeries("Pitch Differences", CollectionsKt.toDoubleArray((Collection<Double>)ticks), CollectionsKt.toDoubleArray((Collection<Double>)pitchDiffs));
            boolean bl3 = false;
            $this$onEnable_u24lambda_u242_u24lambda_u241.setXYSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);
            $this$onEnable_u24lambda_u242_u24lambda_u241.setLineColor(Color.RED);
            $this$onEnable_u24lambda_u242_u24lambda_u241.setSmooth(true);
            chart = xYChart;
        }
        catch (Exception e2) {
            e2.printStackTrace();
            ClientUtilsKt.chat("Failed to start recording rotations, disabling module");
            TickedActions.nextTick$default(TickedActions.INSTANCE, this, 0, false, RotationRecorder::onEnable$lambda$3, 3, null);
            return;
        }
        ClientUtilsKt.chat("Started recording rotations.");
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @Override
    public void onDisable() {
        if (!failed) {
            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
            String formattedDateTime = currentDateTime.format(formatter);
            this.saveChart("rotations_" + formattedDateTime + ".png", FileManager.INSTANCE.getDir());
        }
        failed = false;
        ticks.clear();
        yawDiffs.clear();
        pitchDiffs.clear();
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
        float yawDiff = RotationUtils.INSTANCE.angleDifference(RotationUtils.INSTANCE.getServerRotation().getYaw(), RotationUtils.INSTANCE.getLastRotations().get(1).getYaw());
        float pitchDiff = RotationUtils.INSTANCE.angleDifference(RotationUtils.INSTANCE.getServerRotation().getPitch(), RotationUtils.INSTANCE.getLastRotations().get(1).getPitch());
        if (!this.getCaptureNegativeNumbers()) {
            yawDiff = Math.abs(yawDiff);
            pitchDiff = Math.abs(pitchDiff);
        }
        ticks.add((double)ClientUtils.INSTANCE.getRunTimeTicks() - (double)(wasPreviousTick ? 1 : 0));
        yawDiffs.add(Double.valueOf(yawDiff));
        pitchDiffs.add(Double.valueOf(pitchDiff));
    }

    static /* synthetic */ void updateRecordInfo$default(RotationRecorder rotationRecorder, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        rotationRecorder.updateRecordInfo(bl);
    }

    private static final void onEnable$lambda$3() {
        failed = true;
        INSTANCE.setState(false);
    }

    private static final Unit onMotion$lambda$4(MotionEvent event2) {
        block2: {
            Intrinsics.checkNotNullParameter(event2, "event");
            if (event2.getEventState() != EventState.POST || failed) {
                return Unit.INSTANCE;
            }
            RotationRecorder.updateRecordInfo$default(INSTANCE, false, 1, null);
            XYChart xYChart = chart;
            if (xYChart != null) {
                xYChart.updateXYSeries("Yaw Differences", CollectionsKt.toDoubleArray((Collection<Double>)ticks), CollectionsKt.toDoubleArray((Collection<Double>)yawDiffs), null);
            }
            XYChart xYChart2 = chart;
            if (xYChart2 == null) break block2;
            xYChart2.updateXYSeries("Pitch Differences", CollectionsKt.toDoubleArray((Collection<Double>)ticks), CollectionsKt.toDoubleArray((Collection<Double>)pitchDiffs), null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotationRecorder.class, "captureNegativeNumbers", "getCaptureNegativeNumbers()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new RotationRecorder();
        captureNegativeNumbers$delegate = Configurable.boolean$default(INSTANCE, "CaptureNegativeNumbers", false, null, 4, null);
        ticks = new ArrayList();
        yawDiffs = new ArrayList();
        pitchDiffs = new ArrayList();
        object = INSTANCE;
        Function1<MotionEvent, Unit> action$iv = RotationRecorder::onMotion$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

