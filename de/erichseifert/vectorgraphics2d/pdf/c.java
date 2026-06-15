/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.pdf;

import de.erichseifert.vectorgraphics2d.util.FlateEncodeStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

final class c
extends OutputStream {
    private final ByteArrayOutputStream a = new ByteArrayOutputStream();
    private OutputStream b = this.a;
    private boolean c = true;

    public final byte[] a() {
        return this.a.toByteArray();
    }

    @Override
    public final void write(int n) throws IOException {
        this.b.write(n);
        this.c = false;
    }

    public final boolean b() {
        return this.c;
    }

    @Override
    public final void close() throws IOException {
        super.close();
        this.b.close();
    }

    public final void a(Class<FlateEncodeStream> serializable) {
        if (!this.c) {
            throw new IllegalStateException("Cannot add filter after writing to payload.");
        }
        try {
            this.b = serializable.getConstructor(OutputStream.class).newInstance(this.b);
            return;
        }
        catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            serializable = reflectiveOperationException;
            reflectiveOperationException.printStackTrace();
            return;
        }
    }
}

