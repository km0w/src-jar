/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.converter;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.junit.jupiter.params.converter.StringToObjectConverter;

class StringToJavaTimeConverter
implements StringToObjectConverter {
    private static final Map<Class<?>, Function<String, ?>> CONVERTERS;

    StringToJavaTimeConverter() {
    }

    @Override
    public boolean canConvert(Class<?> targetType) {
        return CONVERTERS.containsKey(targetType);
    }

    @Override
    public Object convert(String source2, Class<?> targetType) throws Exception {
        return CONVERTERS.get(targetType).apply(source2);
    }

    static {
        HashMap<Class, Function<String, Object>> converters = new HashMap<Class, Function<String, Object>>();
        converters.put(Duration.class, Duration::parse);
        converters.put(Instant.class, Instant::parse);
        converters.put(LocalDate.class, LocalDate::parse);
        converters.put(LocalDateTime.class, LocalDateTime::parse);
        converters.put(LocalTime.class, LocalTime::parse);
        converters.put(MonthDay.class, MonthDay::parse);
        converters.put(OffsetDateTime.class, OffsetDateTime::parse);
        converters.put(OffsetTime.class, OffsetTime::parse);
        converters.put(Period.class, Period::parse);
        converters.put(Year.class, Year::parse);
        converters.put(YearMonth.class, YearMonth::parse);
        converters.put(ZonedDateTime.class, ZonedDateTime::parse);
        converters.put(ZoneId.class, ZoneId::of);
        converters.put(ZoneOffset.class, ZoneOffset::of);
        CONVERTERS = Collections.unmodifiableMap(converters);
    }
}

