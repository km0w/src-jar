/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.converter;

import org.junit.jupiter.params.converter.StringToObjectConverter;
import org.junit.platform.commons.util.Preconditions;

class StringToCharacterConverter
implements StringToObjectConverter {
    StringToCharacterConverter() {
    }

    @Override
    public boolean canConvert(Class<?> targetType) {
        return targetType == Character.class;
    }

    @Override
    public Object convert(String source2, Class<?> targetType) {
        Preconditions.condition(source2.length() == 1, () -> "String must have length of 1: " + source2);
        return Character.valueOf(source2.charAt(0));
    }
}

