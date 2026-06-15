/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.data.predicate;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.ArrayType;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="type", type=PredicateType.class), @RecordComponents.Value(name="predicate", type=Tag.class)})
@NestMembers(value={PredicateType.class, 2.class, 1.class})
public final class DataComponentPredicate
extends J_L_Record {
    private final PredicateType type;
    private final Tag predicate;
    public static final Type<DataComponentPredicate> TYPE1_21_5 = new Type<DataComponentPredicate>(DataComponentPredicate.class){

        @Override
        public DataComponentPredicate read(ByteBuf buffer) {
            int id = Types.VAR_INT.readPrimitive(buffer);
            Tag predicate = (Tag)Types.TAG.read(buffer);
            return new DataComponentPredicate(id, predicate);
        }

        @Override
        public void write(ByteBuf buffer, DataComponentPredicate value) {
            Types.VAR_INT.writePrimitive(buffer, value.type().id());
            Types.TAG.write(buffer, value.predicate());
        }
    };
    public static final Type<DataComponentPredicate[]> ARRAY_TYPE1_21_5 = new ArrayType<DataComponentPredicate>(TYPE1_21_5, 64);
    public static final Type<DataComponentPredicate> TYPE1_21_11 = new Type<DataComponentPredicate>(DataComponentPredicate.class){

        @Override
        public DataComponentPredicate read(ByteBuf buffer) {
            boolean isPredicateType = Types.BOOLEAN.read(buffer);
            PredicateType type = new PredicateType(Types.VAR_INT.readPrimitive(buffer), isPredicateType);
            Tag predicate = (Tag)Types.TAG.read(buffer);
            return new DataComponentPredicate(type, predicate);
        }

        @Override
        public void write(ByteBuf buffer, DataComponentPredicate value) {
            Types.BOOLEAN.write(buffer, (Boolean)value.type().isPredicateType());
            Types.VAR_INT.writePrimitive(buffer, value.type().id());
            Types.TAG.write(buffer, value.predicate());
        }
    };
    public static final Type<DataComponentPredicate[]> ARRAY_TYPE1_21_11 = new ArrayType<DataComponentPredicate>(TYPE1_21_11, 64);

    public DataComponentPredicate(int predicateType, Tag predicate) {
        this(PredicateType.ofPredicateType(predicateType), predicate);
    }

    public DataComponentPredicate(PredicateType type, Tag predicate) {
        this.type = type;
        this.predicate = predicate;
    }

    @Override
    public final String toString() {
        return DataComponentPredicate.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return DataComponentPredicate.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return DataComponentPredicate.jvmdowngrader$equals$equals(this, o);
    }

    public PredicateType type() {
        return this.type;
    }

    public Tag predicate() {
        return this.predicate;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(DataComponentPredicate dataComponentPredicate) {
        DataComponentPredicate dataComponentPredicate2 = dataComponentPredicate;
        return "DataComponentPredicate[" + "type=" + dataComponentPredicate.type + ", " + "predicate=" + dataComponentPredicate.predicate + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(DataComponentPredicate dataComponentPredicate) {
        Object[] objectArray = new Object[]{dataComponentPredicate.type, dataComponentPredicate.predicate};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(DataComponentPredicate dataComponentPredicate, Object object) {
        if (dataComponentPredicate == object) {
            return true;
        }
        if (object != null && object instanceof DataComponentPredicate) {
            DataComponentPredicate dataComponentPredicate2 = (DataComponentPredicate)object;
            if (Objects.equals(dataComponentPredicate.type, dataComponentPredicate2.type) && Objects.equals(dataComponentPredicate.predicate, dataComponentPredicate2.predicate)) {
                return true;
            }
        }
        return false;
    }

    @RecordComponents(value={@RecordComponents.Value(name="id", type=int.class), @RecordComponents.Value(name="isPredicateType", type=boolean.class)})
    @NestHost(value=DataComponentPredicate.class)
    public static final class PredicateType
    extends J_L_Record {
        private final int id;
        private final boolean isPredicateType;

        public PredicateType(int id, boolean isPredicateType) {
            this.id = id;
            this.isPredicateType = isPredicateType;
        }

        public static PredicateType ofPredicateType(int id) {
            return new PredicateType(id, true);
        }

        public static PredicateType ofDataComponentType(int id) {
            return new PredicateType(id, false);
        }

        @Override
        public final String toString() {
            return PredicateType.jvmdowngrader$toString$toString(this);
        }

        @Override
        public final int hashCode() {
            return PredicateType.jvmdowngrader$hashCode$hashCode(this);
        }

        @Override
        public final boolean equals(Object o) {
            return PredicateType.jvmdowngrader$equals$equals(this, o);
        }

        public int id() {
            return this.id;
        }

        public boolean isPredicateType() {
            return this.isPredicateType;
        }

        private static /* synthetic */ String jvmdowngrader$toString$toString(PredicateType predicateType) {
            PredicateType predicateType2 = predicateType;
            return "DataComponentPredicate$PredicateType[" + "id=" + predicateType.id + ", " + "isPredicateType=" + predicateType.isPredicateType + "]";
        }

        private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(PredicateType predicateType) {
            Object[] objectArray = new Object[]{predicateType.id, predicateType.isPredicateType};
            return Arrays.hashCode(objectArray);
        }

        private static /* synthetic */ boolean jvmdowngrader$equals$equals(PredicateType predicateType, Object object) {
            if (predicateType == object) {
                return true;
            }
            if (object != null && object instanceof PredicateType) {
                PredicateType predicateType2 = (PredicateType)object;
                if (predicateType.id == predicateType2.id && predicateType.isPredicateType == predicateType2.isPredicateType) {
                    return true;
                }
            }
            return false;
        }
    }
}

