/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.impl.duration;

import com.ibm.icu.impl.duration.BasicPeriodBuilderFactory;
import com.ibm.icu.impl.duration.Period;
import com.ibm.icu.impl.duration.PeriodBuilder;
import com.ibm.icu.impl.duration.PeriodBuilderImpl;
import com.ibm.icu.impl.duration.TimeUnit;

class MultiUnitBuilder
extends PeriodBuilderImpl {
    private int nPeriods;

    MultiUnitBuilder(int nPeriods, BasicPeriodBuilderFactory.Settings settings2) {
        super(settings2);
        this.nPeriods = nPeriods;
    }

    public static MultiUnitBuilder get(int nPeriods, BasicPeriodBuilderFactory.Settings settings2) {
        if (nPeriods > 0 && settings2 != null) {
            return new MultiUnitBuilder(nPeriods, settings2);
        }
        return null;
    }

    protected PeriodBuilder withSettings(BasicPeriodBuilderFactory.Settings settingsToUse) {
        return MultiUnitBuilder.get(this.nPeriods, settingsToUse);
    }

    protected Period handleCreate(long duration, long referenceDate, boolean inPast) {
        Period period = null;
        int n = 0;
        short uset = this.settings.effectiveSet();
        for (int i2 = 0; i2 < TimeUnit.units.length; ++i2) {
            if (0 == (uset & 1 << i2)) continue;
            TimeUnit unit = TimeUnit.units[i2];
            if (n == this.nPeriods) break;
            long unitDuration = this.approximateDurationOf(unit);
            if (duration < unitDuration && n <= 0) continue;
            double count2 = (double)duration / (double)unitDuration;
            if (++n < this.nPeriods) {
                count2 = Math.floor(count2);
                duration -= (long)(count2 * (double)unitDuration);
            }
            period = period == null ? Period.at((float)count2, unit).inPast(inPast) : period.and((float)count2, unit);
        }
        return period;
    }
}

