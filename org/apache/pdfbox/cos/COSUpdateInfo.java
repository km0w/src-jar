/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.cos;

import org.apache.pdfbox.cos.COSIncrement;
import org.apache.pdfbox.cos.COSUpdateState;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public interface COSUpdateInfo
extends COSObjectable {
    default public boolean isNeedToBeUpdated() {
        return this.getUpdateState().isUpdated();
    }

    default public void setNeedToBeUpdated(boolean flag) {
        this.getUpdateState().update(flag);
    }

    default public COSIncrement toIncrement() {
        return this.getUpdateState().toIncrement();
    }

    public COSUpdateState getUpdateState();
}

