/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotSurface_AxesChart;
import org.knowm.xchart.internal.chartpart.Plot_;
import org.knowm.xchart.internal.series.Series;
import org.knowm.xchart.style.AxesChartStyler;

public class Plot_AxesChart<ST extends AxesChartStyler, S extends Series>
extends Plot_<ST, S> {
    Plot_AxesChart(Chart<ST, S> chart) {
        super(chart);
        this.plotSurface = new PlotSurface_AxesChart<ST, S>(chart);
    }

    @Override
    public void paint(Graphics2D g) {
        Rectangle2D.Double yAxisBounds = this.chart.getAxisPair().getLeftYAxisBounds();
        Rectangle2D xAxisBounds = this.chart.getXAxis().getBounds();
        double xOffset = xAxisBounds.getX();
        double yOffset = ((RectangularShape)yAxisBounds).getY();
        double width = xAxisBounds.getWidth();
        double height = ((RectangularShape)yAxisBounds).getHeight();
        this.bounds = new Rectangle2D.Double(xOffset, yOffset, width, height);
        super.paint(g);
    }
}

