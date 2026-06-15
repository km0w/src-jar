/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.model;

import java.util.List;
import java.util.Set;

public interface ScriptFeature {
    public String getName();

    public Set<List<Integer>> getAllGlyphIdsForSubstitution();

    public boolean canReplaceGlyphs(List<Integer> var1);

    public Integer getReplacementForGlyphs(List<Integer> var1);
}

