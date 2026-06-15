/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.type.types.misc;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.Key;
import io.netty.buffer.ByteBuf;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={OptionalHolderType.class})
public abstract class HolderType<T>
extends Type<Holder<T>> {
    private final MappingData.MappingType mappingType;

    protected HolderType() {
        this((MappingData.MappingType)null);
    }

    protected HolderType(MappingData.MappingType mappingType) {
        super(Holder.class);
        this.mappingType = mappingType;
    }

    @Override
    public Holder<T> read(ByteBuf buffer) {
        int id = Types.VAR_INT.readPrimitive(buffer) - 1;
        if (id == -1) {
            return Holder.of(this.readDirect(buffer));
        }
        return Holder.of(id);
    }

    @Override
    public void write(ByteBuf buffer, Holder<T> object) {
        if (object.hasId()) {
            Types.VAR_INT.writePrimitive(buffer, object.id() + 1);
        } else {
            Types.VAR_INT.writePrimitive(buffer, 0);
            this.writeDirect(buffer, object.value());
        }
    }

    public abstract T readDirect(ByteBuf var1);

    public abstract void writeDirect(ByteBuf var1, T var2);

    @Override
    public void write(Ops ops, Holder<T> value) {
        if (value.hasId()) {
            ops.write(Types.IDENTIFIER, this.identifier(ops, value.id()));
        } else {
            this.writeDirect(ops, value.value());
        }
    }

    protected Key identifier(Ops ops, int id) {
        Preconditions.checkArgument(this.mappingType != null, HolderType.jvmdowngrader$concat$identifier$1(this.getClass().getName()));
        return ops.context().registryAccess().key(this.mappingType, id);
    }

    public void writeDirect(Ops ops, T value) {
        throw new UnsupportedOperationException(HolderType.jvmdowngrader$concat$writeDirect$1(this.getTypeName()));
    }

    private static /* synthetic */ String jvmdowngrader$concat$identifier$1(String string) {
        return "Mapping type is not defined for this HolderType: " + string;
    }

    private static /* synthetic */ String jvmdowngrader$concat$writeDirect$1(String string) {
        return "Write operation not supported for type: " + string;
    }

    @NestHost(value=HolderType.class)
    public static abstract class OptionalHolderType<T>
    extends HolderType<T> {
        private final HolderType<T> type;

        protected OptionalHolderType(HolderType<T> type) {
            this.type = type;
        }

        @Override
        public Holder<T> read(ByteBuf buffer) {
            return buffer.readBoolean() ? super.read(buffer) : null;
        }

        @Override
        public void write(ByteBuf buffer, Holder<T> object) {
            if (object != null) {
                buffer.writeBoolean(true);
                super.write(buffer, object);
            } else {
                buffer.writeBoolean(false);
            }
        }

        @Override
        public @Nullable T readDirect(ByteBuf buffer) {
            return this.type.readDirect(buffer);
        }

        @Override
        public void writeDirect(ByteBuf buffer, @Nullable T value) {
            this.type.writeDirect(buffer, value);
        }
    }
}

