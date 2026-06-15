/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.gsub;

import org.apache.fontbox.ttf.CmapLookup;
import org.apache.fontbox.ttf.gsub.DefaultGsubWorker;
import org.apache.fontbox.ttf.gsub.GsubWorker;
import org.apache.fontbox.ttf.gsub.GsubWorkerForBengali;
import org.apache.fontbox.ttf.gsub.GsubWorkerForLatin;
import org.apache.fontbox.ttf.model.GsubData;

public class GsubWorkerFactory {
    public GsubWorker getGsubWorker(CmapLookup cmapLookup, GsubData gsubData) {
        switch (gsubData.getLanguage()) {
            case BENGALI: {
                return new GsubWorkerForBengali(cmapLookup, gsubData);
            }
            case LATIN: {
                return new GsubWorkerForLatin(cmapLookup, gsubData);
            }
        }
        return new DefaultGsubWorker();
    }
}

