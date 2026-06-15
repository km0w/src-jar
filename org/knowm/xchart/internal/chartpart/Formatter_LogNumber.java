/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.Format;
import java.text.NumberFormat;
import java.text.ParsePosition;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.style.AxesChartStyler;

class Formatter_LogNumber
extends Format {
    private final AxesChartStyler styler;
    private final Axis.Direction axisDirection;
    private final NumberFormat numberFormat;
    private int yIndex;

    public Formatter_LogNumber(AxesChartStyler styler, Axis.Direction axisDirection) {
        this.styler = styler;
        this.axisDirection = axisDirection;
        this.numberFormat = NumberFormat.getNumberInstance(styler.getLocale());
    }

    public Formatter_LogNumber(AxesChartStyler styler, Axis.Direction axisDirection, int yIndex) {
        this.styler = styler;
        this.axisDirection = axisDirection;
        this.yIndex = yIndex;
        this.numberFormat = NumberFormat.getNumberInstance(styler.getLocale());
    }

    @Override
    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
        double number = (Double)obj;
        String decimalPattern = this.axisDirection == Axis.Direction.X && this.styler.getXAxisDecimalPattern() != null ? this.styler.getXAxisDecimalPattern() : (this.axisDirection == Axis.Direction.Y && (this.styler.getYAxisGroupDecimalPatternMap().get(this.yIndex) != null || this.styler.getYAxisDecimalPattern() != null) ? (this.styler.getYAxisGroupDecimalPatternMap().get(this.yIndex) != null ? this.styler.getYAxisGroupDecimalPatternMap().get(this.yIndex) : this.styler.getYAxisDecimalPattern()) : (this.styler.getDecimalPattern() != null ? this.styler.getDecimalPattern() : (Math.abs(number) > 1000.0 || Math.abs(number) < 0.001 ? "0E0" : "0.###")));
        DecimalFormat normalFormat = (DecimalFormat)this.numberFormat;
        normalFormat.applyPattern(decimalPattern);
        toAppendTo.append(normalFormat.format(number));
        return toAppendTo;
    }

    @Override
    public Object parseObject(String source2, ParsePosition pos) {
        return null;
    }
}

