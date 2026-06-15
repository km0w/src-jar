/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.record;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Context;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.record.Record;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.record.RecordMetaData;

public abstract class AbstractRecordFactory<R extends Record, M extends RecordMetaData> {
    protected final M metaData;

    public AbstractRecordFactory(Context context) {
        this.metaData = this.createMetaData(context);
    }

    public abstract R newRecord(String[] var1);

    public abstract M createMetaData(Context var1);

    public final M getRecordMetaData() {
        return this.metaData;
    }
}

