/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.converter;

import org.junit.jupiter.params.converter.StringToObjectConverter;

class StringToEnumConverter
implements StringToObjectConverter {
    StringToEnumConverter() {
    }

    @Override
    public boolean canConvert(Class<?> targetType) {
        return targetType.isEnum();
    }

    public Object convert(String source2, Class targetType) throws Exception {
        return Enum.valueOf(targetType, source2);
    }
}

