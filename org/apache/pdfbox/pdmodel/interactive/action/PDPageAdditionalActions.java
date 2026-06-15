/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;

public class PDPageAdditionalActions
implements COSObjectable {
    private final COSDictionary actions;

    public PDPageAdditionalActions() {
        this.actions = new COSDictionary();
    }

    public PDPageAdditionalActions(COSDictionary a2) {
        this.actions = a2;
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.actions;
    }

    public PDAction getO() {
        COSDictionary o = this.actions.getCOSDictionary(COSName.O);
        return o != null ? PDActionFactory.createAction(o) : null;
    }

    public void setO(PDAction o) {
        this.actions.setItem(COSName.O, (COSObjectable)o);
    }

    public PDAction getC() {
        COSDictionary c2 = this.actions.getCOSDictionary(COSName.C);
        return c2 != null ? PDActionFactory.createAction(c2) : null;
    }

    public void setC(PDAction c2) {
        this.actions.setItem(COSName.C, (COSObjectable)c2);
    }
}

