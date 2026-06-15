/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.math.BigDecimal;
import org.knowm.xchart.internal.Utils;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.internal.chartpart.AxisTickCalculator_;
import org.knowm.xchart.internal.chartpart.Formatter_LogNumber;
import org.knowm.xchart.style.AxesChartStyler;

class AxisTickCalculator_Logarithmic
extends AxisTickCalculator_ {
    private final Formatter_LogNumber formatterLogNumber;

    public AxisTickCalculator_Logarithmic(Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, AxesChartStyler styler) {
        super(axisDirection, workingSpace, minValue, maxValue, styler);
        this.formatterLogNumber = new Formatter_LogNumber(styler, axisDirection);
        this.axisFormat = this.formatterLogNumber;
        this.calculate();
    }

    public AxisTickCalculator_Logarithmic(Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, AxesChartStyler styler, int yIndex) {
        super(axisDirection, workingSpace, minValue, maxValue, styler);
        this.formatterLogNumber = new Formatter_LogNumber(styler, axisDirection, yIndex);
        this.axisFormat = this.formatterLogNumber;
        this.calculate();
    }

    @Override
    protected void calculate() {
        if (this.minValue == this.maxValue) {
            this.tickLabels.add(this.formatterLogNumber.format(BigDecimal.valueOf(this.maxValue).doubleValue()));
            this.tickLocations.add(this.workingSpace / 2.0);
            return;
        }
        double tickSpace = this.styler.getPlotContentSize() * this.workingSpace;
        if (tickSpace < (double)this.styler.getXAxisTickMarkSpacingHint()) {
            return;
        }
        double margin = Utils.getTickStartOffset(this.workingSpace, tickSpace);
        int logMin = (int)Math.floor(Math.log10(this.minValue));
        int logMax = (int)Math.ceil(Math.log10(this.maxValue));
        int firstPosition = 1;
        double tickStep = Utils.pow(10.0, logMin - 1);
        boolean axisDecadeOnly = this.axisDirection == Axis.Direction.X ? this.styler.isXAxisLogarithmicDecadeOnly() : this.styler.isYAxisLogarithmicDecadeOnly();
        for (int i2 = logMin; i2 <= logMax; ++i2) {
            for (int j = firstPosition; j <= 10; ++j) {
                double tickValue = Math.pow(10.0, i2) * (double)j;
                if (tickValue < this.minValue - tickStep) continue;
                if (tickValue > this.maxValue + tickStep) break;
                if (!axisDecadeOnly || j == 1 || j == 10) {
                    this.tickLabels.add(this.formatterLogNumber.format(tickValue));
                } else {
                    this.tickLabels.add(null);
                }
                double tickLabelPosition = (int)(margin + (Math.log10(tickValue) - Math.log10(this.minValue)) / (Math.log10(this.maxValue) - Math.log10(this.minValue)) * tickSpace);
                this.tickLocations.add(tickLabelPosition);
            }
            tickStep = Math.pow(10.0, i2);
            firstPosition = 2;
        }
        if (this.tickLocations.size() <= 1) {
            this.tickLabels.add(this.formatterLogNumber.format(this.minValue));
            this.tickLocations.add(margin);
            this.tickLabels.add(this.formatterLogNumber.format(this.maxValue));
            this.tickLocations.add(margin + tickSpace);
        }
    }
}

