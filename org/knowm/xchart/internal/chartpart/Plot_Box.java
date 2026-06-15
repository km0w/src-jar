/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import org.knowm.xchart.BoxSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_Box;
import org.knowm.xchart.internal.chartpart.Plot_AxesChart;
import org.knowm.xchart.style.BoxStyler;

public class Plot_Box<ST extends BoxStyler, S extends BoxSeries>
extends Plot_AxesChart<ST, S> {
    public Plot_Box(Chart<ST, S> chart) {
        super(chart);
        this.plotContent = new PlotContent_Box<ST, S>(chart);
    }
}

