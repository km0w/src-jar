/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.ChartPart;
import org.knowm.xchart.internal.series.Series;
import org.knowm.xchart.style.AxesChartStyler;
import org.knowm.xchart.style.Styler;

public class AxisTitle<ST extends AxesChartStyler, S extends Series>
implements ChartPart {
    private final Chart<ST, S> chart;
    private final Axis.Direction direction;
    private final Axis yAxis;
    private final int yIndex;
    private Rectangle2D bounds;

    AxisTitle(Chart<ST, S> chart, Axis.Direction direction, Axis yAxis, int yIndex) {
        this.chart = chart;
        this.direction = direction;
        this.yAxis = yAxis;
        this.yIndex = yIndex;
    }

    @Override
    public void paint(Graphics2D g) {
        this.bounds = new Rectangle2D.Double();
        g.setColor(((AxesChartStyler)this.chart.getStyler()).getChartFontColor());
        g.setFont(((AxesChartStyler)this.chart.getStyler()).getAxisTitleFont());
        if (this.direction == Axis.Direction.Y) {
            String yAxisTitle = this.chart.getYAxisGroupTitle(this.yIndex);
            if (yAxisTitle != null && !yAxisTitle.trim().equalsIgnoreCase("") && ((AxesChartStyler)this.chart.getStyler()).isYAxisTitleVisible()) {
                if (((AxesChartStyler)this.chart.getStyler()).getYAxisGroupTitleColor(this.yIndex) != null) {
                    g.setColor(((AxesChartStyler)this.chart.getStyler()).getYAxisGroupTitleColor(this.yIndex));
                }
                FontRenderContext frc = g.getFontRenderContext();
                TextLayout nonRotatedTextLayout = new TextLayout(yAxisTitle, ((AxesChartStyler)this.chart.getStyler()).getAxisTitleFont(), frc);
                Rectangle2D nonRotatedRectangle = nonRotatedTextLayout.getBounds();
                boolean onRight = ((AxesChartStyler)this.chart.getStyler()).getYAxisGroupPosistion(this.yAxis.getYIndex()) == Styler.YAxisPosition.Right;
                int xOffset = onRight ? (int)(this.yAxis.getAxisTick().getBounds().getX() + this.yAxis.getAxisTick().getBounds().getWidth() + nonRotatedRectangle.getHeight()) : (int)(this.yAxis.getBounds().getX() + nonRotatedRectangle.getHeight());
                int yOffset = (int)((this.yAxis.getBounds().getHeight() + nonRotatedRectangle.getWidth()) / 2.0 + this.yAxis.getBounds().getY());
                AffineTransform rot = AffineTransform.getRotateInstance(-1.5707963267948966, 0.0, 0.0);
                Shape shape = nonRotatedTextLayout.getOutline(rot);
                AffineTransform orig = g.getTransform();
                AffineTransform at = new AffineTransform();
                at.translate(xOffset, yOffset);
                g.transform(at);
                g.fill(shape);
                g.setTransform(orig);
                this.bounds = new Rectangle2D.Double((double)xOffset - nonRotatedRectangle.getHeight(), (double)yOffset - nonRotatedRectangle.getWidth(), nonRotatedRectangle.getHeight() + (double)((AxesChartStyler)this.chart.getStyler()).getAxisTitlePadding(), nonRotatedRectangle.getWidth());
            } else {
                this.bounds = new Rectangle2D.Double(this.yAxis.getBounds().getX(), this.yAxis.getBounds().getY(), 0.0, this.yAxis.getBounds().getHeight());
            }
        } else if (this.chart.getXAxisTitle() != null && !this.chart.getXAxisTitle().trim().equalsIgnoreCase("") && ((AxesChartStyler)this.chart.getStyler()).isXAxisTitleVisible()) {
            if (((AxesChartStyler)this.chart.getStyler()).getXAxisTitleColor() != null) {
                g.setColor(((AxesChartStyler)this.chart.getStyler()).getXAxisTitleColor());
            }
            FontRenderContext frc = g.getFontRenderContext();
            TextLayout textLayout = new TextLayout(this.chart.getXAxisTitle(), ((AxesChartStyler)this.chart.getStyler()).getAxisTitleFont(), frc);
            Rectangle2D rectangle = textLayout.getBounds();
            double xOffset = this.chart.getXAxis().getBounds().getX() + (this.chart.getXAxis().getBounds().getWidth() - rectangle.getWidth()) / 2.0;
            double yOffset = this.chart.getXAxis().getBounds().getY() + this.chart.getXAxis().getBounds().getHeight() - rectangle.getHeight();
            Shape shape = textLayout.getOutline(null);
            AffineTransform orig = g.getTransform();
            AffineTransform at = new AffineTransform();
            at.translate((float)xOffset, (float)(yOffset - rectangle.getY()));
            g.transform(at);
            g.fill(shape);
            g.setTransform(orig);
            this.bounds = new Rectangle2D.Double(xOffset, yOffset - (double)((AxesChartStyler)this.chart.getStyler()).getAxisTitlePadding(), rectangle.getWidth(), rectangle.getHeight() + (double)((AxesChartStyler)this.chart.getStyler()).getAxisTitlePadding());
        } else {
            this.bounds = new Rectangle2D.Double(this.chart.getXAxis().getBounds().getX(), this.chart.getXAxis().getBounds().getY() + this.chart.getXAxis().getBounds().getHeight(), this.chart.getXAxis().getBounds().getWidth(), 0.0);
        }
    }

    @Override
    public Rectangle2D getBounds() {
        return this.bounds;
    }
}

