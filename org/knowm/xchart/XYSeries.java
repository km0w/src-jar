/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import org.knowm.xchart.internal.chartpart.RenderableSeries;
import org.knowm.xchart.internal.series.AxesChartSeriesNumericalNoErrorBars;
import org.knowm.xchart.internal.series.Series;

public class XYSeries
extends AxesChartSeriesNumericalNoErrorBars {
    private XYSeriesRenderStyle xySeriesRenderStyle = null;
    private boolean smooth;

    public XYSeries(String name, double[] xData, double[] yData, double[] errorBars, Series.DataType axisType) {
        super(name, xData, yData, errorBars, axisType);
    }

    public XYSeriesRenderStyle getXYSeriesRenderStyle() {
        return this.xySeriesRenderStyle;
    }

    public XYSeries setXYSeriesRenderStyle(XYSeriesRenderStyle chartXYSeriesRenderStyle) {
        this.xySeriesRenderStyle = chartXYSeriesRenderStyle;
        return this;
    }

    @Override
    public RenderableSeries.LegendRenderType getLegendRenderType() {
        return this.xySeriesRenderStyle.getLegendRenderType();
    }

    public boolean isSmooth() {
        return this.smooth;
    }

    public void setSmooth(boolean smooth) {
        this.smooth = smooth;
    }

    public static enum XYSeriesRenderStyle implements RenderableSeries
    {
        Line(RenderableSeries.LegendRenderType.Line),
        Area(RenderableSeries.LegendRenderType.Line),
        Step(RenderableSeries.LegendRenderType.Line),
        StepArea(RenderableSeries.LegendRenderType.Line),
        PolygonArea(RenderableSeries.LegendRenderType.Box),
        Scatter(RenderableSeries.LegendRenderType.Scatter);

        private final RenderableSeries.LegendRenderType legendRenderType;

        private XYSeriesRenderStyle(RenderableSeries.LegendRenderType legendRenderType) {
            this.legendRenderType = legendRenderType;
        }

        @Override
        public RenderableSeries.LegendRenderType getLegendRenderType() {
            return this.legendRenderType;
        }
    }
}

