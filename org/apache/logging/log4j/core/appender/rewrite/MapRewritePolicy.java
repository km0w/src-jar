/*
 * Decompiled with CFR 0.152.
 */
package org.apache.logging.log4j.core.appender.rewrite;

import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.rewrite.RewritePolicy;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.config.plugins.PluginAttribute;
import org.apache.logging.log4j.core.config.plugins.PluginElement;
import org.apache.logging.log4j.core.config.plugins.PluginFactory;
import org.apache.logging.log4j.core.helpers.KeyValuePair;
import org.apache.logging.log4j.core.impl.Log4jLogEvent;
import org.apache.logging.log4j.message.MapMessage;
import org.apache.logging.log4j.message.Message;
import org.apache.logging.log4j.status.StatusLogger;

@Plugin(name="MapRewritePolicy", category="Core", elementType="rewritePolicy", printObject=true)
public final class MapRewritePolicy
implements RewritePolicy {
    protected static final Logger LOGGER = StatusLogger.getLogger();
    private final Map<String, String> map;
    private final Mode mode;

    private MapRewritePolicy(Map<String, String> map2, Mode mode) {
        this.map = map2;
        this.mode = mode;
    }

    @Override
    public LogEvent rewrite(LogEvent source2) {
        Message msg = source2.getMessage();
        if (msg == null || !(msg instanceof MapMessage)) {
            return source2;
        }
        HashMap<String, String> newMap = new HashMap<String, String>(((MapMessage)msg).getData());
        switch (this.mode) {
            case Add: {
                newMap.putAll(this.map);
                break;
            }
            default: {
                for (Map.Entry<String, String> entry : this.map.entrySet()) {
                    if (!newMap.containsKey(entry.getKey())) continue;
                    newMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        MapMessage message = ((MapMessage)msg).newInstance(newMap);
        if (source2 instanceof Log4jLogEvent) {
            Log4jLogEvent event2 = (Log4jLogEvent)source2;
            return Log4jLogEvent.createEvent(event2.getLoggerName(), event2.getMarker(), event2.getFQCN(), event2.getLevel(), message, event2.getThrownProxy(), event2.getContextMap(), event2.getContextStack(), event2.getThreadName(), event2.getSource(), event2.getMillis());
        }
        return new Log4jLogEvent(source2.getLoggerName(), source2.getMarker(), source2.getFQCN(), source2.getLevel(), (Message)message, source2.getThrown(), source2.getContextMap(), source2.getContextStack(), source2.getThreadName(), source2.getSource(), source2.getMillis());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("mode=").append((Object)this.mode);
        sb.append(" {");
        boolean first2 = true;
        for (Map.Entry<String, String> entry : this.map.entrySet()) {
            if (!first2) {
                sb.append(", ");
            }
            sb.append(entry.getKey()).append("=").append(entry.getValue());
            first2 = false;
        }
        sb.append("}");
        return sb.toString();
    }

    @PluginFactory
    public static MapRewritePolicy createPolicy(@PluginAttribute(value="mode") String mode, @PluginElement(value="KeyValuePair") KeyValuePair[] pairs) {
        Mode op;
        if (mode == null) {
            op = Mode.Add;
        } else {
            op = Mode.valueOf(mode);
            if (op == null) {
                LOGGER.error("Undefined mode " + mode);
                return null;
            }
        }
        if (pairs == null || pairs.length == 0) {
            LOGGER.error("keys and values must be specified for the MapRewritePolicy");
            return null;
        }
        HashMap<String, String> map2 = new HashMap<String, String>();
        for (KeyValuePair pair : pairs) {
            String key = pair.getKey();
            if (key == null) {
                LOGGER.error("A null key is not valid in MapRewritePolicy");
                continue;
            }
            String value = pair.getValue();
            if (value == null) {
                LOGGER.error("A null value for key " + key + " is not allowed in MapRewritePolicy");
                continue;
            }
            map2.put(pair.getKey(), pair.getValue());
        }
        if (map2.size() == 0) {
            LOGGER.error("MapRewritePolicy is not configured with any valid key value pairs");
            return null;
        }
        return new MapRewritePolicy(map2, op);
    }

    public static enum Mode {
        Add,
        Update;

    }
}

