/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.minecraft.RegistryKey;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.VarIntType;
import com.viaversion.viaversion.util.Key;

public final class RegistryValueType
extends VarIntType
implements RegistryKey {
    private final Key key;
    private final String[] names;

    public RegistryValueType(Key key, String ... names) {
        this.key = key;
        this.names = names;
        for (int i2 = 0; i2 < names.length; ++i2) {
            names[i2] = Key.namespaced(names[i2]);
        }
    }

    @Override
    public void write(Ops ops, Integer value) {
        Types.IDENTIFIER.write(ops, Key.of(this.names[value]));
    }

    public String[] names() {
        return this.names;
    }

    public String byId(int id) {
        return this.names[id];
    }

    @Override
    public Key key() {
        return this.key;
    }
}

