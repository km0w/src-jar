/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;
import java.util.HashMap;
import java.util.Map;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.ChartPart;
import org.knowm.xchart.internal.series.AxesChartSeries;
import org.knowm.xchart.style.AxesChartStyler;
import org.knowm.xchart.style.Styler;

public class AxisTickLabels<ST extends AxesChartStyler, S extends AxesChartSeries>
implements ChartPart {
    private final Chart<ST, S> chart;
    private final Axis.Direction direction;
    private final Axis yAxis;
    private Rectangle2D bounds;

    AxisTickLabels(Chart<ST, S> chart, Axis.Direction direction, Axis yAxis) {
        this.chart = chart;
        this.direction = direction;
        this.yAxis = yAxis;
    }

    @Override
    public void paint(Graphics2D g) {
        AxesChartStyler styler = (AxesChartStyler)this.chart.getStyler();
        g.setFont(styler.getAxisTickLabelsFont());
        if (this.direction == Axis.Direction.Y && styler.isYAxisTicksVisible()) {
            double xOffset;
            boolean onRight;
            g.setColor(styler.getYAxisGroupTickLabelsColorMap(this.yAxis.getYIndex()));
            boolean bl = onRight = styler.getYAxisGroupPosistion(this.yAxis.getYIndex()) == Styler.YAxisPosition.Right;
            if (onRight) {
                xOffset = this.yAxis.getBounds().getX() + (double)(styler.isYAxisTicksVisible() ? styler.getAxisTickMarkLength() + styler.getAxisTickPadding() : 0);
            } else {
                double xWidth = this.yAxis.getAxisTitle().getBounds().getWidth();
                xOffset = this.yAxis.getAxisTitle().getBounds().getX() + xWidth;
            }
            double yOffset = this.yAxis.getBounds().getY();
            double height = this.yAxis.getBounds().getHeight();
            double maxTickLabelWidth = 0.0;
            HashMap<Double, TextLayout> axisLabelTextLayouts = new HashMap<Double, TextLayout>();
            for (int i2 = 0; i2 < this.yAxis.getAxisTickCalculator().getTickLabels().size(); ++i2) {
                String tickLabel = this.yAxis.getAxisTickCalculator().getTickLabels().get(i2);
                double tickLocation = this.yAxis.getAxisTickCalculator().getTickLocations().get(i2);
                double flippedTickLocation = yOffset + height - tickLocation;
                if (tickLabel == null || !(flippedTickLocation > yOffset) || !(flippedTickLocation < yOffset + height)) continue;
                FontRenderContext frc = g.getFontRenderContext();
                TextLayout axisLabelTextLayout = new TextLayout(tickLabel, styler.getAxisTickLabelsFont(), frc);
                Rectangle2D tickLabelBounds = axisLabelTextLayout.getBounds();
                double boundWidth = tickLabelBounds.getWidth();
                if (boundWidth > maxTickLabelWidth) {
                    maxTickLabelWidth = boundWidth;
                }
                axisLabelTextLayouts.put(tickLocation, axisLabelTextLayout);
            }
            for (Map.Entry tick : axisLabelTextLayouts.entrySet()) {
                double xPos;
                Double tickLocation = (Double)tick.getKey();
                TextLayout axisLabelTextLayout = (TextLayout)tick.getValue();
                Shape shape = axisLabelTextLayout.getOutline(null);
                Rectangle tickLabelBounds = shape.getBounds();
                double flippedTickLocation = yOffset + height - tickLocation;
                AffineTransform orig = g.getTransform();
                AffineTransform at = new AffineTransform();
                double boundWidth = ((RectangularShape)tickLabelBounds).getWidth();
                switch (styler.getYAxisLabelAlignment()) {
                    case Right: {
                        xPos = xOffset + maxTickLabelWidth - boundWidth;
                        break;
                    }
                    case Centre: {
                        xPos = xOffset + (maxTickLabelWidth - boundWidth) / 2.0;
                        break;
                    }
                    default: {
                        xPos = xOffset;
                    }
                }
                at.translate(xPos, flippedTickLocation + ((RectangularShape)tickLabelBounds).getHeight() / 2.0);
                g.transform(at);
                g.fill(shape);
                g.setTransform(orig);
            }
            this.bounds = new Rectangle2D.Double(xOffset, yOffset, maxTickLabelWidth, height);
        } else if (this.direction == Axis.Direction.X && styler.isXAxisTicksVisible()) {
            Rectangle2D tickLabelBounds;
            Shape shape;
            AffineTransform rot;
            TextLayout textLayout;
            FontRenderContext frc;
            double shiftedTickLocation;
            double tickLocation;
            String tickLabel;
            int i3;
            g.setColor(styler.getXAxisTickLabelsColor());
            double xOffset = this.chart.getXAxis().getBounds().getX();
            double yOffset = this.chart.getXAxis().getAxisTitle().getBounds().getY();
            double width = this.chart.getXAxis().getBounds().getWidth();
            double maxTickLabelHeight = 0.0;
            int maxTickLabelY = 0;
            for (i3 = 0; i3 < this.chart.getXAxis().getAxisTickCalculator().getTickLabels().size(); ++i3) {
                tickLabel = this.chart.getXAxis().getAxisTickCalculator().getTickLabels().get(i3);
                tickLocation = this.chart.getXAxis().getAxisTickCalculator().getTickLocations().get(i3);
                shiftedTickLocation = xOffset + tickLocation;
                if (tickLabel == null || !(shiftedTickLocation > xOffset) || !(shiftedTickLocation < xOffset + width)) continue;
                frc = g.getFontRenderContext();
                textLayout = new TextLayout(tickLabel, styler.getAxisTickLabelsFont(), frc);
                rot = AffineTransform.getRotateInstance(-1.0 * Math.toRadians(styler.getXAxisLabelRotation()), 0.0, 0.0);
                shape = textLayout.getOutline(rot);
                tickLabelBounds = shape.getBounds2D();
                if (tickLabelBounds.getBounds().height <= maxTickLabelY) continue;
                maxTickLabelY = tickLabelBounds.getBounds().height;
            }
            for (i3 = 0; i3 < this.chart.getXAxis().getAxisTickCalculator().getTickLabels().size(); ++i3) {
                double xPos;
                int yAlignmentOffset;
                tickLabel = this.chart.getXAxis().getAxisTickCalculator().getTickLabels().get(i3);
                tickLocation = this.chart.getXAxis().getAxisTickCalculator().getTickLocations().get(i3);
                shiftedTickLocation = xOffset + tickLocation;
                if (tickLabel == null || !(shiftedTickLocation > xOffset) || !(shiftedTickLocation < xOffset + width)) continue;
                frc = g.getFontRenderContext();
                textLayout = new TextLayout(tickLabel, styler.getAxisTickLabelsFont(), frc);
                rot = AffineTransform.getRotateInstance(-1.0 * Math.toRadians(styler.getXAxisLabelRotation()), 0.0, 0.0);
                shape = textLayout.getOutline(rot);
                tickLabelBounds = shape.getBounds2D();
                int tickLabelY = tickLabelBounds.getBounds().height;
                switch (styler.getXAxisLabelAlignmentVertical()) {
                    case Right: {
                        yAlignmentOffset = maxTickLabelY - tickLabelY;
                        break;
                    }
                    case Centre: {
                        yAlignmentOffset = (maxTickLabelY - tickLabelY) / 2;
                        break;
                    }
                    default: {
                        yAlignmentOffset = 0;
                    }
                }
                AffineTransform orig = g.getTransform();
                AffineTransform at = new AffineTransform();
                switch (styler.getXAxisLabelAlignment()) {
                    case Left: {
                        xPos = shiftedTickLocation;
                        break;
                    }
                    case Right: {
                        xPos = shiftedTickLocation - tickLabelBounds.getWidth();
                        break;
                    }
                    default: {
                        xPos = shiftedTickLocation - tickLabelBounds.getWidth() / 2.0;
                    }
                }
                double shiftX = -1.0 * tickLabelBounds.getX() * Math.sin(Math.toRadians(styler.getXAxisLabelRotation()));
                double shiftY = -1.0 * (tickLabelBounds.getY() + tickLabelBounds.getHeight() + (double)yAlignmentOffset);
                at.translate(xPos + shiftX, yOffset + shiftY);
                if (xPos > 0.0 && xPos + tickLabelBounds.getWidth() < (double)this.chart.getWidth()) {
                    g.transform(at);
                    g.fill(shape);
                    g.setTransform(orig);
                }
                if (!(tickLabelBounds.getHeight() > maxTickLabelHeight)) continue;
                maxTickLabelHeight = tickLabelBounds.getHeight();
            }
            this.bounds = new Rectangle2D.Double(xOffset, yOffset - maxTickLabelHeight, width, maxTickLabelHeight);
        } else {
            this.bounds = new Rectangle2D.Double();
        }
    }

    @Override
    public Rectangle2D getBounds() {
        return this.bounds;
    }
}

