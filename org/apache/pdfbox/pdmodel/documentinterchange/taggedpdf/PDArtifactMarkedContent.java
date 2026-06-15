/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;

public class PDArtifactMarkedContent
extends PDMarkedContent {
    public PDArtifactMarkedContent(COSDictionary properties) {
        super(COSName.ARTIFACT, properties);
    }

    public String getType() {
        return this.getProperties().getNameAsString(COSName.TYPE);
    }

    public PDRectangle getBBox() {
        COSArray a2 = this.getProperties().getCOSArray(COSName.BBOX);
        return a2 != null ? new PDRectangle(a2) : null;
    }

    public boolean isTopAttached() {
        return this.isAttached("Top");
    }

    public boolean isBottomAttached() {
        return this.isAttached("Bottom");
    }

    public boolean isLeftAttached() {
        return this.isAttached("Left");
    }

    public boolean isRightAttached() {
        return this.isAttached("Right");
    }

    public String getSubtype() {
        return this.getProperties().getNameAsString(COSName.SUBTYPE);
    }

    private boolean isAttached(String edge) {
        COSArray a2 = this.getProperties().getCOSArray(COSName.ATTACHED);
        if (a2 != null) {
            for (int i2 = 0; i2 < a2.size(); ++i2) {
                if (!edge.equals(a2.getName(i2))) continue;
                return true;
            }
        }
        return false;
    }
}

