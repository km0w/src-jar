/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j.or;

import org.apache.log4j.Layout;
import org.apache.log4j.or.ObjectRenderer;

public class ThreadGroupRenderer
implements ObjectRenderer {
    public String doRender(Object o) {
        if (o instanceof ThreadGroup) {
            StringBuffer sbuf = new StringBuffer();
            ThreadGroup tg = (ThreadGroup)o;
            sbuf.append("java.lang.ThreadGroup[name=");
            sbuf.append(tg.getName());
            sbuf.append(", maxpri=");
            sbuf.append(tg.getMaxPriority());
            sbuf.append("]");
            Thread[] t = new Thread[tg.activeCount()];
            tg.enumerate(t);
            for (int i2 = 0; i2 < t.length; ++i2) {
                sbuf.append(Layout.LINE_SEP);
                sbuf.append("   Thread=[");
                sbuf.append(t[i2].getName());
                sbuf.append(",");
                sbuf.append(t[i2].getPriority());
                sbuf.append(",");
                sbuf.append(t[i2].isDaemon());
                sbuf.append("]");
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

