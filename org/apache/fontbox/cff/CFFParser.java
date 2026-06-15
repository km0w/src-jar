/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.cff;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.fontbox.cff.CFFCIDFont;
import org.apache.fontbox.cff.CFFCharset;
import org.apache.fontbox.cff.CFFCharsetCID;
import org.apache.fontbox.cff.CFFCharsetType1;
import org.apache.fontbox.cff.CFFEncoding;
import org.apache.fontbox.cff.CFFExpertCharset;
import org.apache.fontbox.cff.CFFExpertEncoding;
import org.apache.fontbox.cff.CFFExpertSubsetCharset;
import org.apache.fontbox.cff.CFFFont;
import org.apache.fontbox.cff.CFFISOAdobeCharset;
import org.apache.fontbox.cff.CFFOperator;
import org.apache.fontbox.cff.CFFStandardEncoding;
import org.apache.fontbox.cff.CFFStandardString;
import org.apache.fontbox.cff.CFFType1Font;
import org.apache.fontbox.cff.DataInput;
import org.apache.fontbox.cff.DataInputByteArray;
import org.apache.fontbox.cff.DataInputRandomAccessRead;
import org.apache.fontbox.cff.EmbeddedCharset;
import org.apache.fontbox.cff.FDSelect;
import org.apache.pdfbox.io.RandomAccessRead;

public class CFFParser {
    private static final Log LOG = LogFactory.getLog(CFFParser.class);
    private static final String TAG_OTTO = "OTTO";
    private static final String TAG_TTCF = "ttcf";
    private static final String TAG_TTFONLY = "\u0000\u0001\u0000\u0000";
    private String[] stringIndex = null;
    private ByteSource source;
    private String debugFontName;

    public List<CFFFont> parse(byte[] bytes, ByteSource source2) throws IOException {
        this.source = source2;
        return this.parse(new DataInputByteArray(bytes));
    }

    public List<CFFFont> parse(RandomAccessRead randomAccessRead) throws IOException {
        int amountRead;
        byte[] bytes = new byte[(int)randomAccessRead.length()];
        randomAccessRead.seek(0L);
        int remainingBytes = bytes.length;
        while ((amountRead = randomAccessRead.read(bytes, bytes.length - remainingBytes, remainingBytes)) > 0) {
            remainingBytes -= amountRead;
        }
        randomAccessRead.seek(0L);
        this.source = new CFFBytesource(bytes);
        return this.parse(new DataInputRandomAccessRead(randomAccessRead));
    }

    private List<CFFFont> parse(DataInput input) throws IOException {
        String firstTag;
        switch (firstTag = CFFParser.readTagName(input)) {
            case "OTTO": {
                input = this.createTaggedCFFDataInput(input);
                break;
            }
            case "ttcf": {
                throw new IOException("True Type Collection fonts are not supported.");
            }
            case "\u0000\u0001\u0000\u0000": {
                throw new IOException("OpenType fonts containing a true type font are not supported.");
            }
            default: {
                input.setPosition(0);
            }
        }
        Header header = CFFParser.readHeader(input);
        String[] nameIndex = CFFParser.readStringIndexData(input);
        if (nameIndex.length == 0) {
            throw new IOException("Name index missing in CFF font");
        }
        byte[][] topDictIndex = CFFParser.readIndexData(input);
        if (topDictIndex.length == 0) {
            throw new IOException("Top DICT INDEX missing in CFF font");
        }
        this.stringIndex = CFFParser.readStringIndexData(input);
        byte[][] globalSubrIndex = CFFParser.readIndexData(input);
        ArrayList<CFFFont> fonts = new ArrayList<CFFFont>(nameIndex.length);
        for (int i2 = 0; i2 < nameIndex.length; ++i2) {
            CFFFont font = this.parseFont(input, nameIndex[i2], topDictIndex[i2]);
            font.setGlobalSubrIndex(globalSubrIndex);
            font.setData(this.source);
            fonts.add(font);
        }
        return fonts;
    }

    private DataInput createTaggedCFFDataInput(DataInput input) throws IOException {
        int numTables = input.readShort();
        short searchRange = input.readShort();
        short entrySelector = input.readShort();
        short rangeShift = input.readShort();
        for (int q = 0; q < numTables; ++q) {
            String tagName = CFFParser.readTagName(input);
            long checksum = CFFParser.readLong(input);
            long offset = CFFParser.readLong(input);
            long length = CFFParser.readLong(input);
            if (!"CFF ".equals(tagName)) continue;
            input.setPosition((int)offset);
            byte[] bytes2 = input.readBytes((int)length);
            return new DataInputByteArray(bytes2);
        }
        throw new IOException("CFF tag not found in this OpenType font.");
    }

    private static String readTagName(DataInput input) throws IOException {
        byte[] b2 = input.readBytes(4);
        return new String(b2, StandardCharsets.ISO_8859_1);
    }

    private static long readLong(DataInput input) throws IOException {
        return input.readUnsignedShort() << 16 | input.readUnsignedShort();
    }

    private static int readOffSize(DataInput input) throws IOException {
        int offSize = input.readUnsignedByte();
        if (offSize < 1 || offSize > 4) {
            throw new IOException("Illegal (< 1 or > 4) offSize value " + offSize + " in CFF font at position " + (input.getPosition() - 1));
        }
        return offSize;
    }

    private static Header readHeader(DataInput input) throws IOException {
        int major = input.readUnsignedByte();
        int minor = input.readUnsignedByte();
        int hdrSize = input.readUnsignedByte();
        int offSize = CFFParser.readOffSize(input);
        return new Header(major, minor, hdrSize, offSize);
    }

    private static int[] readIndexDataOffsets(DataInput input) throws IOException {
        int count2 = input.readUnsignedShort();
        if (count2 == 0) {
            return new int[0];
        }
        int offSize = CFFParser.readOffSize(input);
        int[] offsets = new int[count2 + 1];
        for (int i2 = 0; i2 <= count2; ++i2) {
            int offset = input.readOffset(offSize);
            if (offset > input.length()) {
                throw new IOException("illegal offset value " + offset + " in CFF font");
            }
            offsets[i2] = offset;
        }
        return offsets;
    }

    private static byte[][] readIndexData(DataInput input) throws IOException {
        int[] offsets = CFFParser.readIndexDataOffsets(input);
        if (offsets.length == 0) {
            return new byte[0][];
        }
        int count2 = offsets.length - 1;
        byte[][] indexDataValues = new byte[count2][];
        for (int i2 = 0; i2 < count2; ++i2) {
            int length = offsets[i2 + 1] - offsets[i2];
            indexDataValues[i2] = input.readBytes(length);
        }
        return indexDataValues;
    }

    private static String[] readStringIndexData(DataInput input) throws IOException {
        int[] offsets = CFFParser.readIndexDataOffsets(input);
        if (offsets.length == 0) {
            return new String[0];
        }
        int count2 = offsets.length - 1;
        String[] indexDataValues = new String[count2];
        for (int i2 = 0; i2 < count2; ++i2) {
            int length = offsets[i2 + 1] - offsets[i2];
            if (length < 0) {
                throw new IOException("Negative index data length + " + length + " at " + i2 + ": offsets[" + (i2 + 1) + "]=" + offsets[i2 + 1] + ", offsets[" + i2 + "]=" + offsets[i2]);
            }
            indexDataValues[i2] = new String(input.readBytes(length), StandardCharsets.ISO_8859_1);
        }
        return indexDataValues;
    }

    private static DictData readDictData(DataInput input) throws IOException {
        DictData dict = new DictData();
        while (input.hasRemaining()) {
            dict.add(CFFParser.readEntry(input));
        }
        return dict;
    }

    private static DictData readDictData(DataInput input, int offset, int dictSize) throws IOException {
        DictData dict = new DictData();
        if (dictSize > 0) {
            input.setPosition(offset);
            int endPosition = offset + dictSize;
            while (input.getPosition() < endPosition) {
                dict.add(CFFParser.readEntry(input));
            }
        }
        return dict;
    }

    private static DictData.Entry readEntry(DataInput input) throws IOException {
        int b0;
        DictData.Entry entry;
        block3: {
            entry = new DictData.Entry();
            while (true) {
                if ((b0 = input.readUnsignedByte()) >= 0 && b0 <= 21) break block3;
                if (b0 == 28 || b0 == 29) {
                    entry.addOperand(CFFParser.readIntegerNumber(input, b0));
                    continue;
                }
                if (b0 == 30) {
                    entry.addOperand(CFFParser.readRealNumber(input));
                    continue;
                }
                if (b0 < 32 || b0 > 254) break;
                entry.addOperand(CFFParser.readIntegerNumber(input, b0));
            }
            throw new IOException("invalid DICT data b0 byte: " + b0);
        }
        entry.operatorName = CFFParser.readOperator(input, b0);
        return entry;
    }

    private static String readOperator(DataInput input, int b0) throws IOException {
        if (b0 == 12) {
            int b1 = input.readUnsignedByte();
            return CFFOperator.getOperator(b0, b1);
        }
        return CFFOperator.getOperator(b0);
    }

    private static Integer readIntegerNumber(DataInput input, int b0) throws IOException {
        if (b0 == 28) {
            return input.readShort();
        }
        if (b0 == 29) {
            return input.readInt();
        }
        if (b0 >= 32 && b0 <= 246) {
            return b0 - 139;
        }
        if (b0 >= 247 && b0 <= 250) {
            int b1 = input.readUnsignedByte();
            return (b0 - 247) * 256 + b1 + 108;
        }
        if (b0 >= 251 && b0 <= 254) {
            int b1 = input.readUnsignedByte();
            return -(b0 - 251) * 256 - b1 - 108;
        }
        throw new IllegalArgumentException();
    }

    private static Double readRealNumber(DataInput input) throws IOException {
        StringBuilder sb = new StringBuilder();
        boolean done = false;
        boolean exponentMissing = false;
        boolean hasExponent = false;
        int[] nibbles = new int[2];
        while (!done) {
            int b2 = input.readUnsignedByte();
            nibbles[0] = b2 / 16;
            nibbles[1] = b2 % 16;
            block12: for (int nibble : nibbles) {
                switch (nibble) {
                    case 0: 
                    case 1: 
                    case 2: 
                    case 3: 
                    case 4: 
                    case 5: 
                    case 6: 
                    case 7: 
                    case 8: 
                    case 9: {
                        sb.append(nibble);
                        exponentMissing = false;
                        continue block12;
                    }
                    case 10: {
                        sb.append('.');
                        continue block12;
                    }
                    case 11: {
                        if (hasExponent) {
                            LOG.warn("duplicate 'E' ignored after " + sb);
                            continue block12;
                        }
                        sb.append('E');
                        exponentMissing = true;
                        hasExponent = true;
                        continue block12;
                    }
                    case 12: {
                        if (hasExponent) {
                            LOG.warn("duplicate 'E-' ignored after " + sb);
                            continue block12;
                        }
                        sb.append("E-");
                        exponentMissing = true;
                        hasExponent = true;
                        continue block12;
                    }
                    case 13: {
                        continue block12;
                    }
                    case 14: {
                        sb.append('-');
                        continue block12;
                    }
                    case 15: {
                        done = true;
                        continue block12;
                    }
                    default: {
                        throw new IllegalArgumentException("illegal nibble " + nibble);
                    }
                }
            }
        }
        if (exponentMissing) {
            sb.append('0');
        }
        if (sb.length() == 0) {
            return 0.0;
        }
        try {
            return Double.valueOf(sb.toString());
        }
        catch (NumberFormatException ex) {
            throw new IOException(ex);
        }
    }

    private CFFFont parseFont(DataInput input, String name, byte[] topDictIndex) throws IOException {
        CFFCharset charset;
        CFFFont font;
        boolean isCIDFont;
        DataInputByteArray topDictInput = new DataInputByteArray(topDictIndex);
        DictData topDict = CFFParser.readDictData(topDictInput);
        DictData.Entry syntheticBaseEntry = topDict.getEntry("SyntheticBase");
        if (syntheticBaseEntry != null) {
            throw new IOException("Synthetic Fonts are not supported");
        }
        boolean bl = isCIDFont = topDict.getEntry("ROS") != null;
        if (isCIDFont) {
            CFFCIDFont cffCIDFont = new CFFCIDFont();
            DictData.Entry rosEntry = topDict.getEntry("ROS");
            if (rosEntry == null || rosEntry.size() < 3) {
                throw new IOException("ROS entry must have 3 elements");
            }
            cffCIDFont.setRegistry(this.readString(rosEntry.getNumber(0).intValue()));
            cffCIDFont.setOrdering(this.readString(rosEntry.getNumber(1).intValue()));
            cffCIDFont.setSupplement(rosEntry.getNumber(2).intValue());
            font = cffCIDFont;
        } else {
            font = new CFFType1Font();
        }
        this.debugFontName = name;
        font.setName(name);
        font.addValueToTopDict("version", this.getString(topDict, "version"));
        font.addValueToTopDict("Notice", this.getString(topDict, "Notice"));
        font.addValueToTopDict("Copyright", this.getString(topDict, "Copyright"));
        font.addValueToTopDict("FullName", this.getString(topDict, "FullName"));
        font.addValueToTopDict("FamilyName", this.getString(topDict, "FamilyName"));
        font.addValueToTopDict("Weight", this.getString(topDict, "Weight"));
        font.addValueToTopDict("isFixedPitch", topDict.getBoolean("isFixedPitch", false));
        font.addValueToTopDict("ItalicAngle", topDict.getNumber("ItalicAngle", 0));
        font.addValueToTopDict("UnderlinePosition", topDict.getNumber("UnderlinePosition", -100));
        font.addValueToTopDict("UnderlineThickness", topDict.getNumber("UnderlineThickness", 50));
        font.addValueToTopDict("PaintType", topDict.getNumber("PaintType", 0));
        font.addValueToTopDict("CharstringType", topDict.getNumber("CharstringType", 2));
        font.addValueToTopDict("FontMatrix", topDict.getArray("FontMatrix", Arrays.asList(0.001, 0.0, 0.0, 0.001, 0.0, 0.0)));
        font.addValueToTopDict("UniqueID", topDict.getNumber("UniqueID", null));
        font.addValueToTopDict("FontBBox", topDict.getArray("FontBBox", Arrays.asList(0, 0, 0, 0)));
        font.addValueToTopDict("StrokeWidth", topDict.getNumber("StrokeWidth", 0));
        font.addValueToTopDict("XUID", topDict.getArray("XUID", null));
        DictData.Entry charStringsEntry = topDict.getEntry("CharStrings");
        if (charStringsEntry == null || !charStringsEntry.hasOperands()) {
            throw new IOException("CharStrings is missing or empty");
        }
        int charStringsOffset = charStringsEntry.getNumber(0).intValue();
        input.setPosition(charStringsOffset);
        byte[][] charStringsIndex = CFFParser.readIndexData(input);
        DictData.Entry charsetEntry = topDict.getEntry("charset");
        if (charsetEntry != null && charsetEntry.hasOperands()) {
            int charsetId = charsetEntry.getNumber(0).intValue();
            if (!isCIDFont && charsetId == 0) {
                charset = CFFISOAdobeCharset.getInstance();
            } else if (!isCIDFont && charsetId == 1) {
                charset = CFFExpertCharset.getInstance();
            } else if (!isCIDFont && charsetId == 2) {
                charset = CFFExpertSubsetCharset.getInstance();
            } else if (charStringsIndex.length > 0) {
                input.setPosition(charsetId);
                charset = this.readCharset(input, charStringsIndex.length, isCIDFont);
            } else {
                LOG.debug("Couldn't read CharStrings index - returning empty charset instead");
                charset = new EmptyCharsetType1();
            }
        } else {
            charset = isCIDFont ? new EmptyCharsetCID(charStringsIndex.length) : CFFISOAdobeCharset.getInstance();
        }
        font.setCharset(charset);
        font.charStrings = charStringsIndex;
        if (isCIDFont) {
            List<Number> matrix;
            int numEntries = 0;
            if (charStringsIndex.length == 0) {
                LOG.debug("Couldn't read CharStrings index - parsing CIDFontDicts with number of char strings set to 0");
            } else {
                numEntries = charStringsIndex.length;
            }
            this.parseCIDFontDicts(input, topDict, (CFFCIDFont)font, numEntries);
            List privMatrix = null;
            List<Map<String, Object>> fontDicts = ((CFFCIDFont)font).getFontDicts();
            if (!fontDicts.isEmpty() && fontDicts.get(0).containsKey("FontMatrix")) {
                privMatrix = (List)fontDicts.get(0).get("FontMatrix");
            }
            if ((matrix = topDict.getArray("FontMatrix", null)) == null) {
                if (privMatrix != null) {
                    font.addValueToTopDict("FontMatrix", privMatrix);
                } else {
                    font.addValueToTopDict("FontMatrix", topDict.getArray("FontMatrix", Arrays.asList(0.001, 0.0, 0.0, 0.001, 0.0, 0.0)));
                }
            } else if (privMatrix != null) {
                this.concatenateMatrix(matrix, privMatrix);
            }
        } else {
            this.parseType1Dicts(input, topDict, (CFFType1Font)font, charset);
        }
        return font;
    }

    private void concatenateMatrix(List<Number> matrixDest, List<Number> matrixConcat) {
        double a1 = matrixDest.get(0).doubleValue();
        double b1 = matrixDest.get(1).doubleValue();
        double c1 = matrixDest.get(2).doubleValue();
        double d1 = matrixDest.get(3).doubleValue();
        double x1 = matrixDest.get(4).doubleValue();
        double y1 = matrixDest.get(5).doubleValue();
        double a2 = matrixConcat.get(0).doubleValue();
        double b2 = matrixConcat.get(1).doubleValue();
        double c2 = matrixConcat.get(2).doubleValue();
        double d2 = matrixConcat.get(3).doubleValue();
        double x2 = matrixConcat.get(4).doubleValue();
        double y2 = matrixConcat.get(5).doubleValue();
        matrixDest.set(0, a1 * a2 + b1 * c2);
        matrixDest.set(1, a1 * b2 + b1 * d1);
        matrixDest.set(2, c1 * a2 + d1 * c2);
        matrixDest.set(3, c1 * b2 + d1 * d2);
        matrixDest.set(4, x1 * a2 + y1 * c2 + x2);
        matrixDest.set(5, x1 * b2 + y1 * d2 + y2);
    }

    private void parseCIDFontDicts(DataInput input, DictData topDict, CFFCIDFont font, int nrOfcharStrings) throws IOException {
        DictData.Entry fdArrayEntry = topDict.getEntry("FDArray");
        if (fdArrayEntry == null || !fdArrayEntry.hasOperands()) {
            throw new IOException("FDArray is missing for a CIDKeyed Font.");
        }
        int fontDictOffset = fdArrayEntry.getNumber(0).intValue();
        input.setPosition(fontDictOffset);
        byte[][] fdIndex = CFFParser.readIndexData(input);
        if (fdIndex.length == 0) {
            throw new IOException("Font dict index is missing for a CIDKeyed Font");
        }
        LinkedList<Map<String, Object>> privateDictionaries = new LinkedList<Map<String, Object>>();
        LinkedList<Map<String, Object>> fontDictionaries = new LinkedList<Map<String, Object>>();
        for (byte[] bytes : fdIndex) {
            DataInputByteArray fontDictInput = new DataInputByteArray(bytes);
            DictData fontDict = CFFParser.readDictData(fontDictInput);
            DictData.Entry privateEntry = fontDict.getEntry("Private");
            if (privateEntry == null || privateEntry.size() < 2) {
                throw new IOException("Font DICT invalid without \"Private\" entry");
            }
            LinkedHashMap<String, Object> fontDictMap = new LinkedHashMap<String, Object>(4);
            fontDictMap.put("FontName", this.getString(fontDict, "FontName"));
            fontDictMap.put("FontType", fontDict.getNumber("FontType", 0));
            fontDictMap.put("FontBBox", fontDict.getArray("FontBBox", null));
            fontDictMap.put("FontMatrix", fontDict.getArray("FontMatrix", null));
            fontDictionaries.add(fontDictMap);
            int privateOffset = privateEntry.getNumber(1).intValue();
            int privateSize = privateEntry.getNumber(0).intValue();
            DictData privateDict = CFFParser.readDictData(input, privateOffset, privateSize);
            Map<String, Object> privDict = this.readPrivateDict(privateDict);
            privateDictionaries.add(privDict);
            Number localSubrOffset = privateDict.getNumber("Subrs", 0);
            if (!(localSubrOffset instanceof Integer) || (Integer)localSubrOffset <= 0) continue;
            input.setPosition(privateOffset + (Integer)localSubrOffset);
            privDict.put("Subrs", CFFParser.readIndexData(input));
        }
        DictData.Entry fdSelectEntry = topDict.getEntry("FDSelect");
        if (fdSelectEntry == null || !fdSelectEntry.hasOperands()) {
            throw new IOException("FDSelect is missing or empty");
        }
        int fdSelectPos = fdSelectEntry.getNumber(0).intValue();
        input.setPosition(fdSelectPos);
        FDSelect fdSelect = CFFParser.readFDSelect(input, nrOfcharStrings);
        font.setFontDict(fontDictionaries);
        font.setPrivDict(privateDictionaries);
        font.setFdSelect(fdSelect);
    }

    private Map<String, Object> readPrivateDict(DictData privateDict) {
        LinkedHashMap<String, Object> privDict = new LinkedHashMap<String, Object>(17);
        privDict.put("BlueValues", privateDict.getDelta("BlueValues", null));
        privDict.put("OtherBlues", privateDict.getDelta("OtherBlues", null));
        privDict.put("FamilyBlues", privateDict.getDelta("FamilyBlues", null));
        privDict.put("FamilyOtherBlues", privateDict.getDelta("FamilyOtherBlues", null));
        privDict.put("BlueScale", privateDict.getNumber("BlueScale", 0.039625));
        privDict.put("BlueShift", privateDict.getNumber("BlueShift", 7));
        privDict.put("BlueFuzz", privateDict.getNumber("BlueFuzz", 1));
        privDict.put("StdHW", privateDict.getNumber("StdHW", null));
        privDict.put("StdVW", privateDict.getNumber("StdVW", null));
        privDict.put("StemSnapH", privateDict.getDelta("StemSnapH", null));
        privDict.put("StemSnapV", privateDict.getDelta("StemSnapV", null));
        privDict.put("ForceBold", privateDict.getBoolean("ForceBold", false));
        privDict.put("LanguageGroup", privateDict.getNumber("LanguageGroup", 0));
        privDict.put("ExpansionFactor", privateDict.getNumber("ExpansionFactor", 0.06));
        privDict.put("initialRandomSeed", privateDict.getNumber("initialRandomSeed", 0));
        privDict.put("defaultWidthX", privateDict.getNumber("defaultWidthX", 0));
        privDict.put("nominalWidthX", privateDict.getNumber("nominalWidthX", 0));
        return privDict;
    }

    private void parseType1Dicts(DataInput input, DictData topDict, CFFType1Font font, CFFCharset charset) throws IOException {
        CFFEncoding encoding;
        DictData.Entry encodingEntry = topDict.getEntry("Encoding");
        int encodingId = encodingEntry != null && encodingEntry.hasOperands() ? encodingEntry.getNumber(0).intValue() : 0;
        switch (encodingId) {
            case 0: {
                encoding = CFFStandardEncoding.getInstance();
                break;
            }
            case 1: {
                encoding = CFFExpertEncoding.getInstance();
                break;
            }
            default: {
                input.setPosition(encodingId);
                encoding = this.readEncoding(input, charset);
            }
        }
        font.setEncoding(encoding);
        DictData.Entry privateEntry = topDict.getEntry("Private");
        if (privateEntry == null || privateEntry.size() < 2) {
            throw new IOException("Private dictionary entry missing for font " + font.getName());
        }
        int privateOffset = privateEntry.getNumber(1).intValue();
        int privateSize = privateEntry.getNumber(0).intValue();
        DictData privateDict = CFFParser.readDictData(input, privateOffset, privateSize);
        Map<String, Object> privDict = this.readPrivateDict(privateDict);
        privDict.forEach(font::addToPrivateDict);
        Number localSubrOffset = privateDict.getNumber("Subrs", 0);
        if (localSubrOffset instanceof Integer && (Integer)localSubrOffset > 0) {
            input.setPosition(privateOffset + (Integer)localSubrOffset);
            font.addToPrivateDict("Subrs", CFFParser.readIndexData(input));
        }
    }

    private String readString(int index) throws IOException {
        if (index < 0) {
            throw new IOException("Invalid negative index when reading a string");
        }
        if (index <= 390) {
            return CFFStandardString.getName(index);
        }
        if (this.stringIndex != null && index - 391 < this.stringIndex.length) {
            return this.stringIndex[index - 391];
        }
        return "SID" + index;
    }

    private String getString(DictData dict, String name) throws IOException {
        DictData.Entry entry = dict.getEntry(name);
        return entry != null && entry.hasOperands() ? this.readString(entry.getNumber(0).intValue()) : null;
    }

    private CFFEncoding readEncoding(DataInput dataInput, CFFCharset charset) throws IOException {
        int format = dataInput.readUnsignedByte();
        int baseFormat = format & 0x7F;
        switch (baseFormat) {
            case 0: {
                return this.readFormat0Encoding(dataInput, charset, format);
            }
            case 1: {
                return this.readFormat1Encoding(dataInput, charset, format);
            }
        }
        throw new IOException("Invalid encoding base format " + baseFormat);
    }

    private Format0Encoding readFormat0Encoding(DataInput dataInput, CFFCharset charset, int format) throws IOException {
        Format0Encoding encoding = new Format0Encoding(dataInput.readUnsignedByte());
        encoding.add(0, 0, ".notdef");
        for (int gid = 1; gid <= encoding.nCodes; ++gid) {
            int code = dataInput.readUnsignedByte();
            int sid = charset.getSIDForGID(gid);
            encoding.add(code, sid, this.readString(sid));
        }
        if ((format & 0x80) != 0) {
            this.readSupplement(dataInput, encoding);
        }
        return encoding;
    }

    private Format1Encoding readFormat1Encoding(DataInput dataInput, CFFCharset charset, int format) throws IOException {
        Format1Encoding encoding = new Format1Encoding(dataInput.readUnsignedByte());
        encoding.add(0, 0, ".notdef");
        int gid = 1;
        for (int i2 = 0; i2 < encoding.nRanges; ++i2) {
            int rangeFirst = dataInput.readUnsignedByte();
            int rangeLeft = dataInput.readUnsignedByte();
            for (int j = 0; j <= rangeLeft; ++j) {
                int sid = charset.getSIDForGID(gid);
                encoding.add(rangeFirst + j, sid, this.readString(sid));
                ++gid;
            }
        }
        if ((format & 0x80) != 0) {
            this.readSupplement(dataInput, encoding);
        }
        return encoding;
    }

    private void readSupplement(DataInput dataInput, CFFBuiltInEncoding encoding) throws IOException {
        int nSups = dataInput.readUnsignedByte();
        CFFBuiltInEncoding.access$1002(encoding, new CFFBuiltInEncoding.Supplement[nSups]);
        for (int i2 = 0; i2 < nSups; ++i2) {
            int code = dataInput.readUnsignedByte();
            int sid = dataInput.readUnsignedShort();
            ((CFFBuiltInEncoding)encoding).supplement[i2] = new CFFBuiltInEncoding.Supplement(code, sid, this.readString(sid));
            encoding.add(encoding.supplement[i2]);
        }
    }

    private static FDSelect readFDSelect(DataInput dataInput, int nGlyphs) throws IOException {
        int format = dataInput.readUnsignedByte();
        switch (format) {
            case 0: {
                return CFFParser.readFormat0FDSelect(dataInput, nGlyphs);
            }
            case 3: {
                return CFFParser.readFormat3FDSelect(dataInput);
            }
        }
        throw new IllegalArgumentException();
    }

    private static Format0FDSelect readFormat0FDSelect(DataInput dataInput, int nGlyphs) throws IOException {
        int[] fds = new int[nGlyphs];
        for (int i2 = 0; i2 < nGlyphs; ++i2) {
            fds[i2] = dataInput.readUnsignedByte();
        }
        return new Format0FDSelect(fds);
    }

    private static Format3FDSelect readFormat3FDSelect(DataInput dataInput) throws IOException {
        int nbRanges = dataInput.readUnsignedShort();
        Range3[] range3 = new Range3[nbRanges];
        for (int i2 = 0; i2 < nbRanges; ++i2) {
            range3[i2] = new Range3(dataInput.readUnsignedShort(), dataInput.readUnsignedByte());
        }
        return new Format3FDSelect(range3, dataInput.readUnsignedShort());
    }

    private CFFCharset readCharset(DataInput dataInput, int nGlyphs, boolean isCIDFont) throws IOException {
        int format = dataInput.readUnsignedByte();
        switch (format) {
            case 0: {
                return this.readFormat0Charset(dataInput, nGlyphs, isCIDFont);
            }
            case 1: {
                return this.readFormat1Charset(dataInput, nGlyphs, isCIDFont);
            }
            case 2: {
                return this.readFormat2Charset(dataInput, nGlyphs, isCIDFont);
            }
        }
        throw new IOException("Incorrect charset format " + format);
    }

    private Format0Charset readFormat0Charset(DataInput dataInput, int nGlyphs, boolean isCIDFont) throws IOException {
        Format0Charset charset = new Format0Charset(isCIDFont);
        if (isCIDFont) {
            charset.addCID(0, 0);
            for (int gid = 1; gid < nGlyphs; ++gid) {
                charset.addCID(gid, dataInput.readUnsignedShort());
            }
        } else {
            charset.addSID(0, 0, ".notdef");
            for (int gid = 1; gid < nGlyphs; ++gid) {
                int sid = dataInput.readUnsignedShort();
                charset.addSID(gid, sid, this.readString(sid));
            }
        }
        return charset;
    }

    private Format1Charset readFormat1Charset(DataInput dataInput, int nGlyphs, boolean isCIDFont) throws IOException {
        Format1Charset charset = new Format1Charset(isCIDFont);
        if (isCIDFont) {
            int rangeLeft;
            charset.addCID(0, 0);
            for (int gid = 1; gid < nGlyphs; gid += rangeLeft + 1) {
                int rangeFirst = dataInput.readUnsignedShort();
                rangeLeft = dataInput.readUnsignedByte();
                charset.addRangeMapping(new RangeMapping(gid, rangeFirst, rangeLeft));
            }
        } else {
            int rangeLeft;
            charset.addSID(0, 0, ".notdef");
            for (int gid = 1; gid < nGlyphs; gid += rangeLeft) {
                int rangeFirst = dataInput.readUnsignedShort();
                rangeLeft = dataInput.readUnsignedByte() + 1;
                for (int j = 0; j < rangeLeft; ++j) {
                    int sid = rangeFirst + j;
                    charset.addSID(gid + j, sid, this.readString(sid));
                }
            }
        }
        return charset;
    }

    private Format2Charset readFormat2Charset(DataInput dataInput, int nGlyphs, boolean isCIDFont) throws IOException {
        Format2Charset charset = new Format2Charset(isCIDFont);
        if (isCIDFont) {
            int nLeft;
            charset.addCID(0, 0);
            for (int gid = 1; gid < nGlyphs; gid += nLeft + 1) {
                int first2 = dataInput.readUnsignedShort();
                nLeft = dataInput.readUnsignedShort();
                charset.addRangeMapping(new RangeMapping(gid, first2, nLeft));
            }
        } else {
            int nLeft;
            charset.addSID(0, 0, ".notdef");
            for (int gid = 1; gid < nGlyphs; gid += nLeft) {
                int first3 = dataInput.readUnsignedShort();
                nLeft = dataInput.readUnsignedShort() + 1;
                for (int j = 0; j < nLeft; ++j) {
                    int sid = first3 + j;
                    charset.addSID(gid + j, sid, this.readString(sid));
                }
            }
        }
        return charset;
    }

    public String toString() {
        return this.getClass().getSimpleName() + "[" + this.debugFontName + "]";
    }

    private static class CFFBytesource
    implements ByteSource {
        private final byte[] bytes;

        CFFBytesource(byte[] bytes) {
            this.bytes = bytes;
        }

        @Override
        public byte[] getBytes() throws IOException {
            return this.bytes;
        }
    }

    private static final class RangeMapping {
        private final int startValue;
        private final int endValue;
        private final int startMappedValue;
        private final int endMappedValue;

        private RangeMapping(int startGID, int first2, int nLeft) {
            this.startValue = startGID;
            this.endValue = this.startValue + nLeft;
            this.startMappedValue = first2;
            this.endMappedValue = this.startMappedValue + nLeft;
        }

        boolean isInRange(int value) {
            return value >= this.startValue && value <= this.endValue;
        }

        boolean isInReverseRange(int value) {
            return value >= this.startMappedValue && value <= this.endMappedValue;
        }

        int mapValue(int value) {
            return this.isInRange(value) ? this.startMappedValue + (value - this.startValue) : 0;
        }

        int mapReverseValue(int value) {
            return this.isInReverseRange(value) ? this.startValue + (value - this.startMappedValue) : 0;
        }

        public String toString() {
            return this.getClass().getName() + "[start value=" + this.startValue + ", end value=" + this.endValue + ", start mapped-value=" + this.startMappedValue + ", end mapped-value=" + this.endMappedValue + "]";
        }
    }

    private static class Format2Charset
    extends EmbeddedCharset {
        private final List<RangeMapping> rangesCID2GID = new ArrayList<RangeMapping>();

        private Format2Charset(boolean isCIDFont) {
            super(isCIDFont);
        }

        public void addRangeMapping(RangeMapping rangeMapping) {
            this.rangesCID2GID.add(rangeMapping);
        }

        @Override
        public int getCIDForGID(int gid) {
            for (RangeMapping mapping : this.rangesCID2GID) {
                if (!mapping.isInRange(gid)) continue;
                return mapping.mapValue(gid);
            }
            return super.getCIDForGID(gid);
        }

        @Override
        public int getGIDForCID(int cid) {
            for (RangeMapping mapping : this.rangesCID2GID) {
                if (!mapping.isInReverseRange(cid)) continue;
                return mapping.mapReverseValue(cid);
            }
            return super.getGIDForCID(cid);
        }
    }

    private static class Format1Charset
    extends EmbeddedCharset {
        private final List<RangeMapping> rangesCID2GID = new ArrayList<RangeMapping>();

        private Format1Charset(boolean isCIDFont) {
            super(isCIDFont);
        }

        public void addRangeMapping(RangeMapping rangeMapping) {
            this.rangesCID2GID.add(rangeMapping);
        }

        @Override
        public int getCIDForGID(int gid) {
            if (this.isCIDFont()) {
                for (RangeMapping mapping : this.rangesCID2GID) {
                    if (!mapping.isInRange(gid)) continue;
                    return mapping.mapValue(gid);
                }
            }
            return super.getCIDForGID(gid);
        }

        @Override
        public int getGIDForCID(int cid) {
            if (this.isCIDFont()) {
                for (RangeMapping mapping : this.rangesCID2GID) {
                    if (!mapping.isInReverseRange(cid)) continue;
                    return mapping.mapReverseValue(cid);
                }
            }
            return super.getGIDForCID(cid);
        }
    }

    private static class Format0Charset
    extends EmbeddedCharset {
        private Format0Charset(boolean isCIDFont) {
            super(isCIDFont);
        }
    }

    private static class EmptyCharsetType1
    extends CFFCharsetType1 {
        private EmptyCharsetType1() {
            this.addSID(0, 0, ".notdef");
        }

        public String toString() {
            return this.getClass().getName();
        }
    }

    private static class EmptyCharsetCID
    extends CFFCharsetCID {
        private EmptyCharsetCID(int numCharStrings) {
            this.addCID(0, 0);
            for (int i2 = 1; i2 <= numCharStrings; ++i2) {
                this.addCID(i2, i2);
            }
        }

        public String toString() {
            return this.getClass().getName();
        }
    }

    private static class Format1Encoding
    extends CFFBuiltInEncoding {
        private final int nRanges;

        private Format1Encoding(int nRanges) {
            this.nRanges = nRanges;
        }

        public String toString() {
            return this.getClass().getName() + "[nRanges=" + this.nRanges + ", supplement=" + Arrays.toString(((CFFBuiltInEncoding)this).supplement) + "]";
        }
    }

    private static class Format0Encoding
    extends CFFBuiltInEncoding {
        private final int nCodes;

        private Format0Encoding(int nCodes) {
            this.nCodes = nCodes;
        }

        public String toString() {
            return this.getClass().getName() + "[nCodes=" + this.nCodes + ", supplement=" + Arrays.toString(((CFFBuiltInEncoding)this).supplement) + "]";
        }
    }

    static abstract class CFFBuiltInEncoding
    extends CFFEncoding {
        private Supplement[] supplement;

        CFFBuiltInEncoding() {
        }

        public void add(Supplement supplement) {
            this.add(supplement.code, supplement.sid, supplement.name);
        }

        static /* synthetic */ Supplement[] access$1002(CFFBuiltInEncoding x0, Supplement[] x1) {
            x0.supplement = x1;
            return x1;
        }

        private static class Supplement {
            private final int code;
            private final int sid;
            private final String name;

            private Supplement(int code, int sid, String name) {
                this.code = code;
                this.sid = sid;
                this.name = name;
            }

            public String toString() {
                return this.getClass().getName() + "[code=" + this.code + ", sid=" + this.sid + "]";
            }
        }
    }

    private static class DictData {
        private final Map<String, Entry> entries = new HashMap<String, Entry>();

        private DictData() {
        }

        public void add(Entry entry) {
            if (entry.operatorName != null) {
                this.entries.put(entry.operatorName, entry);
            }
        }

        public Entry getEntry(String name) {
            return this.entries.get(name);
        }

        public Boolean getBoolean(String name, boolean defaultValue) {
            Entry entry = this.getEntry(name);
            return entry != null && entry.hasOperands() ? entry.getBoolean(0, defaultValue) : defaultValue;
        }

        public List<Number> getArray(String name, List<Number> defaultValue) {
            Entry entry = this.getEntry(name);
            return entry != null && entry.hasOperands() ? entry.getOperands() : defaultValue;
        }

        public Number getNumber(String name, Number defaultValue) {
            Entry entry = this.getEntry(name);
            return entry != null && entry.hasOperands() ? (Number)entry.getNumber(0) : (Number)defaultValue;
        }

        public List<Number> getDelta(String name, List<Number> defaultValue) {
            Entry entry = this.getEntry(name);
            return entry != null && entry.hasOperands() ? entry.getDelta() : defaultValue;
        }

        public String toString() {
            return this.getClass().getName() + "[entries=" + this.entries + "]";
        }

        private static class Entry {
            private final List<Number> operands = new ArrayList<Number>();
            private String operatorName = null;

            private Entry() {
            }

            public Number getNumber(int index) {
                return this.operands.get(index);
            }

            public int size() {
                return this.operands.size();
            }

            public Boolean getBoolean(int index, Boolean defaultValue) {
                Number operand = this.operands.get(index);
                if (operand instanceof Integer) {
                    switch (operand.intValue()) {
                        case 0: {
                            return Boolean.FALSE;
                        }
                        case 1: {
                            return Boolean.TRUE;
                        }
                    }
                }
                LOG.warn("Expected boolean, got " + operand + ", returning default " + defaultValue);
                return defaultValue;
            }

            public void addOperand(Number operand) {
                this.operands.add(operand);
            }

            public boolean hasOperands() {
                return !this.operands.isEmpty();
            }

            public List<Number> getOperands() {
                return this.operands;
            }

            public List<Number> getDelta() {
                ArrayList<Number> result2 = new ArrayList<Number>(this.operands);
                for (int i2 = 1; i2 < result2.size(); ++i2) {
                    Number previous = (Number)result2.get(i2 - 1);
                    Number current = (Number)result2.get(i2);
                    int sum = previous.intValue() + current.intValue();
                    result2.set(i2, sum);
                }
                return result2;
            }

            public String toString() {
                return this.getClass().getName() + "[operands=" + this.operands + ", operator=" + this.operatorName + "]";
            }
        }
    }

    private static class Header {
        private final int major;
        private final int minor;
        private final int hdrSize;
        private final int offSize;

        private Header(int major, int minor, int hdrSize, int offSize) {
            this.major = major;
            this.minor = minor;
            this.hdrSize = hdrSize;
            this.offSize = offSize;
        }

        public String toString() {
            return this.getClass().getName() + "[major=" + this.major + ", minor=" + this.minor + ", hdrSize=" + this.hdrSize + ", offSize=" + this.offSize + "]";
        }
    }

    private static class Format0FDSelect
    implements FDSelect {
        private final int[] fds;

        private Format0FDSelect(int[] fds) {
            this.fds = fds;
        }

        @Override
        public int getFDIndex(int gid) {
            if (gid < this.fds.length) {
                return this.fds[gid];
            }
            return 0;
        }

        public String toString() {
            return this.getClass().getName() + "[fds=" + Arrays.toString(this.fds) + "]";
        }
    }

    private static final class Range3 {
        private final int first;
        private final int fd;

        private Range3(int first2, int fd) {
            this.first = first2;
            this.fd = fd;
        }

        public String toString() {
            return this.getClass().getName() + "[first=" + this.first + ", fd=" + this.fd + "]";
        }
    }

    private static final class Format3FDSelect
    implements FDSelect {
        private final Range3[] range3;
        private final int sentinel;

        private Format3FDSelect(Range3[] range3, int sentinel) {
            this.range3 = range3;
            this.sentinel = sentinel;
        }

        @Override
        public int getFDIndex(int gid) {
            for (int i2 = 0; i2 < this.range3.length; ++i2) {
                if (this.range3[i2].first > gid) continue;
                if (i2 + 1 < this.range3.length) {
                    if (this.range3[i2 + 1].first <= gid) continue;
                    return this.range3[i2].fd;
                }
                if (this.sentinel > gid) {
                    return this.range3[i2].fd;
                }
                return -1;
            }
            return 0;
        }

        public String toString() {
            return this.getClass().getName() + "[nbRanges=" + this.range3.length + ", range3=" + Arrays.toString(this.range3) + " sentinel=" + this.sentinel + "]";
        }
    }

    public static interface ByteSource {
        public byte[] getBytes() throws IOException;
    }
}

