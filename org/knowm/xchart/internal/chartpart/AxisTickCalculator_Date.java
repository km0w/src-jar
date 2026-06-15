/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.knowm.xchart.internal.Utils;
import org.knowm.xchart.internal.chartpart.Axis;
import org.knowm.xchart.internal.chartpart.AxisTickCalculator_;
import org.knowm.xchart.style.AxesChartStyler;

class AxisTickCalculator_Date
extends AxisTickCalculator_ {
    private static final long MILLIS_SCALE = TimeUnit.MILLISECONDS.toMillis(1L);
    private static final long SEC_SCALE = TimeUnit.SECONDS.toMillis(1L);
    private static final long MIN_SCALE = TimeUnit.MINUTES.toMillis(1L);
    private static final long HOUR_SCALE = TimeUnit.HOURS.toMillis(1L);
    private static final long DAY_SCALE = TimeUnit.DAYS.toMillis(1L);
    private static final long MONTH_SCALE = TimeUnit.DAYS.toMillis(1L) * 30L;
    private static final long YEAR_SCALE = TimeUnit.DAYS.toMillis(1L) * 365L;
    private static final List<TimeSpan> timeSpans = new ArrayList<TimeSpan>();

    public AxisTickCalculator_Date(Axis.Direction axisDirection, double workingSpace, double minValue, double maxValue, AxesChartStyler styler) {
        super(axisDirection, workingSpace, minValue, maxValue, styler);
        this.calculate();
    }

    @Override
    protected void calculate() {
        int gridStepInChartSpace;
        boolean skip;
        double tickSpace = this.styler.getPlotContentSize() * this.workingSpace;
        if (tickSpace < (double)this.styler.getXAxisTickMarkSpacingHint()) {
            return;
        }
        if (this.minValue > this.maxValue && this.minValue == Double.MAX_VALUE) {
            String datePattern = timeSpans.get(0).getDatePattern();
            if (this.styler.getDatePattern() != null) {
                datePattern = this.styler.getDatePattern();
            }
            SimpleDateFormat simpleDateformat = new SimpleDateFormat(datePattern, this.styler.getLocale());
            simpleDateformat.setTimeZone(this.styler.getTimezone());
            this.axisFormat = simpleDateformat;
            this.tickLabels.add(this.axisFormat.format(0.0));
            this.tickLocations.add(this.workingSpace / 2.0);
            return;
        }
        double margin = Utils.getTickStartOffset(this.workingSpace, tickSpace);
        long span = (long)Math.abs(this.maxValue - this.minValue);
        int tickSpacingHint = (this.axisDirection == Axis.Direction.X ? this.styler.getXAxisTickMarkSpacingHint() : this.styler.getYAxisTickMarkSpacingHint()) - 5;
        long gridStepHint = (long)((double)span / tickSpace * (double)tickSpacingHint);
        int index = 0;
        for (int i2 = 0; i2 < timeSpans.size() - 1; ++i2) {
            if (!((double)span < (double)(timeSpans.get(i2).getUnitAmount() * (long)timeSpans.get(i2).getMagnitude() + timeSpans.get(i2 + 1).getUnitAmount() * (long)timeSpans.get(i2 + 1).getMagnitude()) / 2.0)) continue;
            index = i2;
            break;
        }
        String datePattern = timeSpans.get(index).getDatePattern();
        for (int i3 = index - 1; i3 > 0; --i3) {
            if (gridStepHint <= timeSpans.get(i3).getUnitAmount() * (long)timeSpans.get(i3).getMagnitude()) continue;
            index = i3;
            break;
        }
        int fallbackindex = --index;
        boolean force = false;
        do {
            skip = false;
            this.tickLabels.clear();
            this.tickLocations.clear();
            double gridStep = timeSpans.get(++index).getUnitAmount() * (long)timeSpans.get(index).getMagnitude();
            gridStepInChartSpace = (int)(gridStep / (double)span * tickSpace);
            if (gridStepInChartSpace < 10 && index < timeSpans.size() - 1) {
                skip = true;
                continue;
            }
            double firstPosition = this.getFirstPosition(gridStep);
            if (this.styler.getDatePattern() != null) {
                datePattern = this.styler.getDatePattern();
            }
            SimpleDateFormat simpleDateformat = new SimpleDateFormat(datePattern, this.styler.getLocale());
            simpleDateformat.setTimeZone(this.styler.getTimezone());
            this.axisFormat = simpleDateformat;
            for (double value = firstPosition; value <= this.maxValue + 2.0 * gridStep; value += gridStep) {
                this.tickLabels.add(this.axisFormat.format(value));
                double tickLabelPosition = margin + (value - this.minValue) / (this.maxValue - this.minValue) * tickSpace;
                this.tickLocations.add(tickLabelPosition);
            }
            if (index >= timeSpans.size() - 1) {
                force = true;
                index = fallbackindex;
                continue;
            }
            if (force) break;
        } while (skip || !this.areAllTickLabelsUnique(this.tickLabels) || !this.willLabelsFitInTickSpaceHint(this.tickLabels, gridStepInChartSpace));
    }

    static {
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 1, "ss.SSS"));
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 2, "ss.SSS"));
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 5, "ss.SSS"));
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 10, "ss.SSS"));
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 50, "ss.SS"));
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 100, "ss.SS"));
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 200, "ss.SS"));
        timeSpans.add(new TimeSpan(MILLIS_SCALE, 500, "ss.SS"));
        timeSpans.add(new TimeSpan(SEC_SCALE, 1, "ss.SS"));
        timeSpans.add(new TimeSpan(SEC_SCALE, 2, "ss.S"));
        timeSpans.add(new TimeSpan(SEC_SCALE, 5, "ss.S"));
        timeSpans.add(new TimeSpan(SEC_SCALE, 10, "HH:mm:ss"));
        timeSpans.add(new TimeSpan(SEC_SCALE, 15, "HH:mm:ss"));
        timeSpans.add(new TimeSpan(SEC_SCALE, 20, "HH:mm:ss"));
        timeSpans.add(new TimeSpan(SEC_SCALE, 30, "HH:mm:ss"));
        timeSpans.add(new TimeSpan(MIN_SCALE, 1, "HH:mm:ss"));
        timeSpans.add(new TimeSpan(MIN_SCALE, 2, "HH:mm:ss"));
        timeSpans.add(new TimeSpan(MIN_SCALE, 5, "HH:mm:ss"));
        timeSpans.add(new TimeSpan(MIN_SCALE, 10, "HH:mm"));
        timeSpans.add(new TimeSpan(MIN_SCALE, 15, "HH:mm"));
        timeSpans.add(new TimeSpan(MIN_SCALE, 20, "HH:mm"));
        timeSpans.add(new TimeSpan(MIN_SCALE, 30, "HH:mm"));
        timeSpans.add(new TimeSpan(HOUR_SCALE, 1, "HH:mm"));
        timeSpans.add(new TimeSpan(HOUR_SCALE, 2, "HH:mm"));
        timeSpans.add(new TimeSpan(HOUR_SCALE, 4, "HH:mm"));
        timeSpans.add(new TimeSpan(HOUR_SCALE, 8, "HH:mm"));
        timeSpans.add(new TimeSpan(HOUR_SCALE, 12, "HH:mm"));
        timeSpans.add(new TimeSpan(DAY_SCALE, 1, "EEE HH:mm"));
        timeSpans.add(new TimeSpan(DAY_SCALE, 2, "EEE HH:mm"));
        timeSpans.add(new TimeSpan(DAY_SCALE, 3, "EEE HH:mm"));
        timeSpans.add(new TimeSpan(DAY_SCALE, 5, "MM-dd"));
        timeSpans.add(new TimeSpan(DAY_SCALE, 10, "MM-dd"));
        timeSpans.add(new TimeSpan(DAY_SCALE, 15, "MM-dd"));
        timeSpans.add(new TimeSpan(MONTH_SCALE, 1, "MM-dd"));
        timeSpans.add(new TimeSpan(MONTH_SCALE, 2, "MM-dd"));
        timeSpans.add(new TimeSpan(MONTH_SCALE, 3, "MM-dd"));
        timeSpans.add(new TimeSpan(MONTH_SCALE, 4, "MM-dd"));
        timeSpans.add(new TimeSpan(MONTH_SCALE, 6, "yyyy-MM"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 1, "yyyy-MM"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 2, "yyyy-MM"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 5, "yyyy"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 10, "yyyy"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 20, "yyyy"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 100, "yyyy"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 500, "yyyy"));
        timeSpans.add(new TimeSpan(YEAR_SCALE, 1000, "yyyy"));
    }

    static class TimeSpan {
        private final long unitAmount;
        private final int magnitude;
        private final String datePattern;

        public TimeSpan(long unitAmount, int magnitude, String datePattern) {
            this.unitAmount = unitAmount;
            this.magnitude = magnitude;
            this.datePattern = datePattern;
        }

        public long getUnitAmount() {
            return this.unitAmount;
        }

        public int getMagnitude() {
            return this.magnitude;
        }

        public String getDatePattern() {
            return this.datePattern;
        }

        public String toString() {
            return "TimeSpan [unitAmount=" + this.unitAmount + ", magnitude=" + this.magnitude + ", datePattern=" + this.datePattern + "]";
        }
    }
}

