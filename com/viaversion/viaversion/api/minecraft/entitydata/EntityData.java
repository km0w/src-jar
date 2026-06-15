/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.api.minecraft.entitydata;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class EntityData {
    private int id;
    private EntityDataType dataType;
    private Object value;

    public EntityData(int id, EntityDataType dataType, @Nullable Object value) {
        this.id = id;
        this.dataType = dataType;
        this.value = this.checkValue(dataType, value);
    }

    public int id() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public EntityDataType dataType() {
        return this.dataType;
    }

    public void setDataType(EntityDataType dataType) {
        this.checkValue(dataType, this.value);
        this.dataType = dataType;
    }

    public <T> @Nullable T value() {
        return (T)this.value;
    }

    public @Nullable Object getValue() {
        return this.value;
    }

    public void setValue(@Nullable Object value) {
        this.value = this.checkValue(this.dataType, value);
    }

    public void setTypeAndValue(EntityDataType dataType, @Nullable Object value) {
        this.value = this.checkValue(dataType, value);
        this.dataType = dataType;
    }

    private Object checkValue(EntityDataType dataType, @Nullable Object value) {
        Preconditions.checkNotNull(dataType);
        if (value != null && !dataType.type().getOutputClass().isAssignableFrom(value.getClass())) {
            throw new IllegalArgumentException(EntityData.jvmdowngrader$concat$checkValue$1(String.valueOf(dataType), String.valueOf(value), value.getClass().getSimpleName()));
        }
        return value;
    }

    @Deprecated
    public void setDataTypeUnsafe(EntityDataType type) {
        this.dataType = type;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        EntityData entityData = (EntityData)o;
        if (this.id != entityData.id) {
            return false;
        }
        if (this.dataType != entityData.dataType) {
            return false;
        }
        return Objects.equals(this.value, entityData.value);
    }

    public int hashCode() {
        int result2 = this.id;
        result2 = 31 * result2 + this.dataType.hashCode();
        result2 = 31 * result2 + (this.value != null ? this.value.hashCode() : 0);
        return result2;
    }

    public String toString() {
        return EntityData.jvmdowngrader$concat$toString$1(this.id, String.valueOf(this.dataType), String.valueOf(this.value));
    }

    private static /* synthetic */ String jvmdowngrader$concat$checkValue$1(String string, String string2, String string3) {
        return "Entity data value and dataType are incompatible. Type=" + string + ", value=" + string2 + " (" + string3 + ")";
    }

    private static /* synthetic */ String jvmdowngrader$concat$toString$1(int n, String string, String string2) {
        return "EntityData{id=" + n + ", dataType=" + string + ", value=" + string2 + "}";
    }
}

