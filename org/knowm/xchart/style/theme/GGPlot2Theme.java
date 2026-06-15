/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style.theme;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import org.knowm.xchart.style.PieStyler;
import org.knowm.xchart.style.colors.ChartColor;
import org.knowm.xchart.style.colors.GGPlot2SeriesColors;
import org.knowm.xchart.style.lines.GGPlot2SeriesLines;
import org.knowm.xchart.style.markers.GGPlot2SeriesMarkers;
import org.knowm.xchart.style.markers.Marker;
import org.knowm.xchart.style.theme.AbstractBaseTheme;

public class GGPlot2Theme
extends AbstractBaseTheme {
    @Override
    public Marker[] getSeriesMarkers() {
        return new GGPlot2SeriesMarkers().getSeriesMarkers();
    }

    @Override
    public BasicStroke[] getSeriesLines() {
        return new GGPlot2SeriesLines().getSeriesLines();
    }

    @Override
    public Color[] getSeriesColors() {
        return new GGPlot2SeriesColors().getSeriesColors();
    }

    @Override
    public Font getChartTitleFont() {
        return this.getBaseFont().deriveFont(14.0f);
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
    public Font getLegendFont() {
        return this.getBaseFont().deriveFont(14.0f);
    }

    @Override
    public Color getLegendBorderColor() {
        return ChartColor.WHITE.getColor();
    }

    @Override
    public Font getAxisTitleFont() {
        return this.getBaseFont().deriveFont(14.0f);
    }

    @Override
    public Font getAxisTickLabelsFont() {
        return this.getBaseFont().deriveFont(1).deriveFont(13.0f);
    }

    @Override
    public int getAxisTickMarkLength() {
        return 8;
    }

    @Override
    public int getAxisTickPadding() {
        return 5;
    }

    @Override
    public BasicStroke getAxisTickMarksStroke() {
        return new BasicStroke(1.5f);
    }

    @Override
    public Color getAxisTickLabelsColor() {
        return ChartColor.DARK_GREY.getColor();
    }

    @Override
    public boolean isAxisTicksLineVisible() {
        return false;
    }

    @Override
    public Color getPlotBackgroundColor() {
        return ChartColor.LIGHT_GREY.getColor();
    }

    @Override
    public Color getPlotBorderColor() {
        return ChartColor.WHITE.getColor();
    }

    @Override
    public boolean isPlotBorderVisible() {
        return false;
    }

    @Override
    public boolean isPlotTicksMarksVisible() {
        return false;
    }

    @Override
    public Color getPlotGridLinesColor() {
        return ChartColor.WHITE.getColor();
    }

    @Override
    public BasicStroke getPlotGridLinesStroke() {
        return new BasicStroke(1.0f);
    }

    @Override
    public int getPlotMargin() {
        return 0;
    }

    @Override
    public Color getToolTipBackgroundColor() {
        return ChartColor.WHITE.getColor();
    }

    @Override
    public Color getToolTipBorderColor() {
        return ChartColor.DARK_GREY.getColor();
    }

    @Override
    public Color getToolTipHighlightColor() {
        return ChartColor.LIGHT_GREY.getColor();
    }

    @Override
    public PieStyler.LabelType getLabelType() {
        return PieStyler.LabelType.NameAndPercentage;
    }

    @Override
    public double getDonutThickness() {
        return 0.25;
    }

    @Override
    public Color getErrorBarsColor() {
        return ChartColor.DARK_GREY.getColor();
    }
}

