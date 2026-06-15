/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.io.RandomAccessReadView;

public interface ICOSParser {
    public COSBase dereferenceCOSObject(COSObject var1) throws IOException;

    public RandomAccessReadView createRandomAccessReadView(long var1, long var3) throws IOException;
}

