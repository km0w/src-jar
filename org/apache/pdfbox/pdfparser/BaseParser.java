/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdfparser.PDFStreamParser;

public abstract class BaseParser {
    private static final long OBJECT_NUMBER_THRESHOLD = 10000000000L;
    private static final long GENERATION_NUMBER_THRESHOLD = 65535L;
    static final int MAX_LENGTH_LONG = Long.toString(Long.MAX_VALUE).length();
    private final CharsetDecoder utf8Decoder = StandardCharsets.UTF_8.newDecoder();
    private final Map<Long, COSObjectKey> keyCache = new HashMap<Long, COSObjectKey>();
    private static final Log LOG = LogFactory.getLog(BaseParser.class);
    protected static final int E = 101;
    protected static final int N = 110;
    protected static final int D = 100;
    protected static final int S = 115;
    protected static final int T = 116;
    protected static final int R = 114;
    protected static final int A = 97;
    protected static final int M = 109;
    protected static final int O = 111;
    protected static final int B = 98;
    protected static final int J = 106;
    public static final String DEF = "def";
    protected static final String ENDOBJ_STRING = "endobj";
    protected static final String ENDSTREAM_STRING = "endstream";
    protected static final String STREAM_STRING = "stream";
    private static final char[] TRUE = new char[]{'t', 'r', 'u', 'e'};
    private static final char[] FALSE = new char[]{'f', 'a', 'l', 's', 'e'};
    private static final char[] NULL = new char[]{'n', 'u', 'l', 'l'};
    protected static final byte ASCII_LF = 10;
    protected static final byte ASCII_CR = 13;
    private static final byte ASCII_ZERO = 48;
    private static final byte ASCII_NINE = 57;
    private static final byte ASCII_SPACE = 32;
    protected final RandomAccessRead source;
    protected COSDocument document;

    BaseParser(RandomAccessRead pdfSource) {
        this.source = pdfSource;
    }

    private static boolean isHexDigit(char ch) {
        return BaseParser.isDigit(ch) || ch >= 'a' && ch <= 'f' || ch >= 'A' && ch <= 'F';
    }

    protected COSObjectKey getObjectKey(long num, int gen) {
        long internalHashCode;
        COSObjectKey foundKey;
        if (this.document == null || this.document.getXrefTable().isEmpty()) {
            return new COSObjectKey(num, gen);
        }
        Map<COSObjectKey, Long> xrefTable = this.document.getXrefTable();
        if (xrefTable.size() > this.keyCache.size()) {
            for (COSObjectKey key : xrefTable.keySet()) {
                this.keyCache.putIfAbsent(key.getInternalHash(), key);
            }
        }
        return (foundKey = this.keyCache.get(internalHashCode = COSObjectKey.computeInternalHash(num, gen))) != null ? foundKey : new COSObjectKey(num, gen);
    }

    private COSBase parseCOSDictionaryValue() throws IOException {
        long numOffset = this.source.getPosition();
        COSBase value = this.parseDirObject();
        this.skipSpaces();
        if (!(value instanceof COSNumber) || !this.isDigit()) {
            return value;
        }
        long genOffset = this.source.getPosition();
        COSBase generationNumber = this.parseDirObject();
        this.skipSpaces();
        this.readExpectedChar('R');
        if (!(value instanceof COSInteger)) {
            LOG.error("expected number, actual=" + value + " at offset " + numOffset);
            return COSNull.NULL;
        }
        if (!(generationNumber instanceof COSInteger)) {
            LOG.error("expected number, actual=" + generationNumber + " at offset " + genOffset);
            return COSNull.NULL;
        }
        long objNumber = ((COSInteger)value).longValue();
        if (objNumber <= 0L) {
            LOG.warn("invalid object number value =" + objNumber + " at offset " + numOffset);
            return COSNull.NULL;
        }
        int genNumber = ((COSInteger)generationNumber).intValue();
        if (genNumber < 0) {
            LOG.error("invalid generation number value =" + genNumber + " at offset " + numOffset);
            return COSNull.NULL;
        }
        return this.getObjectFromPool(this.getObjectKey(objNumber, genNumber));
    }

    private COSBase getObjectFromPool(COSObjectKey key) throws IOException {
        if (this.document == null) {
            throw new IOException("object reference " + key + " at offset " + this.source.getPosition() + " in content stream");
        }
        return this.document.getObjectFromPool(key);
    }

    protected COSDictionary parseCOSDictionary(boolean isDirect) throws IOException {
        COSDictionary obj;
        block4: {
            this.readExpectedChar('<');
            this.readExpectedChar('<');
            this.skipSpaces();
            obj = new COSDictionary();
            obj.setDirect(isDirect);
            while (true) {
                this.skipSpaces();
                char c2 = (char)this.source.peek();
                if (c2 == '>') break block4;
                if (c2 == '/') {
                    if (this.parseCOSDictionaryNameValuePair(obj)) continue;
                    return obj;
                }
                LOG.warn("Invalid dictionary, found: '" + c2 + "' but expected: '/' at offset " + this.source.getPosition());
                if (this.readUntilEndOfCOSDictionary()) break;
            }
            return obj;
        }
        try {
            this.readExpectedChar('>');
            this.readExpectedChar('>');
        }
        catch (IOException exception) {
            LOG.warn("Invalid dictionary, can't find end of dictionary at offset " + this.source.getPosition());
        }
        return obj;
    }

    private boolean readUntilEndOfCOSDictionary() throws IOException {
        int c2 = this.source.read();
        while (c2 != -1 && c2 != 47 && c2 != 62) {
            if (c2 == 101 && (c2 = this.source.read()) == 110 && (c2 = this.source.read()) == 100) {
                boolean isObj;
                c2 = this.source.read();
                boolean isStream = c2 == 115 && this.source.read() == 116 && this.source.read() == 114 && this.source.read() == 101 && this.source.read() == 97 && this.source.read() == 109;
                boolean bl = isObj = !isStream && c2 == 111 && this.source.read() == 98 && this.source.read() == 106;
                if (isStream || isObj) {
                    return true;
                }
            }
            c2 = this.source.read();
        }
        if (c2 == -1) {
            return true;
        }
        this.source.rewind(1);
        return false;
    }

    private boolean parseCOSDictionaryNameValuePair(COSDictionary obj) throws IOException {
        COSName key = this.parseCOSName();
        if (key == null || key.getName().isEmpty()) {
            LOG.warn("Empty COSName at offset " + this.source.getPosition());
        }
        COSBase value = this.parseCOSDictionaryValue();
        this.skipSpaces();
        if (value == null) {
            LOG.warn("Bad dictionary declaration at offset " + this.source.getPosition());
            return false;
        }
        if (value instanceof COSInteger && !((COSInteger)value).isValid()) {
            LOG.warn("Skipped out of range number value at offset " + this.source.getPosition());
        } else {
            value.setDirect(true);
            obj.setItem(key, value);
        }
        return true;
    }

    protected void skipWhiteSpaces() throws IOException {
        int whitespace = this.source.read();
        while (32 == whitespace) {
            whitespace = this.source.read();
        }
        if (13 == whitespace) {
            whitespace = this.source.read();
            if (10 != whitespace) {
                this.source.rewind(1);
            }
        } else if (10 != whitespace) {
            this.source.rewind(1);
        }
    }

    private int checkForEndOfString(int bracesParameter) throws IOException {
        if (bracesParameter == 0) {
            return 0;
        }
        byte[] nextThreeBytes = new byte[3];
        int amountRead = this.source.read(nextThreeBytes);
        if (amountRead > 0) {
            this.source.rewind(amountRead);
        }
        if (amountRead < 3) {
            return bracesParameter;
        }
        if ((nextThreeBytes[0] == 13 || nextThreeBytes[0] == 10) && (nextThreeBytes[1] == 47 || nextThreeBytes[1] == 62) || nextThreeBytes[0] == 13 && nextThreeBytes[1] == 10 && (nextThreeBytes[2] == 47 || nextThreeBytes[2] == 62)) {
            return 0;
        }
        return bracesParameter;
    }

    protected COSString parseCOSString() throws IOException {
        char nextChar = (char)this.source.read();
        if (nextChar == '<') {
            return this.parseCOSHexString();
        }
        if (nextChar != '(') {
            throw new IOException("parseCOSString string should start with '(' or '<' and not '" + nextChar + "' at offset " + this.source.getPosition());
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int braces = 1;
        int c2 = this.source.read();
        while (braces > 0 && c2 != -1) {
            char ch = (char)c2;
            int nextc = -2;
            if (ch == ')') {
                --braces;
                if ((braces = this.checkForEndOfString(braces)) != 0) {
                    out.write(ch);
                }
            } else if (ch == '(') {
                ++braces;
                out.write(ch);
            } else if (ch == '\\') {
                char next = (char)this.source.read();
                switch (next) {
                    case 'n': {
                        out.write(10);
                        break;
                    }
                    case 'r': {
                        out.write(13);
                        break;
                    }
                    case 't': {
                        out.write(9);
                        break;
                    }
                    case 'b': {
                        out.write(8);
                        break;
                    }
                    case 'f': {
                        out.write(12);
                        break;
                    }
                    case ')': {
                        braces = this.checkForEndOfString(braces);
                        if (braces != 0) {
                            out.write(next);
                            break;
                        }
                        out.write(92);
                        break;
                    }
                    case '(': 
                    case '\\': {
                        out.write(next);
                        break;
                    }
                    case '\n': 
                    case '\r': {
                        c2 = this.source.read();
                        while (this.isEOL(c2) && c2 != -1) {
                            c2 = this.source.read();
                        }
                        nextc = c2;
                        break;
                    }
                    case '0': 
                    case '1': 
                    case '2': 
                    case '3': 
                    case '4': 
                    case '5': 
                    case '6': 
                    case '7': {
                        StringBuilder octal = new StringBuilder();
                        octal.append(next);
                        c2 = this.source.read();
                        char digit = (char)c2;
                        if (digit >= '0' && digit <= '7') {
                            octal.append(digit);
                            c2 = this.source.read();
                            digit = (char)c2;
                            if (digit >= '0' && digit <= '7') {
                                octal.append(digit);
                            } else {
                                nextc = c2;
                            }
                        } else {
                            nextc = c2;
                        }
                        int character = 0;
                        try {
                            character = Integer.parseInt(octal.toString(), 8);
                        }
                        catch (NumberFormatException e2) {
                            throw new IOException("Error: Expected octal character, actual='" + octal + "'", e2);
                        }
                        out.write(character);
                        break;
                    }
                    default: {
                        out.write(next);
                        break;
                    }
                }
            } else {
                out.write(ch);
            }
            if (nextc != -2) {
                c2 = nextc;
                continue;
            }
            c2 = this.source.read();
        }
        if (c2 != -1) {
            this.source.rewind(1);
        }
        return new COSString(out.toByteArray());
    }

    private COSString parseCOSHexString() throws IOException {
        StringBuilder sBuf;
        block6: {
            int c2;
            sBuf = new StringBuilder();
            while (true) {
                if (BaseParser.isHexDigit((char)(c2 = this.source.read()))) {
                    sBuf.append((char)c2);
                    continue;
                }
                if (c2 == 62) break block6;
                if (c2 < 0) {
                    throw new IOException("Missing closing bracket for hex string. Reached EOS.");
                }
                if (c2 != 32 && c2 != 10 && c2 != 9 && c2 != 13 && c2 != 8 && c2 != 12) break;
            }
            if (sBuf.length() % 2 != 0) {
                sBuf.deleteCharAt(sBuf.length() - 1);
            }
            while ((c2 = this.source.read()) != 62 && c2 >= 0) {
            }
            if (c2 < 0) {
                throw new IOException("Missing closing bracket for hex string. Reached EOS.");
            }
        }
        return COSString.parseHex(sBuf.toString());
    }

    protected COSArray parseCOSArray() throws IOException {
        int i2;
        long startPosition = this.source.getPosition();
        this.readExpectedChar('[');
        COSArray po = new COSArray();
        this.skipSpaces();
        while ((i2 = this.source.peek()) > 0 && (char)i2 != ']') {
            COSBase pbo = this.parseDirObject();
            if (pbo instanceof COSObject) {
                pbo = null;
                if (po.size() > 1 && po.get(po.size() - 1) instanceof COSInteger) {
                    COSInteger genNumber = (COSInteger)po.remove(po.size() - 1);
                    if (po.size() > 0 && po.get(po.size() - 1) instanceof COSInteger) {
                        COSInteger number = (COSInteger)po.remove(po.size() - 1);
                        if (number.longValue() >= 0L && genNumber.intValue() >= 0) {
                            COSObjectKey key = this.getObjectKey(number.longValue(), genNumber.intValue());
                            pbo = this.getObjectFromPool(key);
                        } else {
                            LOG.warn("Invalid value(s) for an object key " + number.longValue() + " " + genNumber.intValue());
                        }
                    }
                }
            }
            if (pbo == null) {
                LOG.warn("Corrupt array element at offset " + this.source.getPosition() + ", start offset: " + startPosition);
                String isThisTheEnd = this.readString();
                if (isThisTheEnd.isEmpty() && this.source.peek() == 91) {
                    return po;
                }
                this.source.rewind(isThisTheEnd.getBytes(StandardCharsets.ISO_8859_1).length);
                if (ENDOBJ_STRING.equals(isThisTheEnd) || ENDSTREAM_STRING.equals(isThisTheEnd)) {
                    return po;
                }
            } else {
                po.add(pbo);
            }
            this.skipSpaces();
        }
        this.source.read();
        this.skipSpaces();
        return po;
    }

    protected boolean isEndOfName(int ch) {
        return ch == 32 || ch == 13 || ch == 10 || ch == 9 || ch == 62 || ch == 60 || ch == 91 || ch == 47 || ch == 93 || ch == 41 || ch == 40 || ch == 0 || ch == 12 || ch == 37;
    }

    protected COSName parseCOSName() throws IOException {
        byte[] bytes;
        this.readExpectedChar('/');
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int c2 = this.source.read();
        while (c2 != -1) {
            int ch = c2;
            if (ch == 35) {
                int ch1 = this.source.read();
                int ch2 = this.source.read();
                if (BaseParser.isHexDigit((char)ch1) && BaseParser.isHexDigit((char)ch2)) {
                    String hex = Character.toString((char)ch1) + (char)ch2;
                    try {
                        buffer.write(Integer.parseInt(hex, 16));
                    }
                    catch (NumberFormatException e2) {
                        throw new IOException("Error: expected hex digit, actual='" + hex + "'", e2);
                    }
                    c2 = this.source.read();
                    continue;
                }
                if (ch2 == -1 || ch1 == -1) {
                    LOG.error("Premature EOF in BaseParser#parseCOSName");
                    c2 = -1;
                    break;
                }
                this.source.rewind(1);
                c2 = ch1;
                buffer.write(ch);
                continue;
            }
            if (this.isEndOfName(ch)) break;
            buffer.write(ch);
            c2 = this.source.read();
        }
        if (c2 != -1) {
            this.source.rewind(1);
        }
        String string = this.isValidUTF8(bytes = buffer.toByteArray()) ? new String(bytes, StandardCharsets.UTF_8) : new String(bytes, Charset.forName("Windows-1252"));
        return COSName.getPDFName(string);
    }

    private boolean isValidUTF8(byte[] input) {
        try {
            this.utf8Decoder.decode(ByteBuffer.wrap(input));
            return true;
        }
        catch (CharacterCodingException e2) {
            LOG.debug("Character could not be decoded using StandardCharsets.UTF_8 - returning false", e2);
            return false;
        }
    }

    protected COSBase parseDirObject() throws IOException {
        this.skipSpaces();
        char c2 = (char)this.source.peek();
        switch (c2) {
            case '<': {
                this.source.read();
                c2 = (char)this.source.peek();
                this.source.rewind(1);
                return c2 == '<' ? this.parseCOSDictionary(true) : this.parseCOSString();
            }
            case '[': {
                return this.parseCOSArray();
            }
            case '(': {
                return this.parseCOSString();
            }
            case '/': {
                return this.parseCOSName();
            }
            case 'n': {
                this.readExpectedString(NULL, false);
                return COSNull.NULL;
            }
            case 't': {
                this.readExpectedString(TRUE, false);
                return COSBoolean.TRUE;
            }
            case 'f': {
                this.readExpectedString(FALSE, false);
                return COSBoolean.FALSE;
            }
            case 'R': {
                this.source.read();
                return new COSObject(null);
            }
            case '\uffff': {
                return null;
            }
        }
        if (Character.isDigit(c2) || c2 == '-' || c2 == '+' || c2 == '.') {
            return this.parseCOSNumber();
        }
        long startOffset = this.source.getPosition();
        String badString = this.readString();
        if (badString.isEmpty()) {
            int peek = this.source.peek();
            throw new IOException("Unknown dir object c='" + c2 + "' cInt=" + c2 + " peek='" + (char)peek + "' peekInt=" + peek + " at offset " + this.source.getPosition() + " (start offset: " + startOffset + ")");
        }
        if (!ENDOBJ_STRING.equals(badString) && !ENDSTREAM_STRING.equals(badString)) {
            LOG.warn("Skipped unexpected dir object = '" + badString + "' at offset " + this.source.getPosition() + " (start offset: " + startOffset + ")");
            return this instanceof PDFStreamParser ? null : COSNull.NULL;
        }
        this.source.rewind(badString.getBytes(StandardCharsets.ISO_8859_1).length);
        return null;
    }

    private COSNumber parseCOSNumber() throws IOException {
        StringBuilder buf = new StringBuilder();
        int ic = this.source.read();
        char c2 = (char)ic;
        while (Character.isDigit(c2) || c2 == '-' || c2 == '+' || c2 == '.' || c2 == 'E' || c2 == 'e') {
            buf.append(c2);
            ic = this.source.read();
            c2 = (char)ic;
        }
        if (ic != -1) {
            this.source.rewind(1);
        }
        return COSNumber.get(buf.toString());
    }

    protected String readString() throws IOException {
        this.skipSpaces();
        StringBuilder buffer = new StringBuilder();
        int c2 = this.source.read();
        while (!this.isEndOfName((char)c2) && c2 != -1) {
            buffer.append((char)c2);
            c2 = this.source.read();
        }
        if (c2 != -1) {
            this.source.rewind(1);
        }
        return buffer.toString();
    }

    protected final void readExpectedString(char[] expectedString, boolean skipSpaces) throws IOException {
        this.skipSpaces();
        for (char c2 : expectedString) {
            if (this.source.read() == c2) continue;
            throw new IOException("Expected string '" + new String(expectedString) + "' but missed at character '" + c2 + "' at offset " + this.source.getPosition());
        }
        this.skipSpaces();
    }

    protected void readExpectedChar(char ec) throws IOException {
        char c2 = (char)this.source.read();
        if (c2 != ec) {
            throw new IOException("expected='" + ec + "' actual='" + c2 + "' at offset " + this.source.getPosition());
        }
    }

    protected String readString(int length) throws IOException {
        this.skipSpaces();
        int c2 = this.source.read();
        StringBuilder buffer = new StringBuilder(length);
        while (!this.isWhitespace(c2) && !this.isClosing(c2) && c2 != -1 && buffer.length() < length && c2 != 91 && c2 != 60 && c2 != 40 && c2 != 47) {
            buffer.append((char)c2);
            c2 = this.source.read();
        }
        if (c2 != -1) {
            this.source.rewind(1);
        }
        return buffer.toString();
    }

    protected boolean isClosing() throws IOException {
        return this.isClosing(this.source.peek());
    }

    protected boolean isClosing(int c2) {
        return c2 == 93;
    }

    protected String readLine() throws IOException {
        int c2;
        if (this.source.isEOF()) {
            throw new IOException("Error: End-of-File, expected line at offset " + this.source.getPosition());
        }
        StringBuilder buffer = new StringBuilder(11);
        while ((c2 = this.source.read()) != -1 && !this.isEOL(c2)) {
            buffer.append((char)c2);
        }
        if (this.isCR(c2) && this.isLF(this.source.peek())) {
            this.source.read();
        }
        return buffer.toString();
    }

    protected boolean isEOL() throws IOException {
        return this.isEOL(this.source.peek());
    }

    protected boolean isEOF() throws IOException {
        return this.source.isEOF();
    }

    protected boolean isEOL(int c2) {
        return this.isLF(c2) || this.isCR(c2);
    }

    private boolean isLF(int c2) {
        return 10 == c2;
    }

    private boolean isCR(int c2) {
        return 13 == c2;
    }

    protected boolean isWhitespace() throws IOException {
        return this.isWhitespace(this.source.peek());
    }

    protected boolean isWhitespace(int c2) {
        return c2 == 0 || c2 == 9 || c2 == 12 || c2 == 10 || c2 == 13 || c2 == 32;
    }

    protected boolean isSpace() throws IOException {
        return this.isSpace(this.source.peek());
    }

    protected boolean isSpace(int c2) {
        return 32 == c2;
    }

    protected boolean isDigit() throws IOException {
        return BaseParser.isDigit(this.source.peek());
    }

    protected static boolean isDigit(int c2) {
        return c2 >= 48 && c2 <= 57;
    }

    protected void skipSpaces() throws IOException {
        int c2 = this.source.read();
        while (this.isWhitespace(c2) || c2 == 37) {
            if (c2 == 37) {
                c2 = this.source.read();
                while (!this.isEOL(c2) && c2 != -1) {
                    c2 = this.source.read();
                }
                continue;
            }
            c2 = this.source.read();
        }
        if (c2 != -1) {
            this.source.rewind(1);
        }
    }

    protected long readObjectNumber() throws IOException {
        long retval = this.readLong();
        if (retval < 0L || retval >= 10000000000L) {
            throw new IOException("Object Number '" + retval + "' has more than 10 digits or is negative");
        }
        return retval;
    }

    protected int readGenerationNumber() throws IOException {
        int retval = this.readInt();
        if (retval < 0 || (long)retval > 65535L) {
            throw new IOException("Generation Number '" + retval + "' has more than 5 digits");
        }
        return retval;
    }

    protected int readInt() throws IOException {
        this.skipSpaces();
        int retval = 0;
        StringBuilder intBuffer = this.readStringNumber();
        try {
            retval = Integer.parseInt(intBuffer.toString());
        }
        catch (NumberFormatException e2) {
            this.source.rewind(intBuffer.toString().getBytes(StandardCharsets.ISO_8859_1).length);
            throw new IOException("Error: Expected an integer type at offset " + this.source.getPosition() + ", instead got '" + intBuffer + "'", e2);
        }
        return retval;
    }

    protected long readLong() throws IOException {
        this.skipSpaces();
        long retval = 0L;
        StringBuilder longBuffer = this.readStringNumber();
        try {
            retval = Long.parseLong(longBuffer.toString());
        }
        catch (NumberFormatException e2) {
            this.source.rewind(longBuffer.toString().getBytes(StandardCharsets.ISO_8859_1).length);
            throw new IOException("Error: Expected a long type at offset " + this.source.getPosition() + ", instead got '" + longBuffer + "'", e2);
        }
        return retval;
    }

    protected final StringBuilder readStringNumber() throws IOException {
        int lastByte;
        StringBuilder buffer = new StringBuilder();
        while ((lastByte = this.source.read()) >= 48 && lastByte <= 57) {
            buffer.append((char)lastByte);
            if (buffer.length() <= MAX_LENGTH_LONG) continue;
            throw new IOException("Number '" + buffer + "' is getting too long, stop reading at offset " + this.source.getPosition());
        }
        if (lastByte != -1) {
            this.source.rewind(1);
        }
        return buffer;
    }
}

