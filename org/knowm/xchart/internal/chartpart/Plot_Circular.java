/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.Plot_;
import org.knowm.xchart.internal.series.Series;
import org.knowm.xchart.style.Styler;

public abstract class Plot_Circular<ST extends Styler, S extends Series>
extends Plot_<ST, S> {
    public Plot_Circular(Chart<ST, S> chart) {
        super(chart);
        this.initContentAndSurface(chart);
    }

    protected abstract void initContentAndSurface(Chart<ST, S> var1);

    @Override
    public void paint(Graphics2D g) {
        double xOffset = ((Styler)this.chart.getStyler()).getChartPadding();
        double yOffset = this.chart.getChartTitle().getBounds().getHeight() + (double)((Styler)this.chart.getStyler()).getChartPadding();
        double width = (double)this.chart.getWidth() - (((Styler)this.chart.getStyler()).getLegendPosition() == Styler.LegendPosition.OutsideE ? this.chart.getLegend().getBounds().getWidth() : 0.0) - (double)(2 * ((Styler)this.chart.getStyler()).getChartPadding()) - (double)(((Styler)this.chart.getStyler()).getLegendPosition() == Styler.LegendPosition.OutsideE && ((Styler)this.chart.getStyler()).isLegendVisible() ? ((Styler)this.chart.getStyler()).getChartPadding() : 0);
        double height = (double)this.chart.getHeight() - this.chart.getChartTitle().getBounds().getHeight() - (((Styler)this.chart.getStyler()).getLegendPosition() == Styler.LegendPosition.OutsideS ? this.chart.getLegend().getBounds().getHeight() : 0.0) - (double)(2 * ((Styler)this.chart.getStyler()).getChartPadding());
        this.bounds = new Rectangle2D.Double(xOffset, yOffset, width, height);
        super.paint(g);
    }
}

