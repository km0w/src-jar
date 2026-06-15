/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal.chartpart;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;

class Formatter_String
extends Format {
    @Override
    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
        String string = obj.toString();
        toAppendTo.append(string);
        return toAppendTo;
    }

    @Override
    public Object parseObject(String source2, ParsePosition pos) {
        return null;
    }
}

