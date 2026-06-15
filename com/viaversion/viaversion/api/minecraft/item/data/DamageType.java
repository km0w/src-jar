/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.type.TransformingType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.EitherType;
import com.viaversion.viaversion.util.Either;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="id", type=Either.class)})
public final class DamageType
extends J_L_Record {
    private final Either<Integer, String> id;
    public static final Type<DamageType> TYPE = TransformingType.of(new EitherType<Integer, String>(Types.VAR_INT, Types.STRING), DamageType.class, DamageType::new, DamageType::id);

    public DamageType(Either<Integer, String> id) {
        this.id = id;
    }

    @Override
    public final String toString() {
        return DamageType.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return DamageType.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return DamageType.jvmdowngrader$equals$equals(this, o);
    }

    public Either<Integer, String> id() {
        return this.id;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(DamageType damageType) {
        DamageType damageType2 = damageType;
        return "DamageType[" + "id=" + damageType.id + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(DamageType damageType) {
        Object[] objectArray = new Object[]{damageType.id};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(DamageType damageType, Object object) {
        if (damageType == object) {
            return true;
        }
        if (object != null && object instanceof DamageType) {
            DamageType damageType2 = (DamageType)object;
            if (Objects.equals(damageType.id, damageType2.id)) {
                return true;
            }
        }
        return false;
    }
}

