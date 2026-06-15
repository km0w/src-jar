/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import org.knowm.xchart.PieSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_Pie;
import org.knowm.xchart.internal.chartpart.PlotSurface_Pie;
import org.knowm.xchart.internal.chartpart.Plot_Circular;
import org.knowm.xchart.style.PieStyler;

public class Plot_Pie<ST extends PieStyler, S extends PieSeries>
extends Plot_Circular<ST, S> {
    public Plot_Pie(Chart<ST, S> chart) {
        super(chart);
    }

    @Override
    protected void initContentAndSurface(Chart<ST, S> chart) {
        this.plotContent = new PlotContent_Pie<ST, S>(chart);
        this.plotSurface = new PlotSurface_Pie<ST, S>(chart);
    }
}

