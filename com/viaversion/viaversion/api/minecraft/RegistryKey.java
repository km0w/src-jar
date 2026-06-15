/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.api.minecraft.SimpleRegistryKey;
import com.viaversion.viaversion.util.Key;

public interface RegistryKey {
    public Key key();

    public static RegistryKey of(String key) {
        return new SimpleRegistryKey(Key.of(key));
    }
}

