/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.model;

import java.util.Set;
import org.apache.fontbox.ttf.model.Language;
import org.apache.fontbox.ttf.model.ScriptFeature;

public interface GsubData {
    public static final GsubData NO_DATA_FOUND = new GsubData(){

        @Override
        public boolean isFeatureSupported(String featureName) {
            throw new UnsupportedOperationException();
        }

        @Override
        public Language getLanguage() {
            throw new UnsupportedOperationException();
        }

        @Override
        public ScriptFeature getFeature(String featureName) {
            throw new UnsupportedOperationException();
        }

        @Override
        public String getActiveScriptName() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Set<String> getSupportedFeatures() {
            throw new UnsupportedOperationException();
        }
    };

    public Language getLanguage();

    public String getActiveScriptName();

    public boolean isFeatureSupported(String var1);

    public ScriptFeature getFeature(String var1);

    public Set<String> getSupportedFeatures();
}

