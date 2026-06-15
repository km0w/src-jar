/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;

public class PDActionMovie
extends PDAction {
    public static final String SUB_TYPE = "Movie";

    public PDActionMovie() {
        this.setSubType(SUB_TYPE);
    }

    public PDActionMovie(COSDictionary a2) {
        super(a2);
    }
}

