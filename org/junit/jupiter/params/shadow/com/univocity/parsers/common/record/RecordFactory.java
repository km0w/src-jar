/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.record;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Context;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.record.AbstractRecordFactory;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.record.Record;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.record.RecordImpl;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.record.RecordMetaDataImpl;

public class RecordFactory
extends AbstractRecordFactory<Record, RecordMetaDataImpl> {
    public RecordFactory(Context context) {
        super(context);
    }

    @Override
    public Record newRecord(String[] data) {
        return new RecordImpl(data, (RecordMetaDataImpl)this.metaData);
    }

    @Override
    public RecordMetaDataImpl createMetaData(Context context) {
        return new RecordMetaDataImpl<Context>(context);
    }
}

