/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.text.Format;
import java.util.List;

public interface AxisTickCalculator {
    public List<Double> getTickLocations();

    public List<String> getTickLabels();

    public Format getAxisFormat();
}

