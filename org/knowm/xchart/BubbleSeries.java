/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import org.knowm.xchart.internal.chartpart.RenderableSeries;
import org.knowm.xchart.internal.series.NoMarkersSeries;
import org.knowm.xchart.internal.series.Series;

public class BubbleSeries
extends NoMarkersSeries {
    private BubbleSeriesRenderStyle bubbleSeriesRenderStyle = null;

    public BubbleSeries(String name, double[] xData, double[] yData, double[] bubbleSizes) {
        super(name, xData, yData, bubbleSizes, Series.DataType.Number);
    }

    public BubbleSeriesRenderStyle getBubbleSeriesRenderStyle() {
        return this.bubbleSeriesRenderStyle;
    }

    public void setBubbleSeriesRenderStyle(BubbleSeriesRenderStyle bubbleSeriesRenderStyle) {
        this.bubbleSeriesRenderStyle = bubbleSeriesRenderStyle;
    }

    @Override
    public RenderableSeries.LegendRenderType getLegendRenderType() {
        return this.bubbleSeriesRenderStyle.getLegendRenderType();
    }

    public static enum BubbleSeriesRenderStyle implements RenderableSeries
    {
        Round(RenderableSeries.LegendRenderType.Box);

        private final RenderableSeries.LegendRenderType legendRenderType;

        private BubbleSeriesRenderStyle(RenderableSeries.LegendRenderType legendRenderType) {
            this.legendRenderType = legendRenderType;
        }

        @Override
        public RenderableSeries.LegendRenderType getLegendRenderType() {
            return this.legendRenderType;
        }
    }
}

