/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.font.encoding;

import java.util.Map;
import org.apache.fontbox.afm.CharMetric;
import org.apache.fontbox.afm.FontMetrics;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;

public class Type1Encoding
extends Encoding {
    public static Type1Encoding fromFontBox(org.apache.fontbox.encoding.Encoding encoding) {
        Map<Integer, String> codeToName = encoding.getCodeToNameMap();
        Type1Encoding enc = new Type1Encoding();
        codeToName.forEach(enc::add);
        return enc;
    }

    public Type1Encoding() {
    }

    public Type1Encoding(FontMetrics fontMetrics) {
        for (CharMetric nextMetric : fontMetrics.getCharMetrics()) {
            this.add(nextMetric.getCharacterCode(), nextMetric.getName());
        }
    }

    @Override
    public COSBase getCOSObject() {
        return null;
    }

    @Override
    public String getEncodingName() {
        return "built-in (Type 1)";
    }
}

