/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.minecraft.RegistryKey;
import com.viaversion.viaversion.util.Key;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="key", type=Key.class)})
final class SimpleRegistryKey
extends J_L_Record
implements RegistryKey {
    private final Key key;

    SimpleRegistryKey(Key key) {
        this.key = key;
    }

    @Override
    public String toString() {
        return this.key.toString();
    }

    @Override
    public final int hashCode() {
        return SimpleRegistryKey.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return SimpleRegistryKey.jvmdowngrader$equals$equals(this, o);
    }

    @Override
    public Key key() {
        return this.key;
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(SimpleRegistryKey simpleRegistryKey) {
        Object[] objectArray = new Object[]{simpleRegistryKey.key};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(SimpleRegistryKey simpleRegistryKey, Object object) {
        if (simpleRegistryKey == object) {
            return true;
        }
        if (object != null && object instanceof SimpleRegistryKey) {
            SimpleRegistryKey simpleRegistryKey2 = (SimpleRegistryKey)object;
            if (Objects.equals(simpleRegistryKey.key, simpleRegistryKey2.key)) {
                return true;
            }
        }
        return false;
    }
}

