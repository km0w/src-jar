/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.pdf;

import de.erichseifert.vectorgraphics2d.pdf.PDFObject;
import de.erichseifert.vectorgraphics2d.pdf.c;
import java.util.LinkedHashMap;
import java.util.Map;

class a
implements PDFObject {
    public final Map<String, Object> a = new LinkedHashMap<String, Object>();
    public final c b;
    public final boolean c;

    public a(Map<String, Object> map2, c c2, boolean bl) {
        this.b = c2;
        this.c = bl;
        if (map2 != null) {
            this.a.putAll(map2);
        }
    }
}

