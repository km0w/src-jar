/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.util.List;
import java.util.function.Function;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.internal.chartpart.AxisTickCalculator_;
import org.knowm.xchart.internal.chartpart.Formatter_Custom;
import org.knowm.xchart.style.AxesChartStyler;

class AxisTickCalculator_Callback
extends AxisTickCalculator_ {
    public AxisTickCalculator_Callback(Function<Double, String> formattingCallback, Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, AxesChartStyler styler) {
        super(axisDirection, workingSpace, minValue, maxValue, styler);
        this.axisFormat = new Formatter_Custom(formattingCallback);
        this.calculate();
    }

    AxisTickCalculator_Callback(Function<Double, String> formattingCallback, Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, List<Double> axisValues, AxesChartStyler styler) {
        super(axisDirection, workingSpace, minValue, maxValue, axisValues, styler);
        this.axisFormat = new Formatter_Custom(formattingCallback);
        this.calculate();
    }
}

