/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Map;
import org.knowm.xchart.RadarChart;
import org.knowm.xchart.RadarSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_;
import org.knowm.xchart.style.RadarStyler;

public class PlotContent_Radar<ST extends RadarStyler, S extends RadarSeries>
extends PlotContent_<ST, S> {
    private final RadarStyler styler;
    private static final NumberFormat df = DecimalFormat.getPercentInstance();

    PlotContent_Radar(Chart<ST, S> chart) {
        super(chart);
        this.styler = (RadarStyler)chart.getStyler();
    }

    @Override
    public void doPaint(Graphics2D g) {
        int i2;
        double radarHeight;
        double radarWidth;
        double boundsWidth = this.getBounds().getWidth();
        double boundsHeight = this.getBounds().getHeight();
        if (this.styler.isCircular()) {
            radarHeight = radarWidth = Math.min(boundsWidth, boundsHeight) * this.styler.getPlotContentSize() - (double)(2 * this.styler.getRadiiTitlePadding());
        } else {
            radarWidth = boundsWidth * this.styler.getPlotContentSize() - (double)(2 * this.styler.getRadiiTitlePadding());
            radarHeight = boundsHeight * this.styler.getPlotContentSize() - (double)(2 * this.styler.getRadiiTitlePadding());
        }
        double radarStartX = this.getBounds().getX() + boundsWidth / 2.0 - radarWidth / 2.0;
        double radarStartY = this.getBounds().getY() + boundsHeight / 2.0 - radarHeight / 2.0;
        double radarRadiusX = radarWidth / 2.0;
        double radarRadiusY = radarHeight / 2.0;
        double radarCenterX = radarStartX + radarWidth / 2.0;
        double radarCenterY = radarStartY + radarHeight / 2.0;
        String[] radiiLabels = ((RadarChart)this.chart).getRadiiLabels();
        double radiiAngle = 360.0 / (double)radiiLabels.length;
        int numRadiiLabels = radiiLabels.length;
        double[] cosArr = new double[numRadiiLabels];
        double[] sinArr = new double[numRadiiLabels];
        double startAngle = this.styler.getStartAngleInDegrees() + 90.0;
        for (i2 = 0; i2 < numRadiiLabels; ++i2) {
            double radians = Math.toRadians(startAngle);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            cosArr[i2] = cos;
            sinArr[i2] = sin;
            startAngle += radiiAngle;
        }
        startAngle = this.styler.getStartAngleInDegrees() + 90.0;
        for (i2 = 0; i2 < numRadiiLabels; ++i2) {
            double cos = cosArr[i2];
            double sin = sinArr[i2];
            if (this.styler.isRadiiTicksMarksVisible()) {
                double xOffset = radarCenterX + cos * radarRadiusX;
                double yOffset = radarCenterY - sin * radarRadiusY;
                Line2D.Double line = new Line2D.Double(radarCenterX, radarCenterY, xOffset, yOffset);
                g.setColor(this.styler.getRadiiTickMarksColor());
                g.setStroke(this.styler.getRadiiTickMarksStroke());
                g.draw(line);
            }
            if (this.styler.isRadiiTitleVisible()) {
                String radiiLabel = radiiLabels[i2];
                TextLayout textLayout = new TextLayout(radiiLabel, this.styler.getRadiiTitleFont(), new FontRenderContext(null, true, false));
                Shape shape = textLayout.getOutline(null);
                Rectangle2D labelBounds = shape.getBounds2D();
                double labelWidth = labelBounds.getWidth();
                double labelHeight = labelBounds.getHeight();
                double xOffset = radarCenterX + cos * radarRadiusX;
                double yOffset = radarCenterY - sin * radarRadiusY;
                xOffset = xOffset - Math.sin(Math.toRadians(startAngle - 90.0)) * (labelWidth / 1.5 + (double)this.styler.getRadiiTitlePadding()) - labelWidth / 2.0;
                yOffset = yOffset - (Math.cos(Math.toRadians(startAngle - 90.0)) - 1.0) * labelHeight / 2.0 - Math.cos(Math.toRadians(startAngle - 90.0)) * 1.4 * (double)this.styler.getRadiiTitlePadding();
                g.setColor(this.styler.getChartFontColor());
                g.setFont(this.styler.getBaseFont());
                AffineTransform orig = g.getTransform();
                AffineTransform at = new AffineTransform();
                at.translate(xOffset, yOffset);
                g.transform(at);
                g.fill(shape);
                g.setTransform(orig);
            }
            startAngle += radiiAngle;
        }
        int markCount = this.styler.getRadiiTickMarksCount();
        if (markCount > 0 && this.styler.isRadiiTicksMarksVisible()) {
            g.setColor(this.styler.getRadiiTickMarksColor());
            g.setStroke(this.styler.getRadiiTickMarksStroke());
            if (this.styler.getRadarRenderStyle() == RadarStyler.RadarRenderStyle.Circle) {
                Ellipse2D.Double markShape = new Ellipse2D.Double(0.0, 0.0, 0.0, 0.0);
                double winc = radarRadiusX / (double)markCount;
                double hinc = radarRadiusY / (double)markCount;
                double newXd = radarRadiusX;
                double newYd = radarRadiusY;
                for (int i3 = 0; i3 < markCount; ++i3) {
                    markShape.width = newXd * 2.0;
                    markShape.height = newYd * 2.0;
                    markShape.x = radarCenterX - newXd;
                    markShape.y = radarCenterY - newYd;
                    if (i3 == 0) {
                        g.setColor(this.styler.getRadiiTickMarksColor().darker());
                    } else {
                        g.setColor(this.styler.getRadiiTickMarksColor());
                    }
                    g.draw(markShape);
                    newXd -= winc;
                    newYd -= hinc;
                }
            } else if (this.styler.getRadarRenderStyle() == RadarStyler.RadarRenderStyle.Polygon) {
                double winc = radarRadiusX / (double)markCount;
                double hinc = radarRadiusY / (double)markCount;
                for (int markerInd = 0; markerInd < markCount; ++markerInd) {
                    Path2D.Double path = new Path2D.Double();
                    for (int varInd = 0; varInd < numRadiiLabels; ++varInd) {
                        double cos = cosArr[varInd];
                        double sin = sinArr[varInd];
                        double xOffset = radarCenterX + cos * (radarRadiusX - (double)markerInd * winc);
                        double yOffset = radarCenterY - sin * (radarRadiusY - (double)markerInd * hinc);
                        if (varInd == 0) {
                            path.moveTo(xOffset, yOffset);
                            continue;
                        }
                        path.lineTo(xOffset, yOffset);
                    }
                    path.closePath();
                    if (markerInd == 0) {
                        g.setColor(this.styler.getRadiiTickMarksColor().darker());
                    } else {
                        g.setColor(this.styler.getRadiiTickMarksColor());
                    }
                    g.draw(path);
                }
            }
        }
        NumberFormat decimalFormat = this.styler.getDecimalPattern() == null ? df : new DecimalFormat(this.styler.getDecimalPattern());
        Map map2 = this.chart.getSeriesMap();
        for (RadarSeries series : map2.values()) {
            if (!series.isEnabled()) continue;
            double[] values2 = series.getValues();
            String[] tooltipOverrides = series.getTooltipOverrides();
            g.setColor(series.getFillColor());
            Path2D.Double path = new Path2D.Double();
            for (int i4 = 0; i4 < numRadiiLabels; ++i4) {
                double cos = cosArr[i4];
                double sin = sinArr[i4];
                double value = values2[i4];
                double xOffset = radarCenterX + cos * (radarRadiusX * value);
                double yOffset = radarCenterY - sin * (radarRadiusY * value);
                if (i4 == 0) {
                    path.moveTo(xOffset, yOffset);
                } else {
                    path.lineTo(xOffset, yOffset);
                }
                if (series.getMarker() != null) {
                    g.setColor(series.getMarkerColor());
                    series.getMarker().paint(g, xOffset, yOffset, this.styler.getMarkerSize());
                }
                if (!((RadarStyler)this.chart.getStyler()).isToolTipsEnabled()) continue;
                String label = null;
                if (tooltipOverrides != null) {
                    label = tooltipOverrides[i4];
                }
                if (label == null) {
                    String ystr = decimalFormat.format(value);
                    label = series.getName() + " (" + radiiLabels[i4] + ": " + ystr + ")";
                }
                this.toolTips.addData(xOffset, yOffset, label);
            }
            path.closePath();
            g.setStroke(series.getLineStyle());
            g.setColor(series.getLineColor());
            g.draw(path);
            if (!this.styler.isSeriesFilled()) continue;
            g.setColor(series.getFillColor());
            g.fill(path);
        }
    }
}

