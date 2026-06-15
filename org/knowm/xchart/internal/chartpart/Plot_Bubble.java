/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import org.knowm.xchart.BubbleSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_Bubble;
import org.knowm.xchart.internal.chartpart.Plot_AxesChart;
import org.knowm.xchart.style.BubbleStyler;

public class Plot_Bubble<ST extends BubbleStyler, S extends BubbleSeries>
extends Plot_AxesChart<ST, S> {
    public Plot_Bubble(Chart<ST, S> chart) {
        super(chart);
        this.plotContent = new PlotContent_Bubble<ST, S>(chart);
    }
}

