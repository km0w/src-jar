/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf;

import java.io.IOException;
import org.apache.fontbox.ttf.CFFTable;
import org.apache.fontbox.ttf.OTLTable;
import org.apache.fontbox.ttf.OpenTypeFont;
import org.apache.fontbox.ttf.TTFDataStream;
import org.apache.fontbox.ttf.TTFParser;
import org.apache.fontbox.ttf.TTFTable;
import org.apache.pdfbox.io.RandomAccessRead;

public final class OTFParser
extends TTFParser {
    public OTFParser() {
    }

    public OTFParser(boolean isEmbedded) {
        super(isEmbedded);
    }

    @Override
    public OpenTypeFont parse(RandomAccessRead randomAccessRead) throws IOException {
        return (OpenTypeFont)super.parse(randomAccessRead);
    }

    @Override
    OpenTypeFont parse(TTFDataStream raf) throws IOException {
        return (OpenTypeFont)super.parse(raf);
    }

    @Override
    OpenTypeFont newFont(TTFDataStream raf) {
        return new OpenTypeFont(raf);
    }

    @Override
    protected TTFTable readTable(String tag) {
        switch (tag) {
            case "BASE": 
            case "GDEF": 
            case "GPOS": 
            case "GSUB": 
            case "JSTF": {
                return new OTLTable();
            }
            case "CFF ": {
                return new CFFTable();
            }
        }
        return super.readTable(tag);
    }

    @Override
    protected boolean allowCFF() {
        return true;
    }
}

