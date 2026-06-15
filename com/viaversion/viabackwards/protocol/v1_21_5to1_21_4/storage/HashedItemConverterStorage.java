/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viabackwards.protocol.v1_21_5to1_21_4.storage;

import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.minecraft.codec.CodecContext;
import com.viaversion.viaversion.api.minecraft.codec.hash.Hasher;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.codec.CodecRegistryContext;
import com.viaversion.viaversion.codec.hash.HashFunction;
import com.viaversion.viaversion.codec.hash.HashOps;

public class HashedItemConverterStorage
implements StorableObject {
    private final Hasher hasher;

    public HashedItemConverterStorage(Protocol<?, ?, ?, ?> protocol) {
        CodecContext.RegistryAccess registryAccess = CodecContext.RegistryAccess.of(protocol);
        CodecRegistryContext context = new CodecRegistryContext(protocol, registryAccess, false);
        this.hasher = new HashOps(context, HashFunction.CRC32C);
    }

    public Hasher hasher() {
        return this.hasher;
    }
}

