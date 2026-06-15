/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdfparser.BaseParser;

public class PDFStreamParser
extends BaseParser {
    private static final Log LOG = LogFactory.getLog(PDFStreamParser.class);
    private static final int MAX_BIN_CHAR_TEST_LENGTH = 10;
    private final byte[] binCharTestArr = new byte[10];

    public PDFStreamParser(PDContentStream pdContentstream) throws IOException {
        super(pdContentstream.getContentsForRandomAccess());
    }

    public PDFStreamParser(byte[] bytes) {
        super(new RandomAccessReadBuffer(bytes));
    }

    public List<Object> parse() throws IOException {
        Object token2;
        ArrayList<Object> streamObjects = new ArrayList<Object>(100);
        while ((token2 = this.parseNextToken()) != null) {
            streamObjects.add(token2);
        }
        return streamObjects;
    }

    public Object parseNextToken() throws IOException {
        if (this.source.isClosed()) {
            return null;
        }
        this.skipSpaces();
        if (this.source.isEOF()) {
            this.close();
            return null;
        }
        char c2 = (char)this.source.peek();
        switch (c2) {
            case '<': {
                this.source.read();
                c2 = (char)this.source.peek();
                this.source.rewind(1);
                if (c2 == '<') {
                    try {
                        return this.parseCOSDictionary(true);
                    }
                    catch (IOException exception) {
                        LOG.warn("Stop reading invalid dictionary from content stream at offset " + this.source.getPosition());
                        this.close();
                        return null;
                    }
                }
                return this.parseCOSString();
            }
            case '[': {
                try {
                    return this.parseCOSArray();
                }
                catch (IOException exception) {
                    LOG.warn("Stop reading invalid array from content stream at offset " + this.source.getPosition());
                    this.close();
                    return null;
                }
            }
            case '(': {
                return this.parseCOSString();
            }
            case '/': {
                return this.parseCOSName();
            }
            case 'n': {
                String nullString = this.readString();
                if (nullString.equals("null")) {
                    return COSNull.NULL;
                }
                return Operator.getOperator(nullString);
            }
            case 'f': 
            case 't': {
                String next = this.readString();
                if (next.equals("true")) {
                    return COSBoolean.TRUE;
                }
                if (next.equals("false")) {
                    return COSBoolean.FALSE;
                }
                return Operator.getOperator(next);
            }
            case '+': 
            case '-': 
            case '.': 
            case '0': 
            case '1': 
            case '2': 
            case '3': 
            case '4': 
            case '5': 
            case '6': 
            case '7': 
            case '8': 
            case '9': {
                boolean dotNotRead;
                StringBuilder buf = new StringBuilder();
                buf.append(c2);
                this.source.read();
                if (c2 == '-' && this.source.peek() == c2) {
                    this.source.read();
                }
                boolean bl = dotNotRead = c2 != '.';
                while (Character.isDigit(c2 = (char)this.source.peek()) || dotNotRead && c2 == '.' || c2 == '-') {
                    if (c2 != '-') {
                        buf.append(c2);
                    }
                    this.source.read();
                    if (!dotNotRead || c2 != '.') continue;
                    dotNotRead = false;
                }
                return COSNumber.get(buf.toString());
            }
            case 'B': {
                String nextOperator = this.readString();
                Operator beginImageOP = Operator.getOperator(nextOperator);
                if (nextOperator.equals("BI")) {
                    COSDictionary imageParams = new COSDictionary();
                    beginImageOP.setImageParameters(imageParams);
                    Object nextToken = null;
                    while ((nextToken = this.parseNextToken()) instanceof COSName) {
                        Object value = this.parseNextToken();
                        if (!(value instanceof COSBase)) {
                            LOG.warn("Unexpected token in inline image dictionary at offset " + (this.source.isClosed() ? "EOF" : Long.valueOf(this.source.getPosition())));
                            break;
                        }
                        imageParams.setItem((COSName)nextToken, (COSBase)value);
                    }
                    if (nextToken instanceof Operator) {
                        Operator imageData = (Operator)nextToken;
                        if (imageData.getImageData() == null || imageData.getImageData().length == 0) {
                            LOG.warn("empty inline image at stream offset " + this.source.getPosition());
                        }
                        beginImageOP.setImageData(imageData.getImageData());
                    }
                }
                return beginImageOP;
            }
            case 'I': {
                String id = Character.toString((char)this.source.read()) + (char)this.source.read();
                if (!id.equals("ID")) {
                    long currentPosition = this.source.getPosition();
                    this.close();
                    throw new IOException("Error: Expected operator 'ID' actual='" + id + "' at stream offset " + currentPosition);
                }
                ByteArrayOutputStream imageData = new ByteArrayOutputStream();
                if (this.isWhitespace()) {
                    this.source.read();
                }
                int lastByte = this.source.read();
                int currentByte = this.source.read();
                while (!(lastByte == 69 && currentByte == 73 && this.hasNextSpaceOrReturn() && this.hasNoFollowingBinData() || this.isEOF())) {
                    imageData.write(lastByte);
                    lastByte = currentByte;
                    currentByte = this.source.read();
                }
                Operator beginImageDataOP = Operator.getOperator("ID");
                beginImageDataOP.setImageData(imageData.toByteArray());
                return beginImageDataOP;
            }
            case ']': {
                this.source.read();
                return COSNull.NULL;
            }
        }
        String operator = this.readOperator().trim();
        if (operator.length() > 0) {
            return Operator.getOperator(operator);
        }
        return null;
    }

    private boolean hasNoFollowingBinData() throws IOException {
        int readBytes = this.source.read(this.binCharTestArr, 0, 10);
        boolean noBinData = true;
        int startOpIdx = -1;
        int endOpIdx = -1;
        if (readBytes > 0) {
            String s;
            for (int bIdx = 0; bIdx < readBytes; ++bIdx) {
                byte b2 = this.binCharTestArr[bIdx];
                if (b2 != 0 && b2 < 9 || b2 > 10 && b2 < 32 && b2 != 13) {
                    noBinData = false;
                    break;
                }
                if (startOpIdx == -1 && b2 != 0 && b2 != 9 && b2 != 32 && b2 != 10 && b2 != 13) {
                    startOpIdx = bIdx;
                    continue;
                }
                if (startOpIdx == -1 || endOpIdx != -1 || b2 != 0 && b2 != 9 && b2 != 32 && b2 != 10 && b2 != 13) continue;
                endOpIdx = bIdx;
            }
            if (!(endOpIdx == -1 || startOpIdx == -1 || "Q".equals(s = new String(this.binCharTestArr, startOpIdx, endOpIdx - startOpIdx)) || "EMC".equals(s) || "S".equals(s))) {
                noBinData = false;
            }
            if (readBytes == 10) {
                if (startOpIdx != -1 && endOpIdx == -1) {
                    endOpIdx = 10;
                }
                if (endOpIdx != -1 && startOpIdx != -1 && endOpIdx - startOpIdx > 3) {
                    noBinData = false;
                }
            }
            this.source.rewind(readBytes);
        }
        if (!noBinData) {
            LOG.warn("ignoring 'EI' assumed to be in the middle of inline image at stream offset " + this.source.getPosition());
        }
        return noBinData;
    }

    private String readOperator() throws IOException {
        this.skipSpaces();
        StringBuilder buffer = new StringBuilder(4);
        int nextChar = this.source.peek();
        while (!(nextChar == -1 || this.isWhitespace(nextChar) || this.isClosing(nextChar) || nextChar == 91 || nextChar == 60 || nextChar == 40 || nextChar == 47 || nextChar == 37 || nextChar >= 48 && nextChar <= 57)) {
            char currentChar = (char)this.source.read();
            nextChar = this.source.peek();
            buffer.append(currentChar);
            if (currentChar != 'd' || nextChar != 48 && nextChar != 49) continue;
            buffer.append((char)this.source.read());
            nextChar = this.source.peek();
        }
        return buffer.toString();
    }

    private boolean isSpaceOrReturn(int c2) {
        return c2 == 10 || c2 == 13 || c2 == 32;
    }

    private boolean hasNextSpaceOrReturn() throws IOException {
        return this.isSpaceOrReturn(this.source.peek());
    }

    public void close() throws IOException {
        if (this.source != null && !this.source.isClosed()) {
            this.source.close();
        }
    }
}

