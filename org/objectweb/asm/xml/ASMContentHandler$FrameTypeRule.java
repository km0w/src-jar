/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.util.HashMap;
import java.util.List;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;
import org.xml.sax.Attributes;

final class ASMContentHandler$FrameTypeRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$FrameTypeRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public void begin(String string, Attributes attributes) {
        List list = (List)((HashMap)this.this$0.peek()).get(string);
        String string2 = attributes.getValue("type");
        if ("uninitialized".equals(string2)) {
            list.add(this.getLabel(attributes.getValue("label")));
        } else {
            Integer n = (Integer)ASMContentHandler.TYPES.get(string2);
            if (n == null) {
                list.add(string2);
            } else {
                list.add(n);
            }
        }
    }
}

