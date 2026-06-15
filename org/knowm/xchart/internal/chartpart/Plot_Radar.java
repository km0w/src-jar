/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import org.knowm.xchart.RadarSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_Radar;
import org.knowm.xchart.internal.chartpart.PlotSurface_Pie;
import org.knowm.xchart.internal.chartpart.Plot_Circular;
import org.knowm.xchart.style.RadarStyler;

public class Plot_Radar<ST extends RadarStyler, S extends RadarSeries>
extends Plot_Circular<ST, S> {
    public Plot_Radar(Chart<ST, S> chart) {
        super(chart);
    }

    @Override
    protected void initContentAndSurface(Chart<ST, S> chart) {
        this.plotContent = new PlotContent_Radar<ST, S>(chart);
        this.plotSurface = new PlotSurface_Pie<ST, S>(chart);
    }
}

