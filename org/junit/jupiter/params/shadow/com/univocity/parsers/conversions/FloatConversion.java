/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.conversions;

import org.junit.jupiter.params.shadow.com.univocity.parsers.conversions.ObjectConversion;

public class FloatConversion
extends ObjectConversion<Float> {
    public FloatConversion() {
    }

    public FloatConversion(Float valueIfStringIsNull, String valueIfObjectIsNull) {
        super(valueIfStringIsNull, valueIfObjectIsNull);
    }

    @Override
    protected Float fromString(String input) {
        return Float.valueOf(input);
    }
}

