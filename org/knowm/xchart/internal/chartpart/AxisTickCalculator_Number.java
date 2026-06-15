/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.util.List;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.internal.chartpart.AxisTickCalculator_;
import org.knowm.xchart.internal.chartpart.Formatter_Number;
import org.knowm.xchart.style.AxesChartStyler;

class AxisTickCalculator_Number
extends AxisTickCalculator_ {
    private final Formatter_Number formatterNumber;

    public AxisTickCalculator_Number(Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, AxesChartStyler styler) {
        super(axisDirection, workingSpace, minValue, maxValue, styler);
        this.formatterNumber = new Formatter_Number(styler, axisDirection, minValue, maxValue);
        this.axisFormat = this.formatterNumber;
        this.calculate();
    }

    AxisTickCalculator_Number(Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, List<Double> axisValues, AxesChartStyler styler) {
        super(axisDirection, workingSpace, minValue, maxValue, axisValues, styler);
        this.formatterNumber = new Formatter_Number(styler, axisDirection, minValue, maxValue);
        this.axisFormat = this.formatterNumber;
        this.calculate();
    }

    public AxisTickCalculator_Number(Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, AxesChartStyler styler, int yIndex) {
        super(axisDirection, workingSpace, minValue, maxValue, styler);
        this.formatterNumber = new Formatter_Number(styler, axisDirection, minValue, maxValue, yIndex);
        this.axisFormat = this.formatterNumber;
        this.calculate();
    }
}

