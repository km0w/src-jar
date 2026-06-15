/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;

public class PDTargetDirectory
implements COSObjectable {
    private final COSDictionary dict;

    public PDTargetDirectory() {
        this.dict = new COSDictionary();
    }

    public PDTargetDirectory(COSDictionary dictionary) {
        this.dict = dictionary;
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }

    public COSName getRelationship() {
        return this.dict.getCOSName(COSName.R);
    }

    public void setRelationship(COSName relationship) {
        if (!COSName.P.equals(relationship) && !COSName.C.equals(relationship)) {
            throw new IllegalArgumentException("The only valid are P or C, not " + relationship.getName());
        }
        this.dict.setItem(COSName.R, (COSBase)relationship);
    }

    public String getFilename() {
        return this.dict.getString(COSName.N);
    }

    public void setFilename(String filename) {
        this.dict.setString(COSName.N, filename);
    }

    public PDTargetDirectory getTargetDirectory() {
        COSDictionary targetDict = this.dict.getCOSDictionary(COSName.T);
        return targetDict != null ? new PDTargetDirectory(targetDict) : null;
    }

    public void setTargetDirectory(PDTargetDirectory targetDirectory) {
        this.dict.setItem(COSName.T, (COSObjectable)targetDirectory);
    }

    public int getPageNumber() {
        return this.dict.getInt(COSName.P, -1);
    }

    public void setPageNumber(int pageNumber) {
        if (pageNumber < 0) {
            this.dict.removeItem(COSName.P);
        } else {
            this.dict.setInt(COSName.P, pageNumber);
        }
    }

    public PDNamedDestination getNamedDestination() {
        COSBase base = this.dict.getDictionaryObject(COSName.P);
        if (base instanceof COSString) {
            return new PDNamedDestination((COSString)base);
        }
        return null;
    }

    public void setNamedDestination(PDNamedDestination dest) {
        if (dest == null) {
            this.dict.removeItem(COSName.P);
        } else {
            this.dict.setItem(COSName.P, (COSObjectable)dest);
        }
    }

    public int getAnnotationIndex() {
        return this.dict.getInt(COSName.A, -1);
    }

    public void setAnnotationIndex(int index) {
        if (index < 0) {
            this.dict.removeItem(COSName.A);
        } else {
            this.dict.setInt(COSName.A, index);
        }
    }

    public String getAnnotationName() {
        return this.dict.getString(COSName.A);
    }

    public void setAnnotationName(String name) {
        this.dict.setString(COSName.A, name);
    }
}

