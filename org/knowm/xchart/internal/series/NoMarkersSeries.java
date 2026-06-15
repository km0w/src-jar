/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.series;

import org.knowm.xchart.internal.series.AxesChartSeriesNumericalNoErrorBars;
import org.knowm.xchart.internal.series.Series;

public abstract class NoMarkersSeries
extends AxesChartSeriesNumericalNoErrorBars {
    protected NoMarkersSeries(String name, double[] xData, double[] yData, double[] extraValues, Series.DataType axisType) {
        super(name, xData, yData, extraValues, axisType);
        this.extraValues = extraValues;
        this.calculateMinMax();
    }

    @Override
    protected void calculateMinMax() {
        double[] xMinMax = this.findMinMax(this.xData);
        this.xMin = xMinMax[0];
        this.xMax = xMinMax[1];
        double[] yMinMax = this.findMinMax(this.yData);
        this.yMin = yMinMax[0];
        this.yMax = yMinMax[1];
    }
}

