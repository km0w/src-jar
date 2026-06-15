/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.TransformingType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.Rewritable;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="key", type=Key.class)})
public final class ItemModel
extends J_L_Record
implements Rewritable {
    private final Key key;
    public static final Type<ItemModel> TYPE = TransformingType.of(Types.IDENTIFIER, ItemModel.class, ItemModel::new, ItemModel::key);

    public ItemModel(Key key) {
        this.key = key;
    }

    @Override
    public ItemModel rewrite(UserConnection connection, Protocol<?, ?, ?, ?> protocol, boolean clientbound) {
        String type = this.key().toString();
        String mappedType = Rewritable.rewriteItem(protocol, clientbound, type);
        return mappedType == null || type.equals(mappedType) ? this : new ItemModel(Key.of(mappedType));
    }

    @Override
    public final String toString() {
        return ItemModel.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return ItemModel.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return ItemModel.jvmdowngrader$equals$equals(this, o);
    }

    public Key key() {
        return this.key;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(ItemModel itemModel) {
        ItemModel itemModel2 = itemModel;
        return "ItemModel[" + "key=" + itemModel.key + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(ItemModel itemModel) {
        Object[] objectArray = new Object[]{itemModel.key};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(ItemModel itemModel, Object object) {
        if (itemModel == object) {
            return true;
        }
        if (object != null && object instanceof ItemModel) {
            ItemModel itemModel2 = (ItemModel)object;
            if (Objects.equals(itemModel.key, itemModel2.key)) {
                return true;
            }
        }
        return false;
    }
}

