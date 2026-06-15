/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import org.knowm.xchart.OHLCSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_OHLC;
import org.knowm.xchart.internal.chartpart.Plot_AxesChart;
import org.knowm.xchart.style.AxesChartStyler;

public class Plot_OHLC<ST extends AxesChartStyler, S extends OHLCSeries>
extends Plot_AxesChart<ST, S> {
    public Plot_OHLC(Chart<ST, S> chart) {
        super(chart);
        this.plotContent = new PlotContent_OHLC<ST, S>(chart);
    }
}

