/*
 * Decompiled with CFR 0.152.
 */
package org.apache.logging.log4j.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.Logger;
import org.apache.logging.log4j.core.LoggerContext;

public class AbstractServer {
    private final LoggerContext context = (LoggerContext)LogManager.getContext(false);

    protected AbstractServer() {
    }

    protected void log(LogEvent event2) {
        Logger logger = this.context.getLogger(event2.getLoggerName());
        if (logger.config.filter(event2.getLevel(), event2.getMarker(), event2.getMessage(), event2.getThrown())) {
            logger.config.logEvent(event2);
        }
    }
}

