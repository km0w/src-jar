/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.util.ArrayList;
import java.util.HashMap;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;
import org.xml.sax.Attributes;

final class ASMContentHandler$ClassRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$ClassRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public final void begin(String string, Attributes attributes) {
        int n = Integer.parseInt(attributes.getValue("major"));
        int n2 = Integer.parseInt(attributes.getValue("minor"));
        this.this$0.cw = new ClassWriter(this.this$0.computeMax ? 1 : 0);
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("version", new Integer(n2 << 16 | n));
        hashMap.put("access", attributes.getValue("access"));
        hashMap.put("name", attributes.getValue("name"));
        hashMap.put("parent", attributes.getValue("parent"));
        hashMap.put("source", attributes.getValue("source"));
        hashMap.put("signature", attributes.getValue("signature"));
        hashMap.put("interfaces", new ArrayList());
        this.this$0.push(hashMap);
    }
}

