/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import java.util.Collections;
import java.util.Map;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status=API.Status.STABLE, since="5.0")
public interface TestReporter {
    public void publishEntry(Map<String, String> var1);

    default public void publishEntry(String key, String value) {
        this.publishEntry(Collections.singletonMap(key, value));
    }

    @API(status=API.Status.STABLE, since="5.3")
    default public void publishEntry(String value) {
        this.publishEntry("value", value);
    }
}

