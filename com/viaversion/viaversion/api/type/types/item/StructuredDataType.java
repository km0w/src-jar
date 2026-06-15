/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.type.types.item;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.item.StructuredDataTypeBase;
import io.netty.buffer.ByteBuf;
import java.util.Collection;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={DataFiller.class})
public class StructuredDataType
extends Type<StructuredData<?>>
implements StructuredDataTypeBase {
    private StructuredDataKey<?>[] types;

    public StructuredDataType() {
        super(StructuredData.class);
    }

    @Override
    public void write(ByteBuf buffer, StructuredData<?> object) {
        Types.VAR_INT.writePrimitive(buffer, object.id());
        object.write(buffer);
    }

    @Override
    public StructuredData<?> read(ByteBuf buffer) {
        Preconditions.checkNotNull(this.types, "StructuredDataType has not been initialized");
        int id = Types.VAR_INT.readPrimitive(buffer);
        StructuredDataKey<?> key = this.key(id);
        if (key == null) {
            throw new IllegalArgumentException(StructuredDataType.jvmdowngrader$concat$read$1(id));
        }
        return this.readData(buffer, key, id);
    }

    @Override
    public @Nullable StructuredDataKey<?> key(int id) {
        return id >= 0 && id < this.types.length ? this.types[id] : null;
    }

    @Override
    public void write(Ops ops, StructuredData<?> data) {
        if (data.isPresent() && ops.context().isSupported(data.key())) {
            this.writeGeneric(ops, data);
        }
    }

    private <V> void writeGeneric(Ops ops, StructuredData<V> data) {
        data.key().type().write(ops, data.value());
    }

    <T> StructuredData<T> readData(ByteBuf buffer, StructuredDataKey<T> key, int id) {
        return StructuredData.of(key, key.type().read(buffer), id);
    }

    public DataFiller filler(Protocol<?, ?, ?, ?> protocol) {
        DataFiller filler = new DataFiller(protocol);
        if (protocol.mappedTypes() != null) {
            filler.add(protocol.mappedTypes().structuredDataKeys().keys());
        }
        return filler;
    }

    public /* synthetic */ StructuredDataKey[] jvmdowngrader$nest$com_viaversion_viaversion_api_type_types_item_StructuredDataType$get$types() {
        return this.types;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_type_types_item_StructuredDataType$set$types(StructuredDataKey[] structuredDataKeyArray) {
        this.types = structuredDataKeyArray;
    }

    private static /* synthetic */ String jvmdowngrader$concat$read$1(int n) {
        return "No data component serializer found for id " + n;
    }

    @NestHost(value=StructuredDataType.class)
    public final class DataFiller {
        private final FullMappings mappings;

        DataFiller(Protocol<?, ?, ?, ?> protocol) {
            this.mappings = protocol.getMappingData().getDataComponentSerializerMappings();
            Preconditions.checkArgument(this.mappings != null, "No mappings found for protocol %s", protocol.getClass());
            Preconditions.checkArgument(StructuredDataType.this.jvmdowngrader$nest$com_viaversion_viaversion_api_type_types_item_StructuredDataType$get$types() == null, "StructuredDataType has already been initialized");
            StructuredDataType.this.jvmdowngrader$nest$com_viaversion_viaversion_api_type_types_item_StructuredDataType$set$types(new StructuredDataKey[this.mappings.mappedSize()]);
        }

        public DataFiller add(StructuredDataKey<?> key) {
            int id = this.mappings.mappedId(key.identifier());
            Preconditions.checkArgument(id != -1, "No mapped id found for %s", key.identifier());
            Preconditions.checkArgument(StructuredDataType.this.jvmdowngrader$nest$com_viaversion_viaversion_api_type_types_item_StructuredDataType$get$types()[id] == null, "Data component serializer already exists for id %s", id);
            StructuredDataType.this.jvmdowngrader$nest$com_viaversion_viaversion_api_type_types_item_StructuredDataType$get$types()[id] = key;
            return this;
        }

        public DataFiller add(StructuredDataKey<?> ... keys2) {
            for (StructuredDataKey<?> key : keys2) {
                this.add(key);
            }
            return this;
        }

        public DataFiller add(Collection<StructuredDataKey<?>> keys2) {
            for (StructuredDataKey<?> key : keys2) {
                this.add(key);
            }
            return this;
        }
    }
}

