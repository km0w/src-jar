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
import com.viaversion.viaversion.api.connection.UserConnection;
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
public final class DebugStickState
extends J_L_Record
implements Rewritable,
Copyable {
    private final CompoundTag tag;
    public static final Type<DebugStickState> TYPE = TransformingType.of(Types.COMPOUND_TAG, DebugStickState.class, DebugStickState::new, DebugStickState::tag);

    public DebugStickState(CompoundTag tag) {
        this.tag = tag;
    }

    @Override
    public DebugStickState rewrite(UserConnection connection, Protocol<?, ?, ?, ?> protocol, boolean clientbound) {
        CompoundTag updatedTag = this.tag;
        if (clientbound && protocol.getMappingData() != null && protocol.getMappingData().changedBlocks() != null) {
            updatedTag = this.tag.copy();
            updatedTag.entrySet().removeIf(entry -> {
                int blockId = protocol.getMappingData().getFullBlockMappings().id((String)entry.getKey());
                return protocol.getMappingData().changedBlocks().contains(blockId);
            });
        }
        return new DebugStickState(updatedTag);
    }

    @Override
    public DebugStickState copy() {
        return new DebugStickState(this.tag.copy());
    }

    @Override
    public final String toString() {
        return DebugStickState.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return DebugStickState.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return DebugStickState.jvmdowngrader$equals$equals(this, o);
    }

    public CompoundTag tag() {
        return this.tag;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(DebugStickState debugStickState) {
        DebugStickState debugStickState2 = debugStickState;
        return "DebugStickState[" + "tag=" + debugStickState.tag + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(DebugStickState debugStickState) {
        Object[] objectArray = new Object[]{debugStickState.tag};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(DebugStickState debugStickState, Object object) {
        if (debugStickState == object) {
            return true;
        }
        if (object != null && object instanceof DebugStickState) {
            DebugStickState debugStickState2 = (DebugStickState)object;
            if (Objects.equals(debugStickState.tag, debugStickState2.tag)) {
                return true;
            }
        }
        return false;
    }
}

