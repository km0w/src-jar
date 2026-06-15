/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.pdmodel.fdf.FDFNamedPageReference;

public class FDFTemplate
implements COSObjectable {
    private final COSDictionary template;

    public FDFTemplate() {
        this.template = new COSDictionary();
    }

    public FDFTemplate(COSDictionary t) {
        this.template = t;
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.template;
    }

    public FDFNamedPageReference getTemplateReference() {
        COSDictionary dict = this.template.getCOSDictionary(COSName.TREF);
        return dict != null ? new FDFNamedPageReference(dict) : null;
    }

    public void setTemplateReference(FDFNamedPageReference tRef) {
        this.template.setItem(COSName.TREF, (COSObjectable)tRef);
    }

    public List<FDFField> getFields() {
        COSArray array = this.template.getCOSArray(COSName.FIELDS);
        if (array != null) {
            ArrayList<FDFField> fields = new ArrayList<FDFField>();
            for (int i2 = 0; i2 < array.size(); ++i2) {
                fields.add(new FDFField((COSDictionary)array.getObject(i2)));
            }
            return new COSArrayList<FDFField>(fields, array);
        }
        return null;
    }

    public void setFields(List<FDFField> fields) {
        this.template.setItem(COSName.FIELDS, (COSBase)new COSArray(fields));
    }

    public boolean shouldRename() {
        return this.template.getBoolean(COSName.RENAME, false);
    }

    public void setRename(boolean value) {
        this.template.setBoolean(COSName.RENAME, value);
    }
}

