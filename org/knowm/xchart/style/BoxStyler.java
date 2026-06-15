/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style;

import org.knowm.xchart.style.AxesChartStyler;
import org.knowm.xchart.style.theme.Theme;

public class BoxStyler
extends AxesChartStyler {
    private BoxplotCalCulationMethod boxplotCalCulationMethod;

    public BoxStyler() {
        this.setAllStyles();
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
        super.setAllStyles();
        this.boxplotCalCulationMethod = BoxplotCalCulationMethod.N_LESS_1_PLUS_1;
    }

    public BoxplotCalCulationMethod getBoxplotCalCulationMethod() {
        return this.boxplotCalCulationMethod;
    }

    public BoxStyler setBoxplotCalCulationMethod(BoxplotCalCulationMethod boxplotCalCulationMethod) {
        this.boxplotCalCulationMethod = boxplotCalCulationMethod;
        return this;
    }

    public static enum BoxplotCalCulationMethod {
        N_PLUS_1,
        N_LESS_1,
        NP,
        N_LESS_1_PLUS_1;

    }
}

