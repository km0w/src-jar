/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.pdf;

import de.erichseifert.vectorgraphics2d.pdf.PDFObject;

final class e
implements PDFObject {
    private final String a;
    private final String b;

    public e(String string, String string2) {
        this.a = string;
        this.b = string2;
    }

    public final String a() {
        return this.a;
    }

    public static String b() {
        return "Font";
    }

    public static String c() {
        return "TrueType";
    }

    public final String d() {
        return this.b;
    }
}

