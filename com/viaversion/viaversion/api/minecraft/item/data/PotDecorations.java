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
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.TransformingType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.Copyable;
import com.viaversion.viaversion.util.Rewritable;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="itemIds", type=int[].class)})
@NestMembers(value={1.class})
public final class PotDecorations
extends J_L_Record
implements Copyable,
Rewritable {
    private final int[] itemIds;
    public static final Type<PotDecorations> TYPE = new TransformingType<int[], PotDecorations>(Types.VAR_INT_ARRAY_PRIMITIVE, PotDecorations.class, PotDecorations::new, PotDecorations::itemIds){

        @Override
        public void write(Ops ops, PotDecorations value) {
            ops.writeList(list -> {
                for (int itemId : value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PotDecorations$get$itemIds()) {
                    list.write(Types.IDENTIFIER, ops.context().registryAccess().item(itemId));
                }
            });
        }
    };

    public PotDecorations(int backItem, int leftItem, int rightItem, int frontItem) {
        this(new int[]{backItem, leftItem, rightItem, frontItem});
    }

    public PotDecorations(int[] itemIds) {
        this.itemIds = itemIds;
    }

    public int backItem() {
        return this.item(0);
    }

    public int leftItem() {
        return this.item(1);
    }

    public int rightItem() {
        return this.item(2);
    }

    public int frontItem() {
        return this.item(3);
    }

    private int item(int index) {
        return index < 0 || index >= this.itemIds.length ? -1 : this.itemIds[index];
    }

    @Override
    public PotDecorations rewrite(UserConnection connection, Protocol<?, ?, ?, ?> protocol, boolean clientbound) {
        int[] newItems = new int[this.itemIds.length];
        for (int i2 = 0; i2 < this.itemIds.length; ++i2) {
            newItems[i2] = Rewritable.rewriteItem(protocol, clientbound, this.itemIds[i2]);
        }
        return new PotDecorations(newItems);
    }

    @Override
    public PotDecorations copy() {
        return new PotDecorations(Copyable.copy(this.itemIds));
    }

    @Override
    public final String toString() {
        return PotDecorations.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return PotDecorations.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return PotDecorations.jvmdowngrader$equals$equals(this, o);
    }

    public int[] itemIds() {
        return this.itemIds;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(PotDecorations potDecorations) {
        PotDecorations potDecorations2 = potDecorations;
        return "PotDecorations[" + "itemIds=" + potDecorations.itemIds + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(PotDecorations potDecorations) {
        Object[] objectArray = new Object[]{potDecorations.itemIds};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(PotDecorations potDecorations, Object object) {
        if (potDecorations == object) {
            return true;
        }
        if (object != null && object instanceof PotDecorations) {
            PotDecorations potDecorations2 = (PotDecorations)object;
            if (Objects.equals(potDecorations.itemIds, potDecorations2.itemIds)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ int[] jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PotDecorations$get$itemIds() {
        return this.itemIds;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PotDecorations$set$itemIds(int[] nArray) {
        this.itemIds = nArray;
    }
}

