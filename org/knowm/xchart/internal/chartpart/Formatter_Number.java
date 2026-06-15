/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.Format;
import java.text.NumberFormat;
import java.text.ParsePosition;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.style.AxesChartStyler;

class Formatter_Number
extends Format {
    private final AxesChartStyler styler;
    private final Axis.Direction axisDirection;
    private final double min;
    private final double max;
    private final NumberFormat numberFormat;
    private int yIndex;

    public Formatter_Number(AxesChartStyler styler, Axis.Direction axisDirection, double min, double max) {
        this.styler = styler;
        this.axisDirection = axisDirection;
        this.min = min;
        this.max = max;
        this.numberFormat = NumberFormat.getNumberInstance(styler.getLocale());
    }

    public Formatter_Number(AxesChartStyler styler, Axis.Direction axisDirection, double min, double max, int yIndex) {
        this.styler = styler;
        this.axisDirection = axisDirection;
        this.min = min;
        this.max = max;
        this.yIndex = yIndex;
        this.numberFormat = NumberFormat.getNumberInstance(styler.getLocale());
    }

    private String getFormatPattern(double value) {
        if (BigDecimal.valueOf(value).compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        double difference = this.max - this.min;
        int placeOfDifference = difference == 0.0 ? 0 : (int)Math.floor(Math.log(difference) / Math.log(10.0));
        int placeOfValue = value == 0.0 ? 0 : (int)Math.floor(Math.log(value) / Math.log(10.0));
        if (placeOfDifference <= 4 && placeOfDifference >= -4) {
            return this.getNormalDecimalPatternPositive(placeOfValue, placeOfDifference);
        }
        return "0.###############E0";
    }

    private String getNormalDecimalPatternPositive(int placeOfValue, int placeOfDifference) {
        int maxNumPlaces = 15;
        StringBuilder sb = new StringBuilder();
        for (int i2 = maxNumPlaces - 1; i2 >= -1 * maxNumPlaces; --i2) {
            if (i2 >= 0 && i2 < placeOfValue) {
                sb.append("0");
            } else if (i2 < 0 && i2 > placeOfValue) {
                sb.append("0");
            } else {
                sb.append("#");
            }
            if (i2 % 3 == 0 && i2 > 0) {
                sb.append(",");
            }
            if (i2 != 0) continue;
            sb.append(".");
        }
        return sb.toString();
    }

    @Override
    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
        Number number = (Number)obj;
        String decimalPattern = this.axisDirection == Axis.Direction.X && this.styler.getXAxisDecimalPattern() != null ? this.styler.getXAxisDecimalPattern() : (this.axisDirection == Axis.Direction.Y && (this.styler.getYAxisGroupDecimalPatternMap().get(this.yIndex) != null || this.styler.getYAxisDecimalPattern() != null) ? (this.styler.getYAxisGroupDecimalPatternMap().get(this.yIndex) != null ? this.styler.getYAxisGroupDecimalPatternMap().get(this.yIndex) : this.styler.getYAxisDecimalPattern()) : (this.styler.getDecimalPattern() != null ? this.styler.getDecimalPattern() : this.getFormatPattern(number.doubleValue())));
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

