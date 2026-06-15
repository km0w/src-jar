/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.util.List;
import java.util.Map;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;

final class ASMContentHandler$ExceptionsRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$ExceptionsRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public final void end(String string) {
        Map map2 = (Map)this.this$0.pop();
        int n = this.getAccess((String)map2.get("access"));
        String string2 = (String)map2.get("name");
        String string3 = (String)map2.get("desc");
        String string4 = (String)map2.get("signature");
        List list = (List)map2.get("exceptions");
        String[] stringArray = list.toArray(new String[list.size()]);
        this.this$0.push(this.this$0.cw.visitMethod(n, string2, string3, string4, stringArray));
    }
}

