/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.cff;

public interface CFFCharset {
    public boolean isCIDFont();

    public void addSID(int var1, int var2, String var3);

    public void addCID(int var1, int var2);

    public int getSIDForGID(int var1);

    public int getGIDForSID(int var1);

    public int getGIDForCID(int var1);

    public int getSID(String var1);

    public String getNameForGID(int var1);

    public int getCIDForGID(int var1);
}

