/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style;

import org.knowm.xchart.OHLCSeries;
import org.knowm.xchart.style.AxesChartStyler;
import org.knowm.xchart.style.theme.Theme;

public class OHLCStyler
extends AxesChartStyler {
    private OHLCSeries.OHLCSeriesRenderStyle ohlcSeriesRenderStyle;

    public OHLCStyler() {
        this.setAllStyles();
    }

    @Override
    protected void setAllStyles() {
        super.setAllStyles();
        this.ohlcSeriesRenderStyle = OHLCSeries.OHLCSeriesRenderStyle.Candle;
    }

    public OHLCSeries.OHLCSeriesRenderStyle getDefaultSeriesRenderStyle() {
        return this.ohlcSeriesRenderStyle;
    }

    public OHLCStyler setDefaultSeriesRenderStyle(OHLCSeries.OHLCSeriesRenderStyle ohlcSeriesRenderStyle) {
        this.ohlcSeriesRenderStyle = ohlcSeriesRenderStyle;
        return this;
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
        this.setAllStyles();
    }
}

