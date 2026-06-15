/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;

public interface ICOSVisitor {
    public void visitFromArray(COSArray var1) throws IOException;

    public void visitFromBoolean(COSBoolean var1) throws IOException;

    public void visitFromDictionary(COSDictionary var1) throws IOException;

    public void visitFromDocument(COSDocument var1) throws IOException;

    public void visitFromFloat(COSFloat var1) throws IOException;

    public void visitFromInt(COSInteger var1) throws IOException;

    public void visitFromName(COSName var1) throws IOException;

    public void visitFromNull(COSNull var1) throws IOException;

    public void visitFromStream(COSStream var1) throws IOException;

    public void visitFromString(COSString var1) throws IOException;
}

