/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j.or.sax;

import org.apache.log4j.or.ObjectRenderer;
import org.xml.sax.Attributes;

public class AttributesRenderer
implements ObjectRenderer {
    public String doRender(Object o) {
        if (o instanceof Attributes) {
            StringBuffer sbuf = new StringBuffer();
            Attributes a2 = (Attributes)o;
            int len = a2.getLength();
            boolean first2 = true;
            for (int i2 = 0; i2 < len; ++i2) {
                if (first2) {
                    first2 = false;
                } else {
                    sbuf.append(", ");
                }
                sbuf.append(a2.getQName(i2));
                sbuf.append('=');
                sbuf.append(a2.getValue(i2));
            }
            return sbuf.toString();
        }
        try {
            return o.toString();
        }
        catch (Exception ex) {
            return ex.toString();
        }
    }
}

