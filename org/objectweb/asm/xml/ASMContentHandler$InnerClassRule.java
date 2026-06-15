/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;
import org.xml.sax.Attributes;

final class ASMContentHandler$InnerClassRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$InnerClassRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public final void begin(String string, Attributes attributes) {
        int n = this.getAccess(attributes.getValue("access"));
        String string2 = attributes.getValue("name");
        String string3 = attributes.getValue("outerName");
        String string4 = attributes.getValue("innerName");
        this.this$0.cw.visitInnerClass(string2, string3, string4, n);
    }
}

