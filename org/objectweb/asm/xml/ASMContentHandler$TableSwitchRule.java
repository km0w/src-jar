/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Label;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;
import org.xml.sax.Attributes;

class ASMContentHandler$TableSwitchRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$TableSwitchRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public final void begin(String string, Attributes attributes) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("min", attributes.getValue("min"));
        hashMap.put("max", attributes.getValue("max"));
        hashMap.put("dflt", attributes.getValue("dflt"));
        hashMap.put("labels", new ArrayList());
        this.this$0.push(hashMap);
    }

    public final void end(String string) {
        Map map2 = (Map)this.this$0.pop();
        int n = Integer.parseInt((String)map2.get("min"));
        int n2 = Integer.parseInt((String)map2.get("max"));
        Label label = this.getLabel(map2.get("dflt"));
        List list = (List)map2.get("labels");
        Label[] labelArray = list.toArray(new Label[list.size()]);
        this.getCodeVisitor().visitTableSwitchInsn(n, n2, label, labelArray);
    }
}

