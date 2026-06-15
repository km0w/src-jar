/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;

public class PDAnnotationAdditionalActions
implements COSObjectable {
    private final COSDictionary actions;

    public PDAnnotationAdditionalActions() {
        this.actions = new COSDictionary();
    }

    public PDAnnotationAdditionalActions(COSDictionary a2) {
        this.actions = a2;
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.actions;
    }

    public PDAction getE() {
        COSDictionary e2 = this.actions.getCOSDictionary(COSName.E);
        return e2 != null ? PDActionFactory.createAction(e2) : null;
    }

    public void setE(PDAction e2) {
        this.actions.setItem(COSName.E, (COSObjectable)e2);
    }

    public PDAction getX() {
        COSDictionary x = this.actions.getCOSDictionary(COSName.X);
        return x != null ? PDActionFactory.createAction(x) : null;
    }

    public void setX(PDAction x) {
        this.actions.setItem(COSName.X, (COSObjectable)x);
    }

    public PDAction getD() {
        COSDictionary d2 = this.actions.getCOSDictionary(COSName.D);
        return d2 != null ? PDActionFactory.createAction(d2) : null;
    }

    public void setD(PDAction d2) {
        this.actions.setItem(COSName.D, (COSObjectable)d2);
    }

    public PDAction getU() {
        COSDictionary u = this.actions.getCOSDictionary(COSName.U);
        return u != null ? PDActionFactory.createAction(u) : null;
    }

    public void setU(PDAction u) {
        this.actions.setItem(COSName.U, (COSObjectable)u);
    }

    public PDAction getFo() {
        COSDictionary fo = this.actions.getCOSDictionary(COSName.FO);
        return fo != null ? PDActionFactory.createAction(fo) : null;
    }

    public void setFo(PDAction fo) {
        this.actions.setItem(COSName.FO, (COSObjectable)fo);
    }

    public PDAction getBl() {
        COSDictionary bl = this.actions.getCOSDictionary(COSName.BL);
        return bl != null ? PDActionFactory.createAction(bl) : null;
    }

    public void setBl(PDAction bl) {
        this.actions.setItem(COSName.BL, (COSObjectable)bl);
    }

    public PDAction getPO() {
        COSDictionary po = this.actions.getCOSDictionary(COSName.PO);
        return po != null ? PDActionFactory.createAction(po) : null;
    }

    public void setPO(PDAction po) {
        this.actions.setItem(COSName.PO, (COSObjectable)po);
    }

    public PDAction getPC() {
        COSDictionary pc = this.actions.getCOSDictionary(COSName.PC);
        return pc != null ? PDActionFactory.createAction(pc) : null;
    }

    public void setPC(PDAction pc) {
        this.actions.setItem(COSName.PC, (COSObjectable)pc);
    }

    public PDAction getPV() {
        COSDictionary pv = this.actions.getCOSDictionary(COSName.PV);
        return pv != null ? PDActionFactory.createAction(pv) : null;
    }

    public void setPV(PDAction pv) {
        this.actions.setItem(COSName.PV, (COSObjectable)pv);
    }

    public PDAction getPI() {
        COSDictionary pi = this.actions.getCOSDictionary(COSName.PI);
        return pi != null ? PDActionFactory.createAction(pi) : null;
    }

    public void setPI(PDAction pi) {
        this.actions.setItem(COSName.PI, (COSObjectable)pi);
    }
}

