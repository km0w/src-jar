/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="5.7")
public interface TestInstances {
    public Object getInnermostInstance();

    public List<Object> getEnclosingInstances();

    public List<Object> getAllInstances();

    public <T> Optional<T> findInstance(Class<T> var1);
}

