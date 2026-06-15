/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style.theme;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import org.knowm.xchart.style.PieStyler;
import org.knowm.xchart.style.colors.ChartColor;
import org.knowm.xchart.style.colors.MatlabSeriesColors;
import org.knowm.xchart.style.lines.MatlabSeriesLines;
import org.knowm.xchart.style.markers.Marker;
import org.knowm.xchart.style.markers.MatlabSeriesMarkers;
import org.knowm.xchart.style.theme.AbstractBaseTheme;

public class MatlabTheme
extends AbstractBaseTheme {
    @Override
    public Marker[] getSeriesMarkers() {
        return new MatlabSeriesMarkers().getSeriesMarkers();
    }

    @Override
    public BasicStroke[] getSeriesLines() {
        return new MatlabSeriesLines().getSeriesLines();
    }

    @Override
    public Color[] getSeriesColors() {
        return new MatlabSeriesColors().getSeriesColors();
    }

    @Override
    public boolean isChartTitleBoxVisible() {
        return false;
    }

    @Override
    public Color getLegendBorderColor() {
        return ChartColor.BLACK.getColor();
    }

    @Override
    public Font getAxisTitleFont() {
        return this.getBaseFont().deriveFont(12.0f);
    }

    @Override
    public int getAxisTickMarkLength() {
        return 5;
    }

    @Override
    public Color getAxisTickMarksColor() {
        return ChartColor.BLACK.getColor();
    }

    @Override
    public BasicStroke getAxisTickMarksStroke() {
        return new BasicStroke(0.5f);
    }

    @Override
    public boolean isAxisTicksLineVisible() {
        return false;
    }

    @Override
    public boolean isAxisTicksMarksVisible() {
        return false;
    }

    @Override
    public Color getPlotBorderColor() {
        return ChartColor.BLACK.getColor();
    }

    @Override
    public Color getPlotGridLinesColor() {
        return ChartColor.BLACK.getColor();
    }

    @Override
    public BasicStroke getPlotGridLinesStroke() {
        return new BasicStroke(0.5f, 0, 1, 10.0f, new float[]{1.0f, 3.0f}, 0.0f);
    }

    @Override
    public int getPlotMargin() {
        return 3;
    }

    @Override
    public Color getToolTipBackgroundColor() {
        return new Color(255, 255, 220);
    }

    @Override
    public Color getToolTipBorderColor() {
        return ChartColor.BLACK.getColor();
    }

    @Override
    public Color getToolTipHighlightColor() {
        return ChartColor.BLACK.getColor();
    }

    @Override
    public PieStyler.LabelType getLabelType() {
        return PieStyler.LabelType.Name;
    }
}

