/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import org.knowm.xchart.RadarChart;
import org.knowm.xchart.internal.ChartBuilder;

public class RadarChartBuilder
extends ChartBuilder<RadarChartBuilder, RadarChart> {
    @Override
    public RadarChart build() {
        return new RadarChart(this);
    }
}

