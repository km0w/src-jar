/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInputStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.font.PDCIDSystemInfo;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.pdmodel.font.PDFontLike;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDVectorFont;
import org.apache.pdfbox.util.Vector;

public abstract class PDCIDFont
implements COSObjectable,
PDFontLike,
PDVectorFont {
    private static final Log LOG = LogFactory.getLog(PDCIDFont.class);
    protected final PDType0Font parent;
    private Map<Integer, Float> widths;
    private float defaultWidth;
    private float averageWidth;
    private final Map<Integer, Float> verticalDisplacementY = new HashMap<Integer, Float>();
    private final Map<Integer, Vector> positionVectors = new HashMap<Integer, Vector>();
    private final float[] dw2 = new float[]{880.0f, -1000.0f};
    protected final COSDictionary dict;
    private PDFontDescriptor fontDescriptor;

    PDCIDFont(COSDictionary fontDictionary, PDType0Font parent) {
        this.dict = fontDictionary;
        this.parent = parent;
        this.readWidths();
        this.readVerticalDisplacements();
    }

    private void readWidths() {
        this.widths = new HashMap<Integer, Float>();
        COSArray wArray = this.dict.getCOSArray(COSName.W);
        if (wArray != null) {
            int size = wArray.size();
            int counter = 0;
            while (counter < size - 1) {
                COSBase next;
                COSBase firstCodeBase;
                if (!((firstCodeBase = wArray.getObject(counter++)) instanceof COSNumber)) {
                    LOG.warn("Expected a number array member, got " + firstCodeBase);
                    continue;
                }
                COSNumber firstCode = (COSNumber)firstCodeBase;
                if ((next = wArray.getObject(counter++)) instanceof COSArray) {
                    COSArray array = (COSArray)next;
                    int startRange = firstCode.intValue();
                    int arraySize = array.size();
                    for (int i2 = 0; i2 < arraySize; ++i2) {
                        COSBase widthBase = array.getObject(i2);
                        if (widthBase instanceof COSNumber) {
                            COSNumber width = (COSNumber)widthBase;
                            this.widths.put(startRange + i2, Float.valueOf(width.floatValue()));
                            continue;
                        }
                        LOG.warn("Expected a number array member, got " + widthBase);
                    }
                    continue;
                }
                if (counter >= size) {
                    LOG.warn("premature end of widths array");
                    break;
                }
                COSBase secondCodeBase = next;
                COSBase rangeWidthBase = wArray.getObject(counter++);
                if (!(secondCodeBase instanceof COSNumber) || !(rangeWidthBase instanceof COSNumber)) {
                    LOG.warn("Expected two numbers, got " + secondCodeBase + " and " + rangeWidthBase);
                    continue;
                }
                COSNumber secondCode = (COSNumber)secondCodeBase;
                COSNumber rangeWidth = (COSNumber)rangeWidthBase;
                int startRange = firstCode.intValue();
                int endRange = secondCode.intValue();
                float width = rangeWidth.floatValue();
                for (int i3 = startRange; i3 <= endRange; ++i3) {
                    this.widths.put(i3, Float.valueOf(width));
                }
            }
        }
    }

    private void readVerticalDisplacements() {
        COSArray w2Array;
        COSArray dw2Array = this.dict.getCOSArray(COSName.DW2);
        if (dw2Array != null) {
            COSBase base0 = dw2Array.getObject(0);
            COSBase base1 = dw2Array.getObject(1);
            if (base0 instanceof COSNumber && base1 instanceof COSNumber) {
                this.dw2[0] = ((COSNumber)base0).floatValue();
                this.dw2[1] = ((COSNumber)base1).floatValue();
            }
        }
        if ((w2Array = this.dict.getCOSArray(COSName.W2)) != null) {
            for (int i2 = 0; i2 < w2Array.size(); ++i2) {
                COSBase next;
                COSNumber c2 = (COSNumber)w2Array.getObject(i2);
                if ((next = w2Array.getObject(++i2)) instanceof COSArray) {
                    COSArray array = (COSArray)next;
                    for (int j = 0; j < array.size(); ++j) {
                        int cid = c2.intValue() + j / 3;
                        COSNumber w1y = (COSNumber)array.getObject(j);
                        COSNumber v1x = (COSNumber)array.getObject(++j);
                        COSNumber v1y = (COSNumber)array.getObject(++j);
                        this.verticalDisplacementY.put(cid, Float.valueOf(w1y.floatValue()));
                        this.positionVectors.put(cid, new Vector(v1x.floatValue(), v1y.floatValue()));
                    }
                    continue;
                }
                int first2 = c2.intValue();
                int last2 = ((COSNumber)next).intValue();
                COSNumber w1y = (COSNumber)w2Array.getObject(++i2);
                COSNumber v1x = (COSNumber)w2Array.getObject(++i2);
                COSNumber v1y = (COSNumber)w2Array.getObject(++i2);
                for (int cid = first2; cid <= last2; ++cid) {
                    this.verticalDisplacementY.put(cid, Float.valueOf(w1y.floatValue()));
                    this.positionVectors.put(cid, new Vector(v1x.floatValue(), v1y.floatValue()));
                }
            }
        }
    }

    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }

    public String getBaseFont() {
        return this.dict.getNameAsString(COSName.BASE_FONT);
    }

    @Override
    public String getName() {
        return this.getBaseFont();
    }

    @Override
    public PDFontDescriptor getFontDescriptor() {
        COSDictionary fd;
        if (this.fontDescriptor == null && (fd = this.dict.getCOSDictionary(COSName.FONT_DESC)) != null) {
            this.fontDescriptor = new PDFontDescriptor(fd);
        }
        return this.fontDescriptor;
    }

    public final PDType0Font getParent() {
        return this.parent;
    }

    private float getDefaultWidth() {
        if (Float.compare(this.defaultWidth, 0.0f) == 0) {
            COSBase base = this.dict.getDictionaryObject(COSName.DW);
            this.defaultWidth = base instanceof COSNumber ? ((COSNumber)base).floatValue() : 1000.0f;
        }
        return this.defaultWidth;
    }

    private Vector getDefaultPositionVector(int cid) {
        return new Vector(this.getWidthForCID(cid) / 2.0f, this.dw2[0]);
    }

    private float getWidthForCID(int cid) {
        Float width = this.widths.get(cid);
        if (width == null) {
            width = Float.valueOf(this.getDefaultWidth());
        }
        return width.floatValue();
    }

    @Override
    public boolean hasExplicitWidth(int code) throws IOException {
        return this.widths.get(this.codeToCID(code)) != null;
    }

    @Override
    public Vector getPositionVector(int code) {
        int cid = this.codeToCID(code);
        Vector v = this.positionVectors.get(cid);
        if (v == null) {
            v = this.getDefaultPositionVector(cid);
        }
        return v;
    }

    public float getVerticalDisplacementVectorY(int code) {
        int cid = this.codeToCID(code);
        Float w1y = this.verticalDisplacementY.get(cid);
        if (w1y == null) {
            w1y = Float.valueOf(this.dw2[1]);
        }
        return w1y.floatValue();
    }

    @Override
    public float getWidth(int code) throws IOException {
        return this.getWidthForCID(this.codeToCID(code));
    }

    @Override
    public float getAverageFontWidth() {
        if (Float.compare(this.averageWidth, 0.0f) == 0) {
            float totalWidths = 0.0f;
            int characterCount = 0;
            if (this.widths != null) {
                for (Float width : this.widths.values()) {
                    if (!(width.floatValue() > 0.0f)) continue;
                    totalWidths += width.floatValue();
                    ++characterCount;
                }
            }
            if (characterCount != 0) {
                this.averageWidth = totalWidths / (float)characterCount;
            }
            if (this.averageWidth <= 0.0f || Float.isNaN(this.averageWidth)) {
                this.averageWidth = this.getDefaultWidth();
            }
        }
        return this.averageWidth;
    }

    public PDCIDSystemInfo getCIDSystemInfo() {
        COSDictionary cidSystemInfo = this.dict.getCOSDictionary(COSName.CIDSYSTEMINFO);
        return cidSystemInfo != null ? new PDCIDSystemInfo(cidSystemInfo) : null;
    }

    public abstract int codeToCID(int var1);

    public abstract int codeToGID(int var1) throws IOException;

    public abstract byte[] encodeGlyphId(int var1);

    protected abstract byte[] encode(int var1) throws IOException;

    final int[] readCIDToGIDMap() throws IOException {
        int[] cid2gid = null;
        COSStream stream = this.dict.getCOSStream(COSName.CID_TO_GID_MAP);
        if (stream != null) {
            COSInputStream is = stream.createInputStream();
            byte[] mapAsBytes = IOUtils.toByteArray(is);
            IOUtils.closeQuietly(is);
            int numberOfInts = mapAsBytes.length / 2;
            cid2gid = new int[numberOfInts];
            int offset = 0;
            for (int index = 0; index < numberOfInts; ++index) {
                int gid;
                cid2gid[index] = gid = (mapAsBytes[offset] & 0xFF) << 8 | mapAsBytes[offset + 1] & 0xFF;
                offset += 2;
            }
        }
        return cid2gid;
    }
}

