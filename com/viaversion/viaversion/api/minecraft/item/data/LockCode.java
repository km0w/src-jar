/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.TransformingType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.Copyable;
import com.viaversion.viaversion.util.Rewritable;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="tag", type=CompoundTag.class)})
public final class LockCode
extends J_L_Record
implements Rewritable,
Copyable {
    private final CompoundTag tag;
    public static final Type<LockCode> TYPE = TransformingType.of(Types.COMPOUND_TAG, LockCode.class, LockCode::new, LockCode::tag);

    public LockCode(CompoundTag tag) {
        this.tag = tag;
    }

    @Override
    public LockCode rewrite(UserConnection connection, Protocol<?, ?, ?, ?> protocol, boolean clientbound) {
        CompoundTag updatedTag = this.tag;
        if (clientbound && protocol.getComponentRewriter() != null) {
            updatedTag = this.tag.copy();
            updatedTag.putString("id", "air");
            protocol.getComponentRewriter().handleShowItem(connection, updatedTag);
            updatedTag.remove("id");
            FullMappings mappings = protocol.getMappingData().getFullItemMappings();
            Tag itemsTag = updatedTag.get("items");
            if (itemsTag != null) {
                HolderSet items = HolderSet.fromTag(itemsTag, key -> mappings.id((String)key));
                items.rewrite(mappings::getNewId);
                updatedTag.put("items", this.toTag(items, mappings));
            }
        }
        return new LockCode(updatedTag);
    }

    private Tag toTag(HolderSet holderSet, FullMappings mappings) {
        if (holderSet.hasTagKey()) {
            return new StringTag(LockCode.jvmdowngrader$concat$toTag$1(holderSet.tagKey()));
        }
        int[] ids = holderSet.ids();
        if (ids.length == 1) {
            return new StringTag(mappings.mappedIdentifier(ids[0]));
        }
        ListTag<StringTag> listTag = new ListTag<StringTag>(StringTag.class);
        for (int id : ids) {
            listTag.add(new StringTag(mappings.mappedIdentifier(id)));
        }
        return listTag;
    }

    @Override
    public LockCode copy() {
        return new LockCode(this.tag.copy());
    }

    @Override
    public final String toString() {
        return LockCode.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return LockCode.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return LockCode.jvmdowngrader$equals$equals(this, o);
    }

    public CompoundTag tag() {
        return this.tag;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(LockCode lockCode) {
        LockCode lockCode2 = lockCode;
        return "LockCode[" + "tag=" + lockCode.tag + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(LockCode lockCode) {
        Object[] objectArray = new Object[]{lockCode.tag};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(LockCode lockCode, Object object) {
        if (lockCode == object) {
            return true;
        }
        if (object != null && object instanceof LockCode) {
            LockCode lockCode2 = (LockCode)object;
            if (Objects.equals(lockCode.tag, lockCode2.tag)) {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ String jvmdowngrader$concat$toTag$1(String string) {
        return "#" + string;
    }
}

