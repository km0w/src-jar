/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.converter;

interface StringToObjectConverter {
    public boolean canConvert(Class<?> var1);

    public Object convert(String var1, Class<?> var2) throws Exception;

    default public Object convert(String source2, Class<?> targetType, ClassLoader classLoader) throws Exception {
        return this.convert(source2, targetType);
    }
}

