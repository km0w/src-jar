/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.ICOSVisitor;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class COSBase
implements COSObjectable {
    private boolean direct;
    private COSObjectKey key;

    @Override
    public COSBase getCOSObject() {
        return this;
    }

    public abstract void accept(ICOSVisitor var1) throws IOException;

    public boolean isDirect() {
        return this.direct;
    }

    public void setDirect(boolean direct) {
        this.direct = direct;
    }

    public COSObjectKey getKey() {
        return this.key;
    }

    public void setKey(COSObjectKey key) {
        this.key = key;
    }
}

