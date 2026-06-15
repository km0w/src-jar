/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.fixed;

import java.util.LinkedHashMap;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.FixedWidthFields;

@Deprecated
public class FixedWidthFieldLengths
extends FixedWidthFields {
    public FixedWidthFieldLengths(LinkedHashMap<String, Integer> fields) {
        super(fields);
    }

    public FixedWidthFieldLengths(String[] headers2, int[] lengths) {
        super(headers2, lengths);
    }

    public FixedWidthFieldLengths(int ... fieldLengths) {
        super(fieldLengths);
    }
}

