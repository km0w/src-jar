/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j.rewrite;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.log4j.Logger;
import org.apache.log4j.rewrite.RewritePolicy;
import org.apache.log4j.spi.LoggingEvent;

public class MapRewritePolicy
implements RewritePolicy {
    public LoggingEvent rewrite(LoggingEvent source2) {
        Object msg = source2.getMessage();
        if (msg instanceof Map) {
            HashMap props = new HashMap(source2.getProperties());
            Map eventProps = (Map)msg;
            Object newMsg = eventProps.get("message");
            if (newMsg == null) {
                newMsg = msg;
            }
            Iterator iter = eventProps.entrySet().iterator();
            while (iter.hasNext()) {
                Map.Entry entry = iter.next();
                if ("message".equals(entry.getKey())) continue;
                props.put(entry.getKey(), entry.getValue());
            }
            return new LoggingEvent(source2.getFQNOfLoggerClass(), source2.getLogger() != null ? source2.getLogger() : Logger.getLogger(source2.getLoggerName()), source2.getTimeStamp(), source2.getLevel(), newMsg, source2.getThreadName(), source2.getThrowableInformation(), source2.getNDC(), source2.getLocationInformation(), props);
        }
        return source2;
    }
}

