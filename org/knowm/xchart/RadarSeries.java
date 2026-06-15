/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import java.awt.BasicStroke;
import java.awt.Color;
import org.knowm.xchart.internal.chartpart.RenderableSeries;
import org.knowm.xchart.internal.series.MarkerSeries;
import org.knowm.xchart.internal.series.Series;
import org.knowm.xchart.style.markers.Marker;

public class RadarSeries
extends MarkerSeries {
    private BasicStroke stroke;
    private Color lineColor;
    private float lineWidth;
    private Marker marker;
    private Color markerColor;
    private double[] values;
    private String[] tooltipOverrides;

    public RadarSeries(String name, double[] values2, String[] tooltipOverrides) {
        super(name, Series.DataType.Number);
        this.values = values2;
        this.tooltipOverrides = tooltipOverrides;
    }

    public double[] getValues() {
        return this.values;
    }

    public void setValues(double[] values2) {
        this.values = values2;
    }

    public String[] getTooltipOverrides() {
        return this.tooltipOverrides;
    }

    @Override
    protected void calculateMinMax() {
    }

    @Override
    public BasicStroke getLineStyle() {
        return this.stroke;
    }

    @Override
    public RadarSeries setLineStyle(BasicStroke basicStroke) {
        this.stroke = basicStroke;
        if (this.lineWidth > 0.0f) {
            this.stroke = new BasicStroke(this.lineWidth, this.stroke.getEndCap(), this.stroke.getLineJoin(), this.stroke.getMiterLimit(), this.stroke.getDashArray(), this.stroke.getDashPhase());
        }
        return this;
    }

    @Override
    public Color getLineColor() {
        return this.lineColor;
    }

    @Override
    public RadarSeries setLineColor(Color color) {
        this.lineColor = color;
        return this;
    }

    @Override
    public float getLineWidth() {
        return this.lineWidth;
    }

    @Override
    public RadarSeries setLineWidth(float lineWidth) {
        this.lineWidth = lineWidth;
        return this;
    }

    @Override
    public Marker getMarker() {
        return this.marker;
    }

    @Override
    public RadarSeries setMarker(Marker marker) {
        this.marker = marker;
        return this;
    }

    @Override
    public Color getMarkerColor() {
        return this.markerColor;
    }

    @Override
    public RadarSeries setMarkerColor(Color color) {
        this.markerColor = color;
        return this;
    }

    @Override
    public RenderableSeries.LegendRenderType getLegendRenderType() {
        return RenderableSeries.LegendRenderType.Line;
    }

    public void setTooltipOverrides(String[] tooltipOverrides) {
        this.tooltipOverrides = tooltipOverrides;
    }
}

