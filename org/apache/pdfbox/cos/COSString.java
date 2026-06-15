/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.ICOSVisitor;
import org.apache.pdfbox.cos.PDFDocEncoding;
import org.apache.pdfbox.util.Hex;

public final class COSString
extends COSBase {
    private static final Log LOG = LogFactory.getLog(COSString.class);
    private byte[] bytes;
    private boolean forceHexForm;
    public static final boolean FORCE_PARSING = Boolean.getBoolean("org.apache.pdfbox.forceParsing");

    public COSString(byte[] bytes) {
        this.setValue(bytes);
    }

    public COSString(String text) {
        boolean isOnlyPDFDocEncoding = true;
        for (char c2 : text.toCharArray()) {
            if (PDFDocEncoding.containsChar(c2)) continue;
            isOnlyPDFDocEncoding = false;
            break;
        }
        if (isOnlyPDFDocEncoding) {
            this.bytes = PDFDocEncoding.getBytes(text);
        } else {
            byte[] data = text.getBytes(StandardCharsets.UTF_16BE);
            this.bytes = new byte[data.length + 2];
            this.bytes[0] = -2;
            this.bytes[1] = -1;
            System.arraycopy(data, 0, this.bytes, 2, data.length);
        }
    }

    public static COSString parseHex(String hex) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        StringBuilder hexBuffer = new StringBuilder(hex.trim());
        if (hexBuffer.length() % 2 != 0) {
            hexBuffer.append('0');
        }
        int length = hexBuffer.length();
        for (int i2 = 0; i2 < length; i2 += 2) {
            try {
                bytes.write(Integer.parseInt(hexBuffer.substring(i2, i2 + 2), 16));
                continue;
            }
            catch (NumberFormatException e2) {
                if (FORCE_PARSING) {
                    LOG.warn("Encountered a malformed hex string");
                    bytes.write(63);
                    continue;
                }
                throw new IOException("Invalid hex string: " + hex, e2);
            }
        }
        return new COSString(bytes.toByteArray());
    }

    @Deprecated
    public void setValue(byte[] value) {
        this.bytes = (byte[])value.clone();
    }

    public void setForceHexForm(boolean value) {
        this.forceHexForm = value;
    }

    public boolean getForceHexForm() {
        return this.forceHexForm;
    }

    public String getString() {
        if (this.bytes.length >= 2) {
            if ((this.bytes[0] & 0xFF) == 254 && (this.bytes[1] & 0xFF) == 255) {
                return new String(this.bytes, 2, this.bytes.length - 2, StandardCharsets.UTF_16BE);
            }
            if ((this.bytes[0] & 0xFF) == 255 && (this.bytes[1] & 0xFF) == 254) {
                return new String(this.bytes, 2, this.bytes.length - 2, StandardCharsets.UTF_16LE);
            }
        }
        return PDFDocEncoding.toString(this.bytes);
    }

    public String getASCII() {
        return new String(this.bytes, StandardCharsets.US_ASCII);
    }

    public byte[] getBytes() {
        return (byte[])this.bytes.clone();
    }

    public String toHexString() {
        return Hex.getString(this.bytes);
    }

    @Override
    public void accept(ICOSVisitor visitor) throws IOException {
        visitor.visitFromString(this);
    }

    public boolean equals(Object obj) {
        if (obj instanceof COSString) {
            COSString strObj = (COSString)obj;
            return this.getString().equals(strObj.getString()) && this.forceHexForm == strObj.forceHexForm;
        }
        return false;
    }

    public int hashCode() {
        int result2 = Arrays.hashCode(this.bytes);
        return result2 + (this.forceHexForm ? 17 : 0);
    }

    public String toString() {
        return "COSString{" + this.getString() + "}";
    }
}

