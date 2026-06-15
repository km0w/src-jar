/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.protocols.v1_21to1_21_2.storage;

import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import java.util.HashSet;
import java.util.Set;

public class ChunkLoadTracker
implements StorableObject {
    private final Set<Long> loadedChunks = new HashSet<Long>();

    public void addChunk(int x, int z) {
        this.loadedChunks.add(ChunkPosition.chunkKey(x, z));
    }

    public void removeChunk(int x, int z) {
        this.loadedChunks.remove(ChunkPosition.chunkKey(x, z));
    }

    public boolean isChunkLoaded(int x, int z) {
        return this.loadedChunks.contains(ChunkPosition.chunkKey(x, z));
    }

    public void clear() {
        this.loadedChunks.clear();
    }
}

