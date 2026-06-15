/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j;

import org.apache.log4j.Layout;
import org.apache.log4j.spi.LoggingEvent;

public class SimpleLayout
extends Layout {
    StringBuffer sbuf = new StringBuffer(128);

    public void activateOptions() {
    }

    public String format(LoggingEvent event2) {
        this.sbuf.setLength(0);
        this.sbuf.append(event2.getLevel().toString());
        this.sbuf.append(" - ");
        this.sbuf.append(event2.getRenderedMessage());
        this.sbuf.append(LINE_SEP);
        return this.sbuf.toString();
    }

    public boolean ignoresThrowable() {
        return true;
    }
}

