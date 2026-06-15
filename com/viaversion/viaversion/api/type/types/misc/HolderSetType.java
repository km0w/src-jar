/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.type.types.misc;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.RegistryKey;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.misc.RegistryValueType;
import com.viaversion.viaversion.util.Key;
import io.netty.buffer.ByteBuf;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={OptionalHolderSetType.class})
public class HolderSetType
extends Type<HolderSet> {
    private final RegistryKey registryKey;

    public HolderSetType() {
        this((RegistryKey)null);
    }

    public HolderSetType(RegistryKey registryKey) {
        super(HolderSet.class);
        this.registryKey = registryKey;
    }

    @Override
    public HolderSet read(ByteBuf buffer) {
        int size = Types.VAR_INT.readPrimitive(buffer) - 1;
        if (size == -1) {
            String tag = (String)Types.STRING.read(buffer);
            return HolderSet.of(tag);
        }
        int[] values2 = new int[size];
        for (int i2 = 0; i2 < size; ++i2) {
            values2[i2] = Types.VAR_INT.readPrimitive(buffer);
        }
        return HolderSet.of(values2);
    }

    @Override
    public void write(ByteBuf buffer, HolderSet object) {
        if (object.hasTagKey()) {
            Types.VAR_INT.writePrimitive(buffer, 0);
            Types.STRING.write(buffer, object.tagKey());
        } else {
            int[] values2 = object.ids();
            Types.VAR_INT.writePrimitive(buffer, values2.length + 1);
            for (int value : values2) {
                Types.VAR_INT.writePrimitive(buffer, value);
            }
        }
    }

    @Override
    public void write(Ops ops, HolderSet value) {
        if (value.hasTagKey()) {
            ops.write(Types.TAG_KEY, Key.of(value.tagKey()));
        } else {
            Preconditions.checkArgument(this.registryKey != null, "Cannot write HolderSet with direct ids without a mapping type");
            if (value.ids().length == 1) {
                ops.write(Types.IDENTIFIER, this.key(ops, value.ids()[0]));
                return;
            }
            ops.writeList(list -> {
                for (int id : value.ids()) {
                    list.write(Types.IDENTIFIER, this.key(ops, id));
                }
            });
        }
    }

    private Key key(Ops ops, int id) {
        RegistryKey registryKey = this.registryKey;
        if (registryKey instanceof MappingData.MappingType) {
            MappingData.MappingType mappingType = (MappingData.MappingType)registryKey;
            return ops.context().registryAccess().key(mappingType, id);
        }
        registryKey = this.registryKey;
        if (registryKey instanceof RegistryValueType) {
            RegistryValueType registryValueType = (RegistryValueType)registryKey;
            return Key.of(registryValueType.byId(id));
        }
        return ops.context().registryAccess().registryKey(this.registryKey.key().toString(), id);
    }

    @NestHost(value=HolderSetType.class)
    public static final class OptionalHolderSetType
    extends OptionalType<HolderSet> {
        public OptionalHolderSetType() {
            super(Types.HOLDER_SET);
        }
    }
}

