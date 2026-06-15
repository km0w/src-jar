/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import org.knowm.xchart.internal.chartpart.RenderableSeries;
import org.knowm.xchart.internal.series.Series;

public class PieSeries
extends Series {
    private PieSeriesRenderStyle chartPieSeriesRenderStyle = null;
    private Number value;

    public PieSeries(String name, Number value) {
        super(name);
        this.value = value;
    }

    public void replaceData(Number value) {
        this.value = value;
    }

    public PieSeriesRenderStyle getChartPieSeriesRenderStyle() {
        return this.chartPieSeriesRenderStyle;
    }

    public PieSeries setChartPieSeriesRenderStyle(PieSeriesRenderStyle chartPieSeriesRenderStyle) {
        this.chartPieSeriesRenderStyle = chartPieSeriesRenderStyle;
        return this;
    }

    public Number getValue() {
        return this.value;
    }

    public void setValue(Number value) {
        this.value = value;
    }

    @Override
    public RenderableSeries.LegendRenderType getLegendRenderType() {
        return null;
    }

    public static enum PieSeriesRenderStyle {
        Pie,
        Donut;

    }
}

