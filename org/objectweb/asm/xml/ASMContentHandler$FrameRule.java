/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;
import org.xml.sax.Attributes;

final class ASMContentHandler$FrameRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$FrameRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public void begin(String string, Attributes attributes) {
        HashMap hashMap = new HashMap();
        hashMap.put("local", new ArrayList());
        hashMap.put("stack", new ArrayList());
        this.this$0.push(attributes.getValue("type"));
        this.this$0.push(attributes.getValue("count") == null ? "0" : attributes.getValue("count"));
        this.this$0.push(hashMap);
    }

    public void end(String string) {
        Map map2 = (Map)this.this$0.pop();
        List list = (List)map2.get("local");
        int n = list.size();
        Object[] objectArray = list.toArray();
        List list2 = (List)map2.get("stack");
        int n2 = list2.size();
        Object[] objectArray2 = list2.toArray();
        String string2 = (String)this.this$0.pop();
        String string3 = (String)this.this$0.pop();
        if ("NEW".equals(string3)) {
            this.getCodeVisitor().visitFrame(-1, n, objectArray, n2, objectArray2);
        } else if ("FULL".equals(string3)) {
            this.getCodeVisitor().visitFrame(0, n, objectArray, n2, objectArray2);
        } else if ("APPEND".equals(string3)) {
            this.getCodeVisitor().visitFrame(1, n, objectArray, 0, null);
        } else if ("CHOP".equals(string3)) {
            this.getCodeVisitor().visitFrame(2, Integer.parseInt(string2), null, 0, null);
        } else if ("SAME".equals(string3)) {
            this.getCodeVisitor().visitFrame(3, 0, null, 0, null);
        } else if ("SAME1".equals(string3)) {
            this.getCodeVisitor().visitFrame(4, 0, null, n2, objectArray2);
        }
    }
}

