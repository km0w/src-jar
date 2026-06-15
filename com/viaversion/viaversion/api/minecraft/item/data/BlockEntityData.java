/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.Rewritable;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="type", type=int.class), @RecordComponents.Value(name="tag", type=CompoundTag.class)})
@NestMembers(value={1.class})
public final class BlockEntityData
extends J_L_Record
implements Rewritable {
    private final int type;
    private final CompoundTag tag;
    public static final Type<BlockEntityData> TYPE = new Type<BlockEntityData>(BlockEntityData.class){

        @Override
        public BlockEntityData read(ByteBuf buffer) {
            int type = Types.VAR_INT.readPrimitive(buffer);
            CompoundTag tag = (CompoundTag)Types.COMPOUND_TAG.read(buffer);
            return new BlockEntityData(type, tag);
        }

        @Override
        public void write(ByteBuf buffer, BlockEntityData value) {
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$get$type());
            Types.COMPOUND_TAG.write(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$get$tag());
        }

        @Override
        public void write(Ops ops, BlockEntityData data) {
            ops.writeMap(map2 -> map2.write("id", Types.IDENTIFIER, ops.context().registryAccess().blockEntity(data.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$get$type())).writeInlinedMap(Types.COMPOUND_TAG, data.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$get$tag()));
        }
    };

    public BlockEntityData(int type, CompoundTag tag) {
        this.type = type;
        this.tag = tag;
    }

    @Override
    public BlockEntityData rewrite(UserConnection connection, Protocol<?, ?, ?, ?> protocol, boolean clientbound) {
        int mappedType = protocol.getMappingData().getBlockEntityMappings().getNewId(this.type);
        return new BlockEntityData(mappedType != -1 ? mappedType : 0, this.tag);
    }

    @Override
    public final String toString() {
        return BlockEntityData.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return BlockEntityData.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return BlockEntityData.jvmdowngrader$equals$equals(this, o);
    }

    public int type() {
        return this.type;
    }

    public CompoundTag tag() {
        return this.tag;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(BlockEntityData blockEntityData) {
        BlockEntityData blockEntityData2 = blockEntityData;
        return "BlockEntityData[" + "type=" + blockEntityData.type + ", " + "tag=" + blockEntityData.tag + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(BlockEntityData blockEntityData) {
        Object[] objectArray = new Object[]{blockEntityData.type, blockEntityData.tag};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(BlockEntityData blockEntityData, Object object) {
        if (blockEntityData == object) {
            return true;
        }
        if (object != null && object instanceof BlockEntityData) {
            BlockEntityData blockEntityData2 = (BlockEntityData)object;
            if (blockEntityData.type == blockEntityData2.type && Objects.equals(blockEntityData.tag, blockEntityData2.tag)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$get$type() {
        return this.type;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$set$type(int n) {
        this.type = n;
    }

    public /* synthetic */ CompoundTag jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$get$tag() {
        return this.tag;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_BlockEntityData$set$tag(CompoundTag compoundTag) {
        this.tag = compoundTag;
    }
}

