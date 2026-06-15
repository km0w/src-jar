/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.ObjectRowListProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowPlacement;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractMasterDetailProcessor;

public abstract class MasterDetailProcessor
extends AbstractMasterDetailProcessor<ParsingContext> {
    public MasterDetailProcessor(RowPlacement rowPlacement, ObjectRowListProcessor detailProcessor) {
        super(rowPlacement, detailProcessor);
    }

    public MasterDetailProcessor(ObjectRowListProcessor detailProcessor) {
        super(RowPlacement.TOP, detailProcessor);
    }
}

