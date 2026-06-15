/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.conversions;

import org.junit.jupiter.params.shadow.com.univocity.parsers.conversions.ObjectConversion;

public class ShortConversion
extends ObjectConversion<Short> {
    public ShortConversion() {
    }

    public ShortConversion(Short valueIfStringIsNull, String valueIfObjectIsNull) {
        super(valueIfStringIsNull, valueIfObjectIsNull);
    }

    @Override
    protected Short fromString(String input) {
        return Short.valueOf(input);
    }
}

