/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.conversions;

import java.math.BigDecimal;
import org.junit.jupiter.params.shadow.com.univocity.parsers.conversions.ObjectConversion;

public class BigDecimalConversion
extends ObjectConversion<BigDecimal> {
    public BigDecimalConversion() {
    }

    public BigDecimalConversion(BigDecimal valueIfStringIsNull, String valueIfObjectIsNull) {
        super(valueIfStringIsNull, valueIfObjectIsNull);
    }

    @Override
    protected BigDecimal fromString(String input) {
        return new BigDecimal(input);
    }
}

