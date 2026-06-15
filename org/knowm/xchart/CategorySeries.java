/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import java.util.List;
import org.knowm.xchart.internal.chartpart.RenderableSeries;
import org.knowm.xchart.internal.series.AxesChartSeriesCategory;
import org.knowm.xchart.internal.series.Series;

public class CategorySeries
extends AxesChartSeriesCategory {
    private boolean isOverlapped = false;
    private CategorySeriesRenderStyle chartCategorySeriesRenderStyle = null;

    public CategorySeries(String name, List<?> xData, List<? extends Number> yData, List<? extends Number> errorBars, Series.DataType axisType) {
        super(name, xData, yData, errorBars, axisType);
    }

    public CategorySeriesRenderStyle getChartCategorySeriesRenderStyle() {
        return this.chartCategorySeriesRenderStyle;
    }

    public CategorySeries setChartCategorySeriesRenderStyle(CategorySeriesRenderStyle categorySeriesRenderStyle) {
        this.chartCategorySeriesRenderStyle = categorySeriesRenderStyle;
        return this;
    }

    public boolean isOverlapped() {
        return this.isOverlapped;
    }

    public CategorySeries setOverlapped(boolean overlapped) {
        this.isOverlapped = overlapped;
        return this;
    }

    @Override
    public RenderableSeries.LegendRenderType getLegendRenderType() {
        return this.chartCategorySeriesRenderStyle.getLegendRenderType();
    }

    public static enum CategorySeriesRenderStyle implements RenderableSeries
    {
        Line(RenderableSeries.LegendRenderType.Line),
        Area(RenderableSeries.LegendRenderType.Line),
        Scatter(RenderableSeries.LegendRenderType.Scatter),
        SteppedBar(RenderableSeries.LegendRenderType.Box),
        Bar(RenderableSeries.LegendRenderType.BoxNoOutline),
        Stick(RenderableSeries.LegendRenderType.Line);

        private final RenderableSeries.LegendRenderType legendRenderType;

        private CategorySeriesRenderStyle(RenderableSeries.LegendRenderType legendRenderType) {
            this.legendRenderType = legendRenderType;
        }

        @Override
        public RenderableSeries.LegendRenderType getLegendRenderType() {
            return this.legendRenderType;
        }
    }
}

