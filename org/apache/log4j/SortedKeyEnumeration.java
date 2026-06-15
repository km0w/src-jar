/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

class SortedKeyEnumeration
implements Enumeration {
    private Enumeration e;

    public SortedKeyEnumeration(Hashtable ht) {
        Enumeration f = ht.keys();
        Vector<String> keys2 = new Vector<String>(ht.size());
        int last2 = 0;
        while (f.hasMoreElements()) {
            String s;
            int i2;
            String key = (String)f.nextElement();
            for (i2 = 0; i2 < last2 && key.compareTo(s = (String)keys2.get(i2)) > 0; ++i2) {
            }
            keys2.add(i2, key);
            ++last2;
        }
        this.e = keys2.elements();
    }

    public boolean hasMoreElements() {
        return this.e.hasMoreElements();
    }

    public Object nextElement() {
        return this.e.nextElement();
    }
}

