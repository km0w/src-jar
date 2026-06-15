/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;

public class PDFormFieldAdditionalActions
implements COSObjectable {
    private final COSDictionary actions;

    public PDFormFieldAdditionalActions() {
        this.actions = new COSDictionary();
    }

    public PDFormFieldAdditionalActions(COSDictionary a2) {
        this.actions = a2;
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.actions;
    }

    public PDAction getK() {
        COSDictionary k = this.actions.getCOSDictionary(COSName.K);
        return k != null ? PDActionFactory.createAction(k) : null;
    }

    public void setK(PDAction k) {
        this.actions.setItem(COSName.K, (COSObjectable)k);
    }

    public PDAction getF() {
        COSDictionary f = this.actions.getCOSDictionary(COSName.F);
        return f != null ? PDActionFactory.createAction(f) : null;
    }

    public void setF(PDAction f) {
        this.actions.setItem(COSName.F, (COSObjectable)f);
    }

    public PDAction getV() {
        COSDictionary v = this.actions.getCOSDictionary(COSName.V);
        return v != null ? PDActionFactory.createAction(v) : null;
    }

    public void setV(PDAction v) {
        this.actions.setItem(COSName.V, (COSObjectable)v);
    }

    public PDAction getC() {
        COSDictionary c2 = this.actions.getCOSDictionary(COSName.C);
        return c2 != null ? PDActionFactory.createAction(c2) : null;
    }

    public void setC(PDAction c2) {
        this.actions.setItem(COSName.C, (COSObjectable)c2);
    }
}

