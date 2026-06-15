/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.extension;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.Extension;

@API(status=API.Status.INTERNAL, since="5.5")
public interface ExtensionRegistrar {
    public void registerExtension(Class<? extends Extension> var1);

    public void registerExtension(Extension var1, Object var2);

    public void registerSyntheticExtension(Extension var1, Object var2);
}

