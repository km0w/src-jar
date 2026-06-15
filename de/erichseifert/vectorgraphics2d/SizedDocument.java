/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d;

import de.erichseifert.vectorgraphics2d.Document;
import de.erichseifert.vectorgraphics2d.util.PageSize;

public abstract class SizedDocument
implements Document {
    private final PageSize a;
    private final boolean b;

    public SizedDocument(PageSize pageSize, boolean bl) {
        this.a = pageSize;
        this.b = bl;
    }

    public PageSize getPageSize() {
        return this.a;
    }

    @Override
    public boolean isCompressed() {
        return this.b;
    }
}

