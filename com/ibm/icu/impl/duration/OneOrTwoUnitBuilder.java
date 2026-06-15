/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.impl.duration;

import com.ibm.icu.impl.duration.BasicPeriodBuilderFactory;
import com.ibm.icu.impl.duration.Period;
import com.ibm.icu.impl.duration.PeriodBuilder;
import com.ibm.icu.impl.duration.PeriodBuilderImpl;
import com.ibm.icu.impl.duration.TimeUnit;

class OneOrTwoUnitBuilder
extends PeriodBuilderImpl {
    OneOrTwoUnitBuilder(BasicPeriodBuilderFactory.Settings settings2) {
        super(settings2);
    }

    public static OneOrTwoUnitBuilder get(BasicPeriodBuilderFactory.Settings settings2) {
        if (settings2 == null) {
            return null;
        }
        return new OneOrTwoUnitBuilder(settings2);
    }

    protected PeriodBuilder withSettings(BasicPeriodBuilderFactory.Settings settingsToUse) {
        return OneOrTwoUnitBuilder.get(settingsToUse);
    }

    protected Period handleCreate(long duration, long referenceDate, boolean inPast) {
        Period period = null;
        short uset = this.settings.effectiveSet();
        for (int i2 = 0; i2 < TimeUnit.units.length; ++i2) {
            TimeUnit unit;
            long unitDuration;
            if (0 == (uset & 1 << i2) || duration < (unitDuration = this.approximateDurationOf(unit = TimeUnit.units[i2])) && period == null) continue;
            double count2 = (double)duration / (double)unitDuration;
            if (period == null) {
                if (count2 >= 2.0) {
                    period = Period.at((float)count2, unit);
                    break;
                }
                period = Period.at(1.0f, unit).inPast(inPast);
                duration -= unitDuration;
                continue;
            }
            if (!(count2 >= 1.0)) break;
            period = period.and((float)count2, unit);
            break;
        }
        return period;
    }
}

