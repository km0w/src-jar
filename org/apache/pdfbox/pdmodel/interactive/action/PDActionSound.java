/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;

public class PDActionSound
extends PDAction {
    public static final String SUB_TYPE = "Sound";

    public PDActionSound() {
        this.setSubType(SUB_TYPE);
    }

    public PDActionSound(COSDictionary a2) {
        super(a2);
    }

    public void setSound(COSStream sound) {
        this.action.setItem(COSName.SOUND, (COSBase)sound);
    }

    public COSStream getSound() {
        return this.action.getCOSStream(COSName.SOUND);
    }

    public void setVolume(float volume) {
        if (volume < -1.0f || volume > 1.0f) {
            throw new IllegalArgumentException("volume outside of the range \u22121.0 to 1.0");
        }
        this.action.setFloat(COSName.VOLUME, volume);
    }

    public float getVolume() {
        float volume = this.action.getFloat(COSName.VOLUME, 1.0f);
        return volume < -1.0f || volume > 1.0f ? 1.0f : volume;
    }

    public void setSynchronous(boolean synchronous) {
        this.action.setBoolean(COSName.SYNCHRONOUS, synchronous);
    }

    public boolean getSynchronous() {
        return this.action.getBoolean(COSName.SYNCHRONOUS, false);
    }

    public void setRepeat(boolean repeat) {
        this.action.setBoolean(COSName.REPEAT, repeat);
    }

    public boolean getRepeat() {
        return this.action.getBoolean(COSName.REPEAT, false);
    }

    public void setMix(boolean mix) {
        this.action.setBoolean(COSName.MIX, mix);
    }

    public boolean getMix() {
        return this.action.getBoolean(COSName.MIX, false);
    }
}

