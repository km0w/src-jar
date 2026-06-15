/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style.theme;

import java.awt.BasicStroke;
import java.awt.Color;
import org.knowm.xchart.style.colors.ChartColor;
import org.knowm.xchart.style.colors.XChartSeriesColors;
import org.knowm.xchart.style.lines.XChartSeriesLines;
import org.knowm.xchart.style.markers.Marker;
import org.knowm.xchart.style.markers.XChartSeriesMarkers;
import org.knowm.xchart.style.theme.AbstractBaseTheme;

public class XChartTheme
extends AbstractBaseTheme {
    @Override
    public Color getChartBackgroundColor() {
        return ChartColor.GREY.getColor();
    }

    @Override
    public Color[] getSeriesColors() {
        return new XChartSeriesColors().getSeriesColors();
    }

    @Override
    public Marker[] getSeriesMarkers() {
        return new XChartSeriesMarkers().getSeriesMarkers();
    }

    @Override
    public BasicStroke[] getSeriesLines() {
        return new XChartSeriesLines().getSeriesLines();
    }

    @Override
    public boolean isChartTitleBoxVisible() {
        return false;
    }

    @Override
    public Color getChartTitleBoxBackgroundColor() {
        return ChartColor.GREY.getColor();
    }

    @Override
    public Color getChartTitleBoxBorderColor() {
        return ChartColor.GREY.getColor();
    }

    @Override
    public boolean isPlotTicksMarksVisible() {
        return false;
    }
}

