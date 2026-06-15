/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf;

import java.io.IOException;
import org.apache.fontbox.ttf.TTFDataStream;
import org.apache.fontbox.ttf.TTFTable;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.fontbox.ttf.VerticalHeaderTable;

public class VerticalMetricsTable
extends TTFTable {
    public static final String TAG = "vmtx";
    private int[] advanceHeight;
    private short[] topSideBearing;
    private short[] additionalTopSideBearing;
    private int numVMetrics;

    VerticalMetricsTable() {
    }

    @Override
    void read(TrueTypeFont ttf, TTFDataStream data) throws IOException {
        VerticalHeaderTable vHeader = ttf.getVerticalHeader();
        if (vHeader == null) {
            throw new IOException("Could not get vhea table");
        }
        this.numVMetrics = vHeader.getNumberOfVMetrics();
        int numGlyphs = ttf.getNumberOfGlyphs();
        int bytesRead = 0;
        this.advanceHeight = new int[this.numVMetrics];
        this.topSideBearing = new short[this.numVMetrics];
        for (int i2 = 0; i2 < this.numVMetrics; ++i2) {
            this.advanceHeight[i2] = data.readUnsignedShort();
            this.topSideBearing[i2] = data.readSignedShort();
            bytesRead += 4;
        }
        if ((long)bytesRead < this.getLength()) {
            int numberNonVertical = numGlyphs - this.numVMetrics;
            if (numberNonVertical < 0) {
                numberNonVertical = numGlyphs;
            }
            this.additionalTopSideBearing = new short[numberNonVertical];
            for (int i3 = 0; i3 < numberNonVertical; ++i3) {
                if ((long)bytesRead >= this.getLength()) continue;
                this.additionalTopSideBearing[i3] = data.readSignedShort();
                bytesRead += 2;
            }
        }
        this.initialized = true;
    }

    public int getTopSideBearing(int gid) {
        if (gid < this.numVMetrics) {
            return this.topSideBearing[gid];
        }
        return this.additionalTopSideBearing[gid - this.numVMetrics];
    }

    public int getAdvanceHeight(int gid) {
        if (gid < this.numVMetrics) {
            return this.advanceHeight[gid];
        }
        return this.advanceHeight[this.advanceHeight.length - 1];
    }
}

