/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.impl;

import com.ibm.icu.impl.ICUBinary;
import com.ibm.icu.impl.UCharacterName;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

final class UCharacterNameReader
implements ICUBinary.Authenticate {
    private DataInputStream m_dataInputStream_;
    private static final int GROUP_INFO_SIZE_ = 3;
    private int m_tokenstringindex_;
    private int m_groupindex_;
    private int m_groupstringindex_;
    private int m_algnamesindex_;
    private static final int ALG_INFO_SIZE_ = 12;
    private static final byte[] DATA_FORMAT_VERSION_ = new byte[]{1, 0, 0, 0};
    private static final byte[] DATA_FORMAT_ID_ = new byte[]{117, 110, 97, 109};

    public boolean isDataVersionAcceptable(byte[] version) {
        return version[0] == DATA_FORMAT_VERSION_[0];
    }

    protected UCharacterNameReader(InputStream inputStream2) throws IOException {
        ICUBinary.readHeader(inputStream2, DATA_FORMAT_ID_, this);
        this.m_dataInputStream_ = new DataInputStream(inputStream2);
    }

    protected void read(UCharacterName data) throws IOException {
        this.m_tokenstringindex_ = this.m_dataInputStream_.readInt();
        this.m_groupindex_ = this.m_dataInputStream_.readInt();
        this.m_groupstringindex_ = this.m_dataInputStream_.readInt();
        this.m_algnamesindex_ = this.m_dataInputStream_.readInt();
        int count2 = this.m_dataInputStream_.readChar();
        char[] token2 = new char[count2];
        for (int i2 = 0; i2 < count2; i2 = (char)(i2 + '\u0001')) {
            token2[i2] = this.m_dataInputStream_.readChar();
        }
        int size = this.m_groupindex_ - this.m_tokenstringindex_;
        byte[] tokenstr = new byte[size];
        this.m_dataInputStream_.readFully(tokenstr);
        data.setToken(token2, tokenstr);
        count2 = this.m_dataInputStream_.readChar();
        data.setGroupCountSize(count2, 3);
        char[] group = new char[count2 *= 3];
        for (int i3 = 0; i3 < count2; ++i3) {
            group[i3] = this.m_dataInputStream_.readChar();
        }
        size = this.m_algnamesindex_ - this.m_groupstringindex_;
        byte[] groupstring = new byte[size];
        this.m_dataInputStream_.readFully(groupstring);
        data.setGroup(group, groupstring);
        count2 = this.m_dataInputStream_.readInt();
        UCharacterName.AlgorithmName[] alg = new UCharacterName.AlgorithmName[count2];
        for (int i4 = 0; i4 < count2; ++i4) {
            UCharacterName.AlgorithmName an = this.readAlg();
            if (an == null) {
                throw new IOException("unames.icu read error: Algorithmic names creation error");
            }
            alg[i4] = an;
        }
        data.setAlgorithm(alg);
    }

    protected boolean authenticate(byte[] dataformatid, byte[] dataformatversion) {
        return Arrays.equals(DATA_FORMAT_ID_, dataformatid) && Arrays.equals(DATA_FORMAT_VERSION_, dataformatversion);
    }

    private UCharacterName.AlgorithmName readAlg() throws IOException {
        int variant;
        byte type;
        int rangeend;
        UCharacterName.AlgorithmName result2 = new UCharacterName.AlgorithmName();
        int rangestart = this.m_dataInputStream_.readInt();
        if (!result2.setInfo(rangestart, rangeend = this.m_dataInputStream_.readInt(), type = this.m_dataInputStream_.readByte(), (byte)(variant = this.m_dataInputStream_.readByte()))) {
            return null;
        }
        int size = this.m_dataInputStream_.readChar();
        if (type == 1) {
            char[] factor = new char[variant];
            for (int j = 0; j < variant; ++j) {
                factor[j] = this.m_dataInputStream_.readChar();
            }
            result2.setFactor(factor);
            size -= variant << 1;
        }
        StringBuilder prefix = new StringBuilder();
        char c2 = (char)(this.m_dataInputStream_.readByte() & 0xFF);
        while (c2 != '\u0000') {
            prefix.append(c2);
            c2 = (char)(this.m_dataInputStream_.readByte() & 0xFF);
        }
        result2.setPrefix(prefix.toString());
        if ((size -= 12 + prefix.length() + 1) > 0) {
            byte[] string = new byte[size];
            this.m_dataInputStream_.readFully(string);
            result2.setFactorString(string);
        }
        return result2;
    }
}

