/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.afm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.fontbox.afm.CompositePart;

public class Composite {
    private final String name;
    private final List<CompositePart> parts = new ArrayList<CompositePart>();

    public Composite(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void addPart(CompositePart part) {
        this.parts.add(part);
    }

    public List<CompositePart> getParts() {
        return Collections.unmodifiableList(this.parts);
    }
}

