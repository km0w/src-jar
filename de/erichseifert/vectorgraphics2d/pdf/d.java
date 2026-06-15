/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.pdf;

import de.erichseifert.vectorgraphics2d.pdf.PDFObject;
import de.erichseifert.vectorgraphics2d.pdf.a;
import de.erichseifert.vectorgraphics2d.pdf.e;
import de.erichseifert.vectorgraphics2d.util.DataUtils;
import de.erichseifert.vectorgraphics2d.util.GraphicsUtils;
import java.awt.Font;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

final class d
extends a {
    private static final String[] d = new String[]{"PDF", "Text", "ImageB", "ImageC", "ImageI"};
    private final List<String> e;
    private final Map<String, e> f;
    private final Map<Font, String> g;
    private final Map<PDFObject, String> h;
    private final Map<Double, String> i;
    private final AtomicInteger j = new AtomicInteger();
    private final AtomicInteger k = new AtomicInteger();
    private final AtomicInteger l = new AtomicInteger();

    public d() {
        super(null, null, false);
        this.e = new LinkedList<String>();
        this.f = new HashMap<String, e>();
        this.g = new HashMap<Font, String>();
        this.h = new HashMap<PDFObject, String>();
        this.i = new HashMap<Double, String>();
        String[] stringArray = d;
        d d2 = this;
        d2.e.clear();
        d2.e.addAll(Arrays.asList(stringArray));
    }

    private static <T> String a(Map<T, String> map2, T t, String string, AtomicInteger atomicInteger) {
        String string2 = map2.get(t);
        if (string2 == null) {
            string2 = String.format("%s%d", string, atomicInteger.getAndIncrement());
            map2.put(t, string2);
        }
        return string2;
    }

    public final String a(Font object) {
        object = GraphicsUtils.getPhysicalFont((Font)object);
        String string = de.erichseifert.vectorgraphics2d.pdf.d.a(this.g, object, "Fnt", this.j);
        object = ((Font)object).getPSName();
        String string2 = "WinAnsiEncoding";
        object = new e(string2, (String)object);
        this.f.put(string, (e)object);
        return string;
    }

    public final String a(PDFObject pDFObject) {
        LinkedHashMap<String, PDFObject> linkedHashMap = (LinkedHashMap<String, PDFObject>)this.a.get("XObject");
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<String, PDFObject>();
            this.a.put("XObject", linkedHashMap);
        }
        String string = de.erichseifert.vectorgraphics2d.pdf.d.a(this.h, pDFObject, "Img", this.k);
        linkedHashMap.put(string, pDFObject);
        return string;
    }

    public final String a(Double d2) {
        LinkedHashMap<String, Map<String, Object>> linkedHashMap = (LinkedHashMap<String, Map<String, Object>>)this.a.get("ExtGState");
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<String, Map<String, Object>>();
            this.a.put("ExtGState", linkedHashMap);
        }
        String string = de.erichseifert.vectorgraphics2d.pdf.d.a(this.i, d2, "Trp", this.l);
        linkedHashMap.put(string, DataUtils.map(new String[]{"Type", "ca", "CA"}, new Object[]{"ExtGState", d2, d2}));
        return string;
    }

    public final List<String> a() {
        return Collections.unmodifiableList(this.e);
    }

    public final Map<String, e> b() {
        return Collections.unmodifiableMap(this.f);
    }
}

