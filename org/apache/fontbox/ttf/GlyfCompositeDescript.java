/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.fontbox.ttf.GlyfCompositeComp;
import org.apache.fontbox.ttf.GlyfDescript;
import org.apache.fontbox.ttf.GlyphData;
import org.apache.fontbox.ttf.GlyphDescription;
import org.apache.fontbox.ttf.GlyphTable;
import org.apache.fontbox.ttf.TTFDataStream;

public class GlyfCompositeDescript
extends GlyfDescript {
    private static final Log LOG = LogFactory.getLog(GlyfCompositeDescript.class);
    private final List<GlyfCompositeComp> components = new ArrayList<GlyfCompositeComp>();
    private final Map<Integer, GlyphDescription> descriptions = new HashMap<Integer, GlyphDescription>();
    private GlyphTable glyphTable = null;
    private boolean beingResolved = false;
    private boolean resolved = false;
    private int pointCount = -1;
    private int contourCount = -1;

    GlyfCompositeDescript(TTFDataStream bais, GlyphTable glyphTable) throws IOException {
        super((short)-1);
        GlyfCompositeComp comp;
        this.glyphTable = glyphTable;
        do {
            comp = new GlyfCompositeComp(bais);
            this.components.add(comp);
        } while ((comp.getFlags() & 0x20) != 0);
        if ((comp.getFlags() & 0x100) != 0) {
            this.readInstructions(bais, bais.readUnsignedShort());
        }
        this.initDescriptions();
    }

    @Override
    public void resolve() {
        if (this.resolved) {
            return;
        }
        if (this.beingResolved) {
            LOG.error("Circular reference in GlyfCompositeDesc");
            return;
        }
        this.beingResolved = true;
        int firstIndex = 0;
        int firstContour = 0;
        for (GlyfCompositeComp comp : this.components) {
            comp.setFirstIndex(firstIndex);
            comp.setFirstContour(firstContour);
            GlyphDescription desc = this.descriptions.get(comp.getGlyphIndex());
            if (desc == null) continue;
            desc.resolve();
            firstIndex += desc.getPointCount();
            firstContour += desc.getContourCount();
        }
        this.resolved = true;
        this.beingResolved = false;
    }

    @Override
    public int getEndPtOfContours(int i2) {
        GlyfCompositeComp c2 = this.getCompositeCompEndPt(i2);
        if (c2 != null) {
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            return gd.getEndPtOfContours(i2 - c2.getFirstContour()) + c2.getFirstIndex();
        }
        return 0;
    }

    @Override
    public byte getFlags(int i2) {
        GlyfCompositeComp c2 = this.getCompositeComp(i2);
        if (c2 != null) {
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            return gd.getFlags(i2 - c2.getFirstIndex());
        }
        return 0;
    }

    @Override
    public short getXCoordinate(int i2) {
        GlyfCompositeComp c2 = this.getCompositeComp(i2);
        if (c2 != null) {
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            int n = i2 - c2.getFirstIndex();
            short x = gd.getXCoordinate(n);
            short y = gd.getYCoordinate(n);
            return (short)(c2.scaleX(x, y) + c2.getXTranslate());
        }
        return 0;
    }

    @Override
    public short getYCoordinate(int i2) {
        GlyfCompositeComp c2 = this.getCompositeComp(i2);
        if (c2 != null) {
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            int n = i2 - c2.getFirstIndex();
            short x = gd.getXCoordinate(n);
            short y = gd.getYCoordinate(n);
            return (short)(c2.scaleY(x, y) + c2.getYTranslate());
        }
        return 0;
    }

    @Override
    public boolean isComposite() {
        return true;
    }

    @Override
    public int getPointCount() {
        if (!this.resolved) {
            LOG.error("getPointCount called on unresolved GlyfCompositeDescript");
        }
        if (this.pointCount < 0) {
            GlyfCompositeComp c2 = this.components.get(this.components.size() - 1);
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            if (gd == null) {
                LOG.error("GlyphDescription for index " + c2.getGlyphIndex() + " is null, returning 0");
                this.pointCount = 0;
            } else {
                this.pointCount = c2.getFirstIndex() + gd.getPointCount();
            }
        }
        return this.pointCount;
    }

    @Override
    public int getContourCount() {
        if (!this.resolved) {
            LOG.error("getContourCount called on unresolved GlyfCompositeDescript");
        }
        if (this.contourCount < 0) {
            GlyfCompositeComp c2 = this.components.get(this.components.size() - 1);
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            if (gd == null) {
                LOG.error("missing glyph description for index " + c2.getGlyphIndex());
                this.contourCount = 0;
            } else {
                this.contourCount = c2.getFirstContour() + gd.getContourCount();
            }
        }
        return this.contourCount;
    }

    public int getComponentCount() {
        return this.components.size();
    }

    public List<GlyfCompositeComp> getComponents() {
        return Collections.unmodifiableList(this.components);
    }

    private GlyfCompositeComp getCompositeComp(int i2) {
        for (GlyfCompositeComp c2 : this.components) {
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            if (c2.getFirstIndex() > i2 || gd == null || i2 >= c2.getFirstIndex() + gd.getPointCount()) continue;
            return c2;
        }
        return null;
    }

    private GlyfCompositeComp getCompositeCompEndPt(int i2) {
        for (GlyfCompositeComp c2 : this.components) {
            GlyphDescription gd = this.descriptions.get(c2.getGlyphIndex());
            if (c2.getFirstContour() > i2 || gd == null || i2 >= c2.getFirstContour() + gd.getContourCount()) continue;
            return c2;
        }
        return null;
    }

    private void initDescriptions() {
        for (GlyfCompositeComp component : this.components) {
            try {
                int index = component.getGlyphIndex();
                GlyphData glyph = this.glyphTable.getGlyph(index);
                if (glyph == null) continue;
                this.descriptions.put(index, glyph.getDescription());
            }
            catch (IOException e2) {
                LOG.error(e2);
            }
        }
    }
}

