/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotSurface_;
import org.knowm.xchart.internal.series.Series;
import org.knowm.xchart.style.Styler;

public class PlotSurface_Pie<ST extends Styler, S extends Series>
extends PlotSurface_<ST, S> {
    private final ST styler;

    PlotSurface_Pie(Chart<ST, S> chart) {
        super(chart);
        this.styler = chart.getStyler();
    }

    @Override
    public void paint(Graphics2D g) {
        Rectangle2D bounds = this.getBounds();
        Rectangle2D.Double rect = new Rectangle2D.Double(bounds.getX(), bounds.getY(), bounds.getWidth(), bounds.getHeight());
        g.setColor(((Styler)this.styler).getPlotBackgroundColor());
        g.fill(rect);
        if (((Styler)this.styler).isPlotBorderVisible()) {
            g.setColor(((Styler)this.styler).getPlotBorderColor());
            g.draw(rect);
        }
    }
}

