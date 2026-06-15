/*
 * Decompiled with CFR 0.152.
 */
package org.apache.logging.log4j.core.appender.db.nosql;

import java.util.Date;
import java.util.Map;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.ThreadContext;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.AppenderLoggingException;
import org.apache.logging.log4j.core.appender.ManagerFactory;
import org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager;
import org.apache.logging.log4j.core.appender.db.nosql.NoSQLConnection;
import org.apache.logging.log4j.core.appender.db.nosql.NoSQLObject;
import org.apache.logging.log4j.core.appender.db.nosql.NoSQLProvider;

public final class NoSQLDatabaseManager<W>
extends AbstractDatabaseManager {
    private static final NoSQLDatabaseManagerFactory FACTORY = new NoSQLDatabaseManagerFactory();
    private final NoSQLProvider<NoSQLConnection<W, ? extends NoSQLObject<W>>> provider;
    private NoSQLConnection<W, ? extends NoSQLObject<W>> connection;

    private NoSQLDatabaseManager(String name, int bufferSize, NoSQLProvider<NoSQLConnection<W, ? extends NoSQLObject<W>>> provider) {
        super(name, bufferSize);
        this.provider = provider;
    }

    @Override
    protected void connectInternal() {
        this.connection = this.provider.getConnection();
    }

    @Override
    protected void disconnectInternal() {
        if (this.connection != null && !this.connection.isClosed()) {
            this.connection.close();
        }
    }

    @Override
    protected void writeInternal(LogEvent event2) {
        if (!this.isConnected() || this.connection == null || this.connection.isClosed()) {
            throw new AppenderLoggingException("Cannot write logging event; NoSQL manager not connected to the database.");
        }
        NoSQLObject<W> entity = this.connection.createObject();
        entity.set("level", (Object)event2.getLevel());
        entity.set("loggerName", event2.getLoggerName());
        entity.set("message", event2.getMessage() == null ? null : event2.getMessage().getFormattedMessage());
        StackTraceElement source2 = event2.getSource();
        if (source2 == null) {
            entity.set("source", (Object)null);
        } else {
            entity.set("source", this.convertStackTraceElement(source2));
        }
        Marker marker = event2.getMarker();
        if (marker == null) {
            entity.set("marker", (Object)null);
        } else {
            NoSQLObject<W> originalMarkerEntity;
            NoSQLObject<W> markerEntity = originalMarkerEntity = this.connection.createObject();
            markerEntity.set("name", marker.getName());
            while (marker.getParent() != null) {
                marker = marker.getParent();
                NoSQLObject<W> parentMarkerEntity = this.connection.createObject();
                parentMarkerEntity.set("name", marker.getName());
                markerEntity.set("parent", parentMarkerEntity);
                markerEntity = parentMarkerEntity;
            }
            entity.set("marker", originalMarkerEntity);
        }
        entity.set("threadName", event2.getThreadName());
        entity.set("millis", event2.getMillis());
        entity.set("date", new Date(event2.getMillis()));
        Throwable thrown = event2.getThrown();
        if (thrown == null) {
            entity.set("thrown", (Object)null);
        } else {
            NoSQLObject<W> originalExceptionEntity;
            NoSQLObject<W> exceptionEntity = originalExceptionEntity = this.connection.createObject();
            exceptionEntity.set("type", thrown.getClass().getName());
            exceptionEntity.set("message", thrown.getMessage());
            exceptionEntity.set("stackTrace", this.convertStackTrace(thrown.getStackTrace()));
            while (thrown.getCause() != null) {
                thrown = thrown.getCause();
                NoSQLObject<W> causingExceptionEntity = this.connection.createObject();
                causingExceptionEntity.set("type", thrown.getClass().getName());
                causingExceptionEntity.set("message", thrown.getMessage());
                causingExceptionEntity.set("stackTrace", this.convertStackTrace(thrown.getStackTrace()));
                exceptionEntity.set("cause", causingExceptionEntity);
                exceptionEntity = causingExceptionEntity;
            }
            entity.set("thrown", originalExceptionEntity);
        }
        Map<String, String> contextMap = event2.getContextMap();
        if (contextMap == null) {
            entity.set("contextMap", (Object)null);
        } else {
            NoSQLObject<W> contextMapEntity = this.connection.createObject();
            for (Map.Entry<String, String> entry : contextMap.entrySet()) {
                contextMapEntity.set(entry.getKey(), entry.getValue());
            }
            entity.set("contextMap", contextMapEntity);
        }
        ThreadContext.ContextStack contextStack = event2.getContextStack();
        if (contextStack == null) {
            entity.set("contextStack", (Object)null);
        } else {
            entity.set("contextStack", contextStack.asList().toArray());
        }
        this.connection.insertObject(entity);
    }

    private NoSQLObject<W>[] convertStackTrace(StackTraceElement[] stackTrace) {
        NoSQLObject[] stackTraceEntities = this.connection.createList(stackTrace.length);
        for (int i2 = 0; i2 < stackTrace.length; ++i2) {
            stackTraceEntities[i2] = this.convertStackTraceElement(stackTrace[i2]);
        }
        return stackTraceEntities;
    }

    private NoSQLObject<W> convertStackTraceElement(StackTraceElement element) {
        NoSQLObject<W> elementEntity = this.connection.createObject();
        elementEntity.set("className", element.getClassName());
        elementEntity.set("methodName", element.getMethodName());
        elementEntity.set("fileName", element.getFileName());
        elementEntity.set("lineNumber", element.getLineNumber());
        return elementEntity;
    }

    public static NoSQLDatabaseManager<?> getNoSQLDatabaseManager(String name, int bufferSize, NoSQLProvider<?> provider) {
        return (NoSQLDatabaseManager)AbstractDatabaseManager.getManager(name, new FactoryData(bufferSize, provider), FACTORY);
    }

    private static final class NoSQLDatabaseManagerFactory
    implements ManagerFactory<NoSQLDatabaseManager<?>, FactoryData> {
        private NoSQLDatabaseManagerFactory() {
        }

        @Override
        public NoSQLDatabaseManager<?> createManager(String name, FactoryData data) {
            return new NoSQLDatabaseManager(name, data.getBufferSize(), data.provider);
        }
    }

    private static final class FactoryData
    extends AbstractDatabaseManager.AbstractFactoryData {
        private final NoSQLProvider<?> provider;

        protected FactoryData(int bufferSize, NoSQLProvider<?> provider) {
            super(bufferSize);
            this.provider = provider;
        }
    }
}

