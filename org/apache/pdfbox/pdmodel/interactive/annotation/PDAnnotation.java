/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import java.util.Calendar;
import java.util.Objects;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCircle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFileAttachment;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFreeText;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationHighlight;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationInk;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLink;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolygon;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolyline;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPopup;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationRubberStamp;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSound;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquare;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquiggly;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationStrikeout;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationText;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationUnderline;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationUnknown;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;

public abstract class PDAnnotation
implements COSObjectable {
    private static final Log LOG = LogFactory.getLog(PDAnnotation.class);
    private static final int FLAG_INVISIBLE = 1;
    private static final int FLAG_HIDDEN = 2;
    private static final int FLAG_PRINTED = 4;
    private static final int FLAG_NO_ZOOM = 8;
    private static final int FLAG_NO_ROTATE = 16;
    private static final int FLAG_NO_VIEW = 32;
    private static final int FLAG_READ_ONLY = 64;
    private static final int FLAG_LOCKED = 128;
    private static final int FLAG_TOGGLE_NO_VIEW = 256;
    private static final int FLAG_LOCKED_CONTENTS = 512;
    private final COSDictionary dictionary;

    public static PDAnnotation createAnnotation(COSBase base) throws IOException {
        PDAnnotation annot = null;
        if (base instanceof COSDictionary) {
            COSDictionary annotDic = (COSDictionary)base;
            String subtype = annotDic.getNameAsString(COSName.SUBTYPE);
            if ("FileAttachment".equals(subtype)) {
                annot = new PDAnnotationFileAttachment(annotDic);
            } else if ("Line".equals(subtype)) {
                annot = new PDAnnotationLine(annotDic);
            } else if ("Link".equals(subtype)) {
                annot = new PDAnnotationLink(annotDic);
            } else if ("Popup".equals(subtype)) {
                annot = new PDAnnotationPopup(annotDic);
            } else if ("Stamp".equals(subtype)) {
                annot = new PDAnnotationRubberStamp(annotDic);
            } else if ("Square".equals(subtype)) {
                annot = new PDAnnotationSquare(annotDic);
            } else if ("Circle".equals(subtype)) {
                annot = new PDAnnotationCircle(annotDic);
            } else if ("Polygon".equals(subtype)) {
                annot = new PDAnnotationPolygon(annotDic);
            } else if ("PolyLine".equals(subtype)) {
                annot = new PDAnnotationPolyline(annotDic);
            } else if ("Ink".equals(subtype)) {
                annot = new PDAnnotationInk(annotDic);
            } else if ("Text".equals(subtype)) {
                annot = new PDAnnotationText(annotDic);
            } else if ("Highlight".equals(subtype)) {
                annot = new PDAnnotationHighlight(annotDic);
            } else if ("Underline".equals(subtype)) {
                annot = new PDAnnotationUnderline(annotDic);
            } else if ("StrikeOut".equals(subtype)) {
                annot = new PDAnnotationStrikeout(annotDic);
            } else if ("Squiggly".equals(subtype)) {
                annot = new PDAnnotationSquiggly(annotDic);
            } else if ("Widget".equals(subtype)) {
                annot = new PDAnnotationWidget(annotDic);
            } else if ("FreeText".equals(subtype)) {
                annot = new PDAnnotationFreeText(annotDic);
            } else if ("Caret".equals(subtype)) {
                annot = new PDAnnotationCaret(annotDic);
            } else if ("Sound".equals(subtype)) {
                annot = new PDAnnotationSound(annotDic);
            } else {
                annot = new PDAnnotationUnknown(annotDic);
                LOG.debug("Unknown or unsupported annotation subtype " + subtype);
            }
        } else {
            throw new IOException("Error: Unknown annotation type " + base);
        }
        return annot;
    }

    public PDAnnotation() {
        this.dictionary = new COSDictionary();
        this.dictionary.setItem(COSName.TYPE, (COSBase)COSName.ANNOT);
    }

    public PDAnnotation(COSDictionary dict) {
        this.dictionary = dict;
        COSBase type = dict.getDictionaryObject(COSName.TYPE);
        if (type == null) {
            this.dictionary.setItem(COSName.TYPE, (COSBase)COSName.ANNOT);
        } else if (!COSName.ANNOT.equals(type)) {
            LOG.warn("Annotation has type " + type + ", further mayhem may follow");
        }
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PDAnnotation)) {
            return false;
        }
        COSDictionary toBeCompared = ((PDAnnotation)o).getCOSObject();
        return toBeCompared.equals(this.getCOSObject());
    }

    public int hashCode() {
        return Objects.hash(this.dictionary);
    }

    protected final void setSubtype(String subType) {
        this.getCOSObject().setName(COSName.SUBTYPE, subType);
    }

    public final String getSubtype() {
        return this.getCOSObject().getNameAsString(COSName.SUBTYPE);
    }

    public PDRectangle getRectangle() {
        COSArray rectArray = this.dictionary.getCOSArray(COSName.RECT);
        PDRectangle rectangle = null;
        if (rectArray != null) {
            if (rectArray.size() == 4 && rectArray.getObject(0) instanceof COSNumber && rectArray.getObject(1) instanceof COSNumber && rectArray.getObject(2) instanceof COSNumber && rectArray.getObject(3) instanceof COSNumber) {
                rectangle = new PDRectangle(rectArray);
            } else {
                LOG.warn(rectArray + " is not a rectangle array, returning null");
            }
        }
        return rectangle;
    }

    public void setRectangle(PDRectangle rectangle) {
        this.dictionary.setItem(COSName.RECT, (COSBase)rectangle.getCOSArray());
    }

    public int getAnnotationFlags() {
        return this.getCOSObject().getInt(COSName.F, 0);
    }

    public void setAnnotationFlags(int flags) {
        this.getCOSObject().setInt(COSName.F, flags);
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }

    public COSName getAppearanceState() {
        return this.getCOSObject().getCOSName(COSName.AS);
    }

    public void setAppearanceState(String as) {
        this.getCOSObject().setName(COSName.AS, as);
    }

    public PDAppearanceDictionary getAppearance() {
        COSDictionary appearance = this.dictionary.getCOSDictionary(COSName.AP);
        return appearance != null ? new PDAppearanceDictionary(appearance) : null;
    }

    public void setAppearance(PDAppearanceDictionary appearance) {
        this.dictionary.setItem(COSName.AP, (COSObjectable)appearance);
    }

    public PDAppearanceStream getNormalAppearanceStream() {
        PDAppearanceDictionary appearanceDict = this.getAppearance();
        if (appearanceDict == null) {
            return null;
        }
        PDAppearanceEntry normalAppearance = appearanceDict.getNormalAppearance();
        if (normalAppearance == null) {
            return null;
        }
        if (normalAppearance.isSubDictionary()) {
            COSName state = this.getAppearanceState();
            return normalAppearance.getSubDictionary().get(state);
        }
        return normalAppearance.getAppearanceStream();
    }

    public boolean isInvisible() {
        return this.getCOSObject().getFlag(COSName.F, 1);
    }

    public void setInvisible(boolean invisible) {
        this.getCOSObject().setFlag(COSName.F, 1, invisible);
    }

    public boolean isHidden() {
        return this.getCOSObject().getFlag(COSName.F, 2);
    }

    public void setHidden(boolean hidden) {
        this.getCOSObject().setFlag(COSName.F, 2, hidden);
    }

    public boolean isPrinted() {
        return this.getCOSObject().getFlag(COSName.F, 4);
    }

    public void setPrinted(boolean printed) {
        this.getCOSObject().setFlag(COSName.F, 4, printed);
    }

    public boolean isNoZoom() {
        return this.getCOSObject().getFlag(COSName.F, 8);
    }

    public void setNoZoom(boolean noZoom) {
        this.getCOSObject().setFlag(COSName.F, 8, noZoom);
    }

    public boolean isNoRotate() {
        return this.getCOSObject().getFlag(COSName.F, 16);
    }

    public void setNoRotate(boolean noRotate) {
        this.getCOSObject().setFlag(COSName.F, 16, noRotate);
    }

    public boolean isNoView() {
        return this.getCOSObject().getFlag(COSName.F, 32);
    }

    public void setNoView(boolean noView) {
        this.getCOSObject().setFlag(COSName.F, 32, noView);
    }

    public boolean isReadOnly() {
        return this.getCOSObject().getFlag(COSName.F, 64);
    }

    public void setReadOnly(boolean readOnly) {
        this.getCOSObject().setFlag(COSName.F, 64, readOnly);
    }

    public boolean isLocked() {
        return this.getCOSObject().getFlag(COSName.F, 128);
    }

    public void setLocked(boolean locked) {
        this.getCOSObject().setFlag(COSName.F, 128, locked);
    }

    public boolean isToggleNoView() {
        return this.getCOSObject().getFlag(COSName.F, 256);
    }

    public void setToggleNoView(boolean toggleNoView) {
        this.getCOSObject().setFlag(COSName.F, 256, toggleNoView);
    }

    public boolean isLockedContents() {
        return this.getCOSObject().getFlag(COSName.F, 512);
    }

    public void setLockedContents(boolean lockedContents) {
        this.getCOSObject().setFlag(COSName.F, 512, lockedContents);
    }

    public String getContents() {
        return this.dictionary.getString(COSName.CONTENTS);
    }

    public void setContents(String value) {
        this.dictionary.setString(COSName.CONTENTS, value);
    }

    public String getModifiedDate() {
        return this.getCOSObject().getString(COSName.M);
    }

    public void setModifiedDate(String m) {
        this.getCOSObject().setString(COSName.M, m);
    }

    public void setModifiedDate(Calendar c2) {
        this.getCOSObject().setDate(COSName.M, c2);
    }

    public String getAnnotationName() {
        return this.getCOSObject().getString(COSName.NM);
    }

    public void setAnnotationName(String nm) {
        this.getCOSObject().setString(COSName.NM, nm);
    }

    public int getStructParent() {
        return this.getCOSObject().getInt(COSName.STRUCT_PARENT);
    }

    public void setStructParent(int structParent) {
        this.getCOSObject().setInt(COSName.STRUCT_PARENT, structParent);
    }

    public PDPropertyList getOptionalContent() {
        COSDictionary optionalContent = this.getCOSObject().getCOSDictionary(COSName.OC);
        return optionalContent != null ? PDPropertyList.create(optionalContent) : null;
    }

    public void setOptionalContent(PDPropertyList oc) {
        this.getCOSObject().setItem(COSName.OC, (COSObjectable)oc);
    }

    public COSArray getBorder() {
        COSArray border = this.getCOSObject().getCOSArray(COSName.BORDER);
        if (border != null) {
            if (border.size() < 3) {
                COSArray newBorder = new COSArray();
                newBorder.addAll(border);
                border = newBorder;
                while (border.size() < 3) {
                    border.add(COSInteger.ZERO);
                }
            }
        } else {
            border = new COSArray();
            border.add(COSInteger.ZERO);
            border.add(COSInteger.ZERO);
            border.add(COSInteger.ONE);
        }
        return border;
    }

    public void setBorder(COSArray borderArray) {
        this.getCOSObject().setItem(COSName.BORDER, (COSBase)borderArray);
    }

    public void setColor(PDColor c2) {
        this.getCOSObject().setItem(COSName.C, (COSBase)c2.toCOSArray());
    }

    public PDColor getColor() {
        return this.getColor(COSName.C);
    }

    protected PDColor getColor(COSName itemName) {
        COSArray cs = this.getCOSObject().getCOSArray(itemName);
        if (cs != null) {
            PDDeviceColorSpace colorSpace = null;
            switch (cs.size()) {
                case 1: {
                    colorSpace = PDDeviceGray.INSTANCE;
                    break;
                }
                case 3: {
                    colorSpace = PDDeviceRGB.INSTANCE;
                    break;
                }
                case 4: {
                    colorSpace = PDDeviceCMYK.INSTANCE;
                    break;
                }
            }
            return new PDColor(cs, (PDColorSpace)colorSpace);
        }
        return null;
    }

    public void setPage(PDPage page) {
        this.getCOSObject().setItem(COSName.P, (COSObjectable)page);
    }

    public PDPage getPage() {
        COSDictionary page = this.getCOSObject().getCOSDictionary(COSName.P);
        return page != null ? new PDPage(page) : null;
    }

    public void constructAppearances(PDDocument document) {
    }

    public void constructAppearances() {
    }
}

