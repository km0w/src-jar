/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.util.Optional;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;

@API(status=API.Status.STABLE, since="5.7")
public interface TestWatcher
extends Extension {
    default public void testDisabled(ExtensionContext context, Optional<String> reason) {
    }

    default public void testSuccessful(ExtensionContext context) {
    }

    default public void testAborted(ExtensionContext context, Throwable cause) {
    }

    default public void testFailed(ExtensionContext context, Throwable cause) {
    }
}

