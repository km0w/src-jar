/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import org.knowm.xchart.OHLCChart;
import org.knowm.xchart.internal.ChartBuilder;

public class OHLCChartBuilder
extends ChartBuilder<OHLCChartBuilder, OHLCChart> {
    String xAxisTitle = "";
    String yAxisTitle = "";

    public OHLCChartBuilder xAxisTitle(String xAxisTitle) {
        this.xAxisTitle = xAxisTitle;
        return this;
    }

    public OHLCChartBuilder yAxisTitle(String yAxisTitle) {
        this.yAxisTitle = yAxisTitle;
        return this;
    }

    @Override
    public OHLCChart build() {
        return new OHLCChart(this);
    }
}

