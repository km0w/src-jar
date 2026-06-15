/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.store;

import org.apiguardian.api.API;
import org.junit.platform.commons.JUnitException;

@API(status=API.Status.EXPERIMENTAL, since="5.10")
public class NamespacedHierarchicalStoreException
extends JUnitException {
    private static final long serialVersionUID = 1L;

    public NamespacedHierarchicalStoreException(String message) {
        super(message);
    }

    public NamespacedHierarchicalStoreException(String message, Throwable cause) {
        super(message, cause);
    }
}

