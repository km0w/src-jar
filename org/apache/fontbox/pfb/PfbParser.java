/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.pfb;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PfbParser {
    private static final Log LOG = LogFactory.getLog(PfbParser.class);
    private static final int PFB_HEADER_LENGTH = 18;
    private static final int START_MARKER = 128;
    private static final int ASCII_MARKER = 1;
    private static final int BINARY_MARKER = 2;
    private static final int EOF_MARKER = 3;
    private static final int BUFFER_SIZE = 65535;
    private byte[] pfbdata;
    private final int[] lengths = new int[3];

    public PfbParser(String filename) throws IOException {
        this(Files.readAllBytes(Paths.get(filename, new String[0])));
    }

    public PfbParser(InputStream in) throws IOException {
        byte[] pfb = this.readFully(in);
        this.parsePfb(pfb);
    }

    public PfbParser(byte[] bytes) throws IOException {
        this.parsePfb(bytes);
    }

    private void parsePfb(byte[] pfb) throws IOException {
        int i2;
        byte[] ar;
        int total;
        int r;
        int size;
        if (pfb.length < 18) {
            throw new IOException("PFB header missing");
        }
        ArrayList<Integer> typeList = new ArrayList<Integer>(3);
        ArrayList<byte[]> barrList = new ArrayList<byte[]>(3);
        ByteArrayInputStream in = new ByteArrayInputStream(pfb);
        for (total = 0; (r = in.read()) != -1 || total <= 0; total += size) {
            int got;
            if (r != 128) {
                throw new IOException("Start marker missing");
            }
            int recordType = in.read();
            if (recordType == 3) break;
            if (recordType != 1 && recordType != 2) {
                throw new IOException("Incorrect record type: " + recordType);
            }
            size = in.read();
            size += in.read() << 8;
            size += in.read() << 16;
            size += in.read() << 24;
            if (LOG.isDebugEnabled()) {
                LOG.debug("record type: " + recordType + ", segment size: " + size);
            }
            if ((got = in.read(ar = new byte[size])) != size) {
                throw new EOFException("EOF while reading PFB font");
            }
            typeList.add(recordType);
            barrList.add(ar);
        }
        this.pfbdata = new byte[total];
        byte[] cleartomarkSegment = null;
        int dstPos = 0;
        for (i2 = 0; i2 < typeList.size(); ++i2) {
            if ((Integer)typeList.get(i2) != 1) continue;
            ar = (byte[])barrList.get(i2);
            if (i2 == typeList.size() - 1 && ar.length < 600 && new String(ar).contains("cleartomark")) {
                cleartomarkSegment = ar;
                continue;
            }
            System.arraycopy(ar, 0, this.pfbdata, dstPos, ar.length);
            dstPos += ar.length;
        }
        this.lengths[0] = dstPos;
        for (i2 = 0; i2 < typeList.size(); ++i2) {
            if ((Integer)typeList.get(i2) != 2) continue;
            ar = (byte[])barrList.get(i2);
            System.arraycopy(ar, 0, this.pfbdata, dstPos, ar.length);
            dstPos += ar.length;
        }
        this.lengths[1] = dstPos - this.lengths[0];
        if (cleartomarkSegment != null) {
            System.arraycopy(cleartomarkSegment, 0, this.pfbdata, dstPos, cleartomarkSegment.length);
            this.lengths[2] = cleartomarkSegment.length;
        }
    }

    private byte[] readFully(InputStream in) throws IOException {
        int amountRead;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] tmpbuf = new byte[65535];
        while ((amountRead = in.read(tmpbuf)) != -1) {
            out.write(tmpbuf, 0, amountRead);
        }
        return out.toByteArray();
    }

    public int[] getLengths() {
        return this.lengths;
    }

    public byte[] getPfbdata() {
        return this.pfbdata;
    }

    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.pfbdata);
    }

    public int size() {
        return this.pfbdata.length;
    }

    public byte[] getSegment1() {
        return Arrays.copyOfRange(this.pfbdata, 0, this.lengths[0]);
    }

    public byte[] getSegment2() {
        return Arrays.copyOfRange(this.pfbdata, this.lengths[0], this.lengths[0] + this.lengths[1]);
    }
}

