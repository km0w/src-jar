/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.pdf;

import de.erichseifert.vectorgraphics2d.pdf.PDFObject;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.zip.DeflaterOutputStream;

final class Stream
extends OutputStream
implements PDFObject {
    private final ByteArrayOutputStream a = new ByteArrayOutputStream();
    private final List<Filter> b;
    private OutputStream c;
    private boolean d;

    public Stream(Filter ... filterArray) {
        this.b = new ArrayList<Filter>(filterArray.length);
        this.b.addAll(Arrays.asList(filterArray));
        this.c = this.a;
        for (Filter filter2 : filterArray) {
            if (filter2 != Filter.FLATE) continue;
            this.c = new DeflaterOutputStream(this.c);
        }
    }

    @Override
    public final void write(int n) throws IOException {
        Stream stream = this;
        if (stream.d) {
            throw new IOException("Unable to write to closed stream.");
        }
        try {
            this.c.write(n);
            return;
        }
        catch (IOException iOException) {
            throw new RuntimeException("Unable to write to the output stream", iOException);
        }
    }

    @Override
    public final void write(byte[] byArray) throws IOException {
        Stream stream = this;
        if (stream.d) {
            throw new IOException("Unable to write to closed stream.");
        }
        try {
            this.c.write(byArray);
            return;
        }
        catch (IOException iOException) {
            throw new RuntimeException("Unable to write to the output stream", iOException);
        }
    }

    public final int a() {
        Stream stream = this;
        if (!stream.d) {
            throw new IllegalStateException("Unable to determine the length of an open Stream. Close the stream first.");
        }
        return this.a.size();
    }

    public final byte[] b() {
        Stream stream = this;
        if (!stream.d) {
            throw new IllegalStateException("Unable to retrieve the content of an open Stream. Close the stream first.");
        }
        return this.a.toByteArray();
    }

    @Override
    public final void close() {
        this.d = true;
        try {
            this.c.close();
            return;
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public final List<Filter> c() {
        return Collections.unmodifiableList(this.b);
    }

    /*
     * Exception performing whole class analysis.
     */
    public static final class Filter
    extends Enum<Filter> {
    }
}

