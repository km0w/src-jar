/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;

public class PDDocumentCatalogAdditionalActions
implements COSObjectable {
    private final COSDictionary actions;

    public PDDocumentCatalogAdditionalActions() {
        this.actions = new COSDictionary();
    }

    public PDDocumentCatalogAdditionalActions(COSDictionary a2) {
        this.actions = a2;
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.actions;
    }

    public PDAction getWC() {
        COSDictionary wc = this.actions.getCOSDictionary(COSName.WC);
        return wc != null ? PDActionFactory.createAction(wc) : null;
    }

    public void setWC(PDAction wc) {
        this.actions.setItem(COSName.WC, (COSObjectable)wc);
    }

    public PDAction getWS() {
        COSDictionary ws = this.actions.getCOSDictionary(COSName.WS);
        return ws != null ? PDActionFactory.createAction(ws) : null;
    }

    public void setWS(PDAction ws) {
        this.actions.setItem(COSName.WS, (COSObjectable)ws);
    }

    public PDAction getDS() {
        COSDictionary ds = this.actions.getCOSDictionary(COSName.DS);
        return ds != null ? PDActionFactory.createAction(ds) : null;
    }

    public void setDS(PDAction ds) {
        this.actions.setItem(COSName.DS, (COSObjectable)ds);
    }

    public PDAction getWP() {
        COSDictionary wp = this.actions.getCOSDictionary(COSName.WP);
        return wp != null ? PDActionFactory.createAction(wp) : null;
    }

    public void setWP(PDAction wp) {
        this.actions.setItem(COSName.WP, (COSObjectable)wp);
    }

    public PDAction getDP() {
        COSDictionary dp = this.actions.getCOSDictionary(COSName.DP);
        return dp != null ? PDActionFactory.createAction(dp) : null;
    }

    public void setDP(PDAction dp) {
        this.actions.setItem(COSName.DP, (COSObjectable)dp);
    }
}

