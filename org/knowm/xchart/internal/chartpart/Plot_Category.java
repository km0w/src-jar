/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import org.knowm.xchart.CategorySeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.PlotContent_Category_Bar;
import org.knowm.xchart.internal.chartpart.Plot_AxesChart;
import org.knowm.xchart.style.CategoryStyler;

public class Plot_Category<ST extends CategoryStyler, S extends CategorySeries>
extends Plot_AxesChart<ST, S> {
    public Plot_Category(Chart<ST, S> chart) {
        super(chart);
        this.plotContent = new PlotContent_Category_Bar<ST, S>(chart);
    }
}

