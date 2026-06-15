/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.util.List;
import java.util.Map;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;
import org.xml.sax.Attributes;

final class ASMContentHandler$LookupSwitchLabelRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$LookupSwitchLabelRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public final void begin(String string, Attributes attributes) {
        Map map2 = (Map)this.this$0.peek();
        ((List)map2.get("labels")).add(this.getLabel(attributes.getValue("name")));
        ((List)map2.get("keys")).add(attributes.getValue("key"));
    }
}

