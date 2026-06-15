/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import org.knowm.xchart.HeatMapChart;
import org.knowm.xchart.internal.ChartBuilder;

public class HeatMapChartBuilder
extends ChartBuilder<HeatMapChartBuilder, HeatMapChart> {
    String xAxisTitle = "";
    String yAxisTitle = "";

    public HeatMapChartBuilder xAxisTitle(String xAxisTitle) {
        this.xAxisTitle = xAxisTitle;
        return this;
    }

    public HeatMapChartBuilder yAxisTitle(String yAxisTitle) {
        this.yAxisTitle = yAxisTitle;
        return this;
    }

    @Override
    public HeatMapChart build() {
        return new HeatMapChart(this);
    }
}

