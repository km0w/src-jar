/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead;

public class PDThread
implements COSObjectable {
    private final COSDictionary thread;

    public PDThread(COSDictionary t) {
        this.thread = t;
    }

    public PDThread() {
        this.thread = new COSDictionary();
        this.thread.setItem(COSName.TYPE, (COSBase)COSName.THREAD);
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.thread;
    }

    public PDDocumentInformation getThreadInfo() {
        COSDictionary info = this.thread.getCOSDictionary(COSName.I);
        return info != null ? new PDDocumentInformation(info) : null;
    }

    public void setThreadInfo(PDDocumentInformation info) {
        this.thread.setItem(COSName.I, (COSObjectable)info);
    }

    public PDThreadBead getFirstBead() {
        COSDictionary bead = this.thread.getCOSDictionary(COSName.F);
        return bead != null ? new PDThreadBead(bead) : null;
    }

    public void setFirstBead(PDThreadBead bead) {
        if (bead != null) {
            bead.setThread(this);
        }
        this.thread.setItem(COSName.F, (COSObjectable)bead);
    }
}

