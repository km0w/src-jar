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
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.TransformingType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.misc.HolderSetType;
import com.viaversion.viaversion.util.Rewritable;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="items", type=HolderSet.class)})
@NestMembers(value={1.class})
public final class Repairable
extends J_L_Record
implements Rewritable {
    private final HolderSet items;
    public static final Type<Repairable> TYPE = new TransformingType<HolderSet, Repairable>(Types.HOLDER_SET, Repairable.class, Repairable::new, Repairable::items){

        @Override
        public void write(Ops ops, Repairable value) {
            ops.writeMap(map2 -> map2.write("items", new HolderSetType(MappingData.MappingType.ITEM), value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Repairable$get$items()));
        }
    };

    public Repairable(HolderSet items) {
        this.items = items;
    }

    @Override
    public Repairable rewrite(UserConnection connection, Protocol<?, ?, ?, ?> protocol, boolean clientbound) {
        HolderSet items = this.items.rewrite(Rewritable.itemRewriteFunction(protocol, clientbound));
        return this.items == items ? this : new Repairable(items);
    }

    @Override
    public final String toString() {
        return Repairable.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return Repairable.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return Repairable.jvmdowngrader$equals$equals(this, o);
    }

    public HolderSet items() {
        return this.items;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(Repairable repairable) {
        Repairable repairable2 = repairable;
        return "Repairable[" + "items=" + repairable.items + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(Repairable repairable) {
        Object[] objectArray = new Object[]{repairable.items};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(Repairable repairable, Object object) {
        if (repairable == object) {
            return true;
        }
        if (object != null && object instanceof Repairable) {
            Repairable repairable2 = (Repairable)object;
            if (Objects.equals(repairable.items, repairable2.items)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ HolderSet jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Repairable$get$items() {
        return this.items;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Repairable$set$items(HolderSet holderSet) {
        this.items = holderSet;
    }
}

