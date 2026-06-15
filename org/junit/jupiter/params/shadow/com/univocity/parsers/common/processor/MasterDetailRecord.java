/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import java.util.Collections;
import java.util.List;

public class MasterDetailRecord
implements Cloneable {
    private Object[] masterRow = null;
    private List<Object[]> detailRows = Collections.emptyList();

    public Object[] getMasterRow() {
        return this.masterRow;
    }

    public void setMasterRow(Object[] masterRow) {
        this.masterRow = masterRow;
    }

    public List<Object[]> getDetailRows() {
        return this.detailRows;
    }

    public void setDetailRows(List<Object[]> detailRows) {
        this.detailRows = detailRows;
    }

    public void clear() {
        this.detailRows = Collections.emptyList();
        this.masterRow = null;
    }

    public MasterDetailRecord clone() {
        try {
            return (MasterDetailRecord)super.clone();
        }
        catch (CloneNotSupportedException e2) {
            throw new InternalError(e2.getMessage());
        }
    }
}

