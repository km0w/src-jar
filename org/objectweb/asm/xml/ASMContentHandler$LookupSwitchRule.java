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

final class ASMContentHandler$LookupSwitchRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$LookupSwitchRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public final void begin(String string, Attributes attributes) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("dflt", attributes.getValue("dflt"));
        hashMap.put("labels", new ArrayList());
        hashMap.put("keys", new ArrayList());
        this.this$0.push(hashMap);
    }

    public final void end(String string) {
        Map map2 = (Map)this.this$0.pop();
        Label label = this.getLabel(map2.get("dflt"));
        List list = (List)map2.get("keys");
        List list2 = (List)map2.get("labels");
        Label[] labelArray = list2.toArray(new Label[list2.size()]);
        int[] nArray = new int[list.size()];
        for (int j = 0; j < nArray.length; ++j) {
            nArray[j] = Integer.parseInt((String)list.get(j));
        }
        this.getCodeVisitor().visitLookupSwitchInsn(label, nArray, labelArray);
    }
}

