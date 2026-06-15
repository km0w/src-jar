/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class ASMContentHandler$RuleSet {
    private final Map rules = new HashMap();
    private final List lpatterns = new ArrayList();
    private final List rpatterns = new ArrayList();

    ASMContentHandler$RuleSet() {
    }

    public void add(String string, Object object) {
        String string2 = string;
        if (string.startsWith("*/")) {
            string2 = string.substring(1);
            this.lpatterns.add(string2);
        } else if (string.endsWith("/*")) {
            string2 = string.substring(0, string.length() - 1);
            this.rpatterns.add(string2);
        }
        this.rules.put(string2, object);
    }

    public Object match(String string) {
        String string2;
        if (this.rules.containsKey(string)) {
            return this.rules.get(string);
        }
        int n = string.lastIndexOf(47);
        Iterator iterator2 = this.lpatterns.iterator();
        while (iterator2.hasNext()) {
            string2 = (String)iterator2.next();
            if (!string.substring(n).endsWith(string2)) continue;
            return this.rules.get(string2);
        }
        iterator2 = this.rpatterns.iterator();
        while (iterator2.hasNext()) {
            string2 = (String)iterator2.next();
            if (!string.startsWith(string2)) continue;
            return this.rules.get(string2);
        }
        return null;
    }
}

