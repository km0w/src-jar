/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import org.knowm.xchart.HeatMapSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_HeatMap;
import org.knowm.xchart.internal.chartpart.Plot_AxesChart;
import org.knowm.xchart.style.HeatMapStyler;

public class Plot_HeatMap<ST extends HeatMapStyler, S extends HeatMapSeries>
extends Plot_AxesChart<ST, S> {
    public Plot_HeatMap(Chart<ST, S> chart) {
        super(chart);
        this.plotContent = new PlotContent_HeatMap<ST, S>(chart);
    }
}

