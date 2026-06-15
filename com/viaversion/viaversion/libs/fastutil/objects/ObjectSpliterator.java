/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.fastutil.objects;

import java.util.Spliterator;

public interface ObjectSpliterator<K>
extends Spliterator<K> {
    default public long skip(long n) {
        if (n < 0L) {
            throw new IllegalArgumentException("Argument must be nonnegative: " + n);
        }
        long i2 = n;
        while (i2-- != 0L && this.tryAdvance(unused -> {})) {
        }
        return n - i2 - 1L;
    }

    @Override
    public ObjectSpliterator<K> trySplit();
}

