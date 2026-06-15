/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import java.awt.Color;
import org.knowm.xchart.internal.chartpart.RenderableSeries;
import org.knowm.xchart.internal.series.MarkerSeries;
import org.knowm.xchart.internal.series.Series;

public class OHLCSeries
extends MarkerSeries {
    private double[] xData;
    private double[] openData;
    private double[] highData;
    private double[] lowData;
    private double[] closeData;
    private long[] volumeData;
    private double[] yData;
    private OHLCSeriesRenderStyle ohlcSeriesRenderStyle;
    private Color upColor;
    private Color downColor;

    public OHLCSeries(String name, double[] xData, double[] openData, double[] highData, double[] lowData, double[] closeData, Series.DataType xAxisDataType) {
        this(name, xData, openData, highData, lowData, closeData, null, xAxisDataType);
    }

    public OHLCSeries(String name, double[] xData, double[] openData, double[] highData, double[] lowData, double[] closeData, long[] volumeData, Series.DataType xAxisDataType) {
        super(name, xAxisDataType);
        this.xData = xData;
        this.openData = openData;
        this.highData = highData;
        this.lowData = lowData;
        this.closeData = closeData;
        this.volumeData = volumeData;
        this.calculateMinMax();
    }

    public OHLCSeries(String name, double[] xData, double[] yData, Series.DataType xAxisDataType) {
        super(name, xAxisDataType);
        this.xData = xData;
        this.yData = yData;
        this.ohlcSeriesRenderStyle = OHLCSeriesRenderStyle.Line;
        this.calculateMinMax();
    }

    public OHLCSeriesRenderStyle getOhlcSeriesRenderStyle() {
        return this.ohlcSeriesRenderStyle;
    }

    public OHLCSeries setOhlcSeriesRenderStyle(OHLCSeriesRenderStyle ohlcSeriesRenderStyle) {
        if (this.yData == null && ohlcSeriesRenderStyle == OHLCSeriesRenderStyle.Line) {
            throw new IllegalArgumentException("Series name >" + this.getName() + "<, yData is equal to null and cannot be set to OHLCSeriesRenderStyle.Line");
        }
        if (this.yData != null && ohlcSeriesRenderStyle != OHLCSeriesRenderStyle.Line) {
            throw new IllegalArgumentException("Series name >" + this.getName() + "<, yData is not equal to null and can only be set to OHLCSeriesRenderStyle.Line");
        }
        this.ohlcSeriesRenderStyle = ohlcSeriesRenderStyle;
        return this;
    }

    public Color getUpColor() {
        return this.upColor;
    }

    public OHLCSeries setUpColor(Color color) {
        this.upColor = color;
        return this;
    }

    public Color getDownColor() {
        return this.downColor;
    }

    public OHLCSeries setDownColor(Color color) {
        this.downColor = color;
        return this;
    }

    @Override
    public RenderableSeries.LegendRenderType getLegendRenderType() {
        return this.ohlcSeriesRenderStyle.getLegendRenderType();
    }

    void replaceData(double[] newXData, double[] newOpenData, double[] newHighData, double[] newLowData, double[] newCloseData) {
        this.replaceData(newXData, newOpenData, newHighData, newLowData, newCloseData, null);
    }

    void replaceData(double[] newXData, double[] newOpenData, double[] newHighData, double[] newLowData, double[] newCloseData, long[] newVolumeData) {
        this.xData = newXData;
        this.openData = newOpenData;
        this.highData = newHighData;
        this.lowData = newLowData;
        this.closeData = newCloseData;
        this.volumeData = newVolumeData;
        this.calculateMinMax();
    }

    void replaceData(double[] newXData, double[] newYData) {
        this.xData = newXData;
        this.yData = newYData;
        this.calculateMinMax();
    }

    private double[] findMinMax(double[] lows, double[] highs) {
        double min = Double.MAX_VALUE;
        double max = -1.7976931348623157E308;
        for (int i2 = 0; i2 < highs.length; ++i2) {
            if (!Double.isNaN(highs[i2]) && highs[i2] > max) {
                max = highs[i2];
            }
            if (Double.isNaN(lows[i2]) || !(lows[i2] < min)) continue;
            min = lows[i2];
        }
        return new double[]{min, max};
    }

    @Override
    protected void calculateMinMax() {
        double[] xMinMax = this.findMinMax(this.xData, this.xData);
        this.xMin = xMinMax[0];
        this.xMax = xMinMax[1];
        double[] yMinMax = this.yData == null ? this.findMinMax(this.lowData, this.highData) : this.findMinMax(this.yData, this.yData);
        this.yMin = yMinMax[0];
        this.yMax = yMinMax[1];
    }

    public double[] getXData() {
        return this.xData;
    }

    public double[] getOpenData() {
        return this.openData;
    }

    public double[] getHighData() {
        return this.highData;
    }

    public double[] getLowData() {
        return this.lowData;
    }

    public double[] getCloseData() {
        return this.closeData;
    }

    public long[] getVolumeData() {
        return this.volumeData;
    }

    public double[] getYData() {
        return this.yData;
    }

    public static enum OHLCSeriesRenderStyle implements RenderableSeries
    {
        Candle(RenderableSeries.LegendRenderType.Line),
        HiLo(RenderableSeries.LegendRenderType.Line),
        Line(RenderableSeries.LegendRenderType.Line);

        private final RenderableSeries.LegendRenderType legendRenderType;

        private OHLCSeriesRenderStyle(RenderableSeries.LegendRenderType legendRenderType) {
            this.legendRenderType = legendRenderType;
        }

        @Override
        public RenderableSeries.LegendRenderType getLegendRenderType() {
            return this.legendRenderType;
        }
    }
}

