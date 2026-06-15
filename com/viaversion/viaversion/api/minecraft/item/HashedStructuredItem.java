/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.api.minecraft.item;

import com.viaversion.viaversion.api.minecraft.item.HashedItem;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;

public class HashedStructuredItem
implements HashedItem {
    private final Int2IntMap dataHashes;
    private final IntSet removedData;
    private int identifier;
    private int amount;

    public HashedStructuredItem(int identifier, int amount) {
        this(identifier, amount, new Int2IntOpenHashMap(0), new IntOpenHashSet(0));
    }

    public HashedStructuredItem(int identifier, int amount, Int2IntMap dataHashes, IntSet removedData) {
        this.identifier = identifier;
        this.amount = amount;
        this.dataHashes = dataHashes;
        this.removedData = removedData;
    }

    public static HashedStructuredItem empty() {
        return new HashedStructuredItem(0, 0);
    }

    @Override
    public int identifier() {
        return this.identifier;
    }

    @Override
    public void setIdentifier(int identifier) {
        this.identifier = identifier;
    }

    @Override
    public int amount() {
        return this.amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public Int2IntMap dataHashesById() {
        return this.dataHashes;
    }

    @Override
    public IntSet removedDataIds() {
        return this.removedData;
    }

    @Override
    public HashedItem copy() {
        return new HashedStructuredItem(this.identifier, this.amount, new Int2IntOpenHashMap(this.dataHashes), new IntOpenHashSet(this.removedData));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        HashedStructuredItem that = (HashedStructuredItem)o;
        if (this.identifier != that.identifier) {
            return false;
        }
        if (this.amount != that.amount) {
            return false;
        }
        return this.dataHashes.equals(that.dataHashes) && this.removedData.equals(that.removedData);
    }

    public int hashCode() {
        int result2 = this.dataHashes.hashCode();
        result2 = 31 * result2 + this.removedData.hashCode();
        result2 = 31 * result2 + this.identifier;
        result2 = 31 * result2 + this.amount;
        return result2;
    }

    public String toString() {
        return HashedStructuredItem.jvmdowngrader$concat$toString$1(String.valueOf(this.dataHashes), String.valueOf(this.removedData), this.identifier, this.amount);
    }

    private static /* synthetic */ String jvmdowngrader$concat$toString$1(String string, String string2, int n, int n2) {
        return "HashedStructuredItem{data=Hashes" + string + ", removedData=" + string2 + ", identifier=" + n + ", amount=" + n2 + "}";
    }
}

