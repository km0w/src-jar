/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import org.knowm.xchart.DialChart;
import org.knowm.xchart.internal.ChartBuilder;

public class DialChartBuilder
extends ChartBuilder<DialChartBuilder, DialChart> {
    @Override
    public DialChart build() {
        return new DialChart(this);
    }
}

