/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.gsub;

import java.util.Collections;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.fontbox.ttf.gsub.GsubWorker;

class DefaultGsubWorker
implements GsubWorker {
    private static final Log LOG = LogFactory.getLog(DefaultGsubWorker.class);

    DefaultGsubWorker() {
    }

    @Override
    public List<Integer> applyTransforms(List<Integer> originalGlyphIds) {
        LOG.warn(this.getClass().getSimpleName() + " class does not perform actual GSUB substitutions. Perhaps the selected language is not yet supported by the FontBox library.");
        return Collections.unmodifiableList(originalGlyphIds);
    }
}

