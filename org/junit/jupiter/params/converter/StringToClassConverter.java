/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.converter;

import org.junit.jupiter.params.converter.ArgumentConversionException;
import org.junit.jupiter.params.converter.StringToObjectConverter;
import org.junit.platform.commons.util.ReflectionUtils;

class StringToClassConverter
implements StringToObjectConverter {
    StringToClassConverter() {
    }

    @Override
    public boolean canConvert(Class<?> targetType) {
        return targetType == Class.class;
    }

    @Override
    public Object convert(String source2, Class<?> targetType) throws Exception {
        throw new UnsupportedOperationException("Invoke convert(String, Class<?>, ClassLoader) instead");
    }

    @Override
    public Object convert(String className, Class<?> targetType, ClassLoader classLoader) throws Exception {
        return ReflectionUtils.tryToLoadClass(className, classLoader).getOrThrow(cause -> new ArgumentConversionException("Failed to convert String \"" + className + "\" to type java.lang.Class", (Throwable)cause));
    }
}

