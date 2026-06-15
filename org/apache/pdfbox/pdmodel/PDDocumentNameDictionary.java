/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDestinationNameTreeNode;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PDEmbeddedFilesNameTreeNode;
import org.apache.pdfbox.pdmodel.PDJavascriptNameTreeNode;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDDocumentNameDictionary
implements COSObjectable {
    private final COSDictionary nameDictionary;
    private final PDDocumentCatalog catalog;

    public PDDocumentNameDictionary(PDDocumentCatalog cat) {
        COSDictionary names = cat.getCOSObject().getCOSDictionary(COSName.NAMES);
        if (names == null) {
            names = new COSDictionary();
            cat.getCOSObject().setItem(COSName.NAMES, (COSBase)names);
        }
        this.nameDictionary = names;
        this.catalog = cat;
    }

    public PDDocumentNameDictionary(PDDocumentCatalog cat, COSDictionary names) {
        this.catalog = cat;
        this.nameDictionary = names;
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.nameDictionary;
    }

    public PDDestinationNameTreeNode getDests() {
        COSDictionary dic = this.nameDictionary.getCOSDictionary(COSName.DESTS);
        if (dic == null) {
            dic = this.catalog.getCOSObject().getCOSDictionary(COSName.DESTS);
        }
        return dic != null ? new PDDestinationNameTreeNode(dic) : null;
    }

    public void setDests(PDDestinationNameTreeNode dests) {
        this.nameDictionary.setItem(COSName.DESTS, (COSObjectable)dests);
        this.catalog.getCOSObject().setItem(COSName.DESTS, (COSObjectable)null);
    }

    public PDEmbeddedFilesNameTreeNode getEmbeddedFiles() {
        COSDictionary dic = this.nameDictionary.getCOSDictionary(COSName.EMBEDDED_FILES);
        return dic != null ? new PDEmbeddedFilesNameTreeNode(dic) : null;
    }

    public void setEmbeddedFiles(PDEmbeddedFilesNameTreeNode ef) {
        this.nameDictionary.setItem(COSName.EMBEDDED_FILES, (COSObjectable)ef);
    }

    public PDJavascriptNameTreeNode getJavaScript() {
        COSDictionary dic = this.nameDictionary.getCOSDictionary(COSName.JAVA_SCRIPT);
        return dic != null ? new PDJavascriptNameTreeNode(dic) : null;
    }

    public void setJavascript(PDJavascriptNameTreeNode js) {
        this.nameDictionary.setItem(COSName.JAVA_SCRIPT, (COSObjectable)js);
    }
}

