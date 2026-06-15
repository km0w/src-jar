/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.cff;

import org.apache.fontbox.cff.CFFCharset;
import org.apache.fontbox.cff.CFFCharsetCID;
import org.apache.fontbox.cff.CFFCharsetType1;

class EmbeddedCharset
implements CFFCharset {
    private final CFFCharset charset;

    EmbeddedCharset(boolean isCIDFont) {
        this.charset = isCIDFont ? new CFFCharsetCID() : new CFFCharsetType1();
    }

    @Override
    public int getCIDForGID(int gid) {
        return this.charset.getCIDForGID(gid);
    }

    @Override
    public boolean isCIDFont() {
        return this.charset.isCIDFont();
    }

    @Override
    public void addSID(int gid, int sid, String name) {
        this.charset.addSID(gid, sid, name);
    }

    @Override
    public void addCID(int gid, int cid) {
        this.charset.addCID(gid, cid);
    }

    @Override
    public int getSIDForGID(int sid) {
        return this.charset.getSIDForGID(sid);
    }

    @Override
    public int getGIDForSID(int sid) {
        return this.charset.getGIDForSID(sid);
    }

    @Override
    public int getGIDForCID(int cid) {
        return this.charset.getGIDForCID(cid);
    }

    @Override
    public int getSID(String name) {
        return this.charset.getSID(name);
    }

    @Override
    public String getNameForGID(int gid) {
        return this.charset.getNameForGID(gid);
    }
}

