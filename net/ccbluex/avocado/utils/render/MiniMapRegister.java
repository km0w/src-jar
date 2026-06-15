/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002%&B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fJ\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\u0006\u0010\u001f\u001a\u00020\u0018J\u0016\u0010 \u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010!\u001a\u00020\u0014R*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u000bj\b\u0012\u0004\u0012\u00020\u0007`\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001a\u001a\u00020\u0014\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\"\u001a\u00020\u0007*\u00020\f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010$\u00a8\u0006'"}, d2={"Lnet/ccbluex/avocado/utils/render/MiniMapRegister;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "chunkTextureMap", "Ljava/util/HashMap;", "Lnet/ccbluex/avocado/utils/render/MiniMapRegister$ChunkLocation;", "Lnet/ccbluex/avocado/utils/render/MiniMapRegister$MiniMapTexture;", "Lkotlin/collections/HashMap;", "queuedChunkUpdates", "Ljava/util/HashSet;", "Lnet/minecraft/world/chunk/Chunk;", "Lkotlin/collections/HashSet;", "queuedChunkDeletions", "deleteAllChunks", "", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "updateChunk", "", "chunk", "getChunkTextureAt", "x", "", "z", "onRender2D", "getOnRender2D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "updateChunks", "getLoadedChunkCount", "unloadChunk", "unloadAllChunks", "location", "getLocation", "(Lnet/minecraft/world/chunk/Chunk;)Lnet/ccbluex/avocado/utils/render/MiniMapRegister$ChunkLocation;", "MiniMapTexture", "ChunkLocation", "Avocado"})
@SourceDebugExtension(value={"SMAP\nMiniMapRegister.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiniMapRegister.kt\nnet/ccbluex/avocado/utils/render/MiniMapRegister\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,114:1\n1#2:115\n1863#3,2:116\n1863#3,2:118\n1863#3:120\n1864#3:128\n381#4,7:121\n22#5,7:129\n*S KotlinDebug\n*F\n+ 1 MiniMapRegister.kt\nnet/ccbluex/avocado/utils/render/MiniMapRegister\n*L\n46#1:116,2\n51#1:118,2\n57#1:120\n57#1:128\n58#1:121,7\n36#1:129,7\n*E\n"})
public final class MiniMapRegister
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final MiniMapRegister INSTANCE;
    @NotNull
    private static final HashMap<ChunkLocation, MiniMapTexture> chunkTextureMap;
    @NotNull
    private static final HashSet<Chunk> queuedChunkUpdates;
    @NotNull
    private static final HashSet<ChunkLocation> queuedChunkDeletions;
    private static boolean deleteAllChunks;
    @NotNull
    private static final ReentrantReadWriteLock lock;
    @NotNull
    private static final Unit onRender2D;

    private MiniMapRegister() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void updateChunk(@NotNull Chunk chunk) {
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        ReentrantReadWriteLock reentrantReadWriteLock = lock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int n = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int j = 0; j < n; ++j) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            boolean bl = false;
            ((Collection)queuedChunkUpdates).add(chunk);
            Unit unit = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                readLock.lock();
            }
            writeLock.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public final MiniMapTexture getChunkTextureAt(int x, int z) {
        MiniMapTexture miniMapTexture;
        ReentrantReadWriteLock.ReadLock readLock = lock.readLock();
        readLock.lock();
        try {
            boolean bl = false;
            miniMapTexture = chunkTextureMap.get(new ChunkLocation(x, z));
        }
        finally {
            readLock.unlock();
        }
        return miniMapTexture;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    private final void updateChunks() {
        ReentrantReadWriteLock reentrantReadWriteLock = lock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int n = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int j = 0; j < n; ++j) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Object it;
            boolean $i$f$forEach;
            Iterable $this$forEach$iv;
            boolean bl = false;
            if (deleteAllChunks) {
                queuedChunkDeletions.clear();
                queuedChunkUpdates.clear();
                Collection<MiniMapTexture> collection = chunkTextureMap.values();
                Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
                $this$forEach$iv = collection;
                $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    it = (MiniMapTexture)element$iv;
                    boolean bl2 = false;
                    ((MiniMapTexture)it).delete$Avocado();
                }
                chunkTextureMap.clear();
                deleteAllChunks = false;
            } else {
                $this$forEach$iv = queuedChunkDeletions;
                $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    it = (ChunkLocation)element$iv;
                    boolean bl3 = false;
                    MiniMapTexture miniMapTexture = chunkTextureMap.remove(it);
                    if (miniMapTexture == null) continue;
                    miniMapTexture.delete$Avocado();
                }
                queuedChunkDeletions.clear();
            }
            $this$forEach$iv = queuedChunkUpdates;
            $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Object object;
                void $this$getOrPut$iv;
                it = (Chunk)element$iv;
                boolean bl4 = false;
                Map map2 = chunkTextureMap;
                ChunkLocation key$iv = INSTANCE.getLocation((Chunk)it);
                boolean $i$f$getOrPut = false;
                Object value$iv = $this$getOrPut$iv.get(key$iv);
                if (value$iv == null) {
                    boolean bl5 = false;
                    boolean $i$f$updateChunks$lambda$6$lambda$5$stub_for_inlining = false;
                    MiniMapTexture answer$iv = new MiniMapTexture();
                    $this$getOrPut$iv.put(key$iv, answer$iv);
                    object = answer$iv;
                } else {
                    object = value$iv;
                }
                ((MiniMapTexture)object).updateChunkData((Chunk)it);
            }
            queuedChunkUpdates.clear();
            Unit unit = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                readLock.lock();
            }
            writeLock.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final int getLoadedChunkCount() {
        int n;
        ReentrantReadWriteLock.ReadLock readLock = lock.readLock();
        readLock.lock();
        try {
            boolean bl = false;
            n = chunkTextureMap.size();
        }
        finally {
            readLock.unlock();
        }
        return n;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void unloadChunk(int x, int z) {
        ReentrantReadWriteLock reentrantReadWriteLock = lock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int n = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int j = 0; j < n; ++j) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            boolean bl = false;
            ((Collection)queuedChunkDeletions).add(new ChunkLocation(x, z));
            Unit unit = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                readLock.lock();
            }
            writeLock.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void unloadAllChunks() {
        ReentrantReadWriteLock reentrantReadWriteLock = lock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int n = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int j = 0; j < n; ++j) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            boolean bl = false;
            deleteAllChunks = true;
            Unit unit = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                readLock.lock();
            }
            writeLock.unlock();
        }
    }

    private final ChunkLocation getLocation(Chunk $this$location) {
        return new ChunkLocation($this$location.xPosition, $this$location.zPosition);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }

    private static final Unit onRender2D$lambda$2(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.updateChunks();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new MiniMapRegister();
        chunkTextureMap = new HashMap(256);
        queuedChunkUpdates = new HashSet(256);
        queuedChunkDeletions = new HashSet(256);
        lock = new ReentrantReadWriteLock();
        Listenable listenable = INSTANCE;
        Function1<Render2DEvent, Unit> action$iv = MiniMapRegister::onRender2D$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render2DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/utils/render/MiniMapRegister$ChunkLocation;", "", "x", "", "z", "<init>", "(II)V", "getX", "()I", "getZ", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    public static final class ChunkLocation {
        private final int x;
        private final int z;

        public ChunkLocation(int x, int z) {
            this.x = x;
            this.z = z;
        }

        public final int getX() {
            return this.x;
        }

        public final int getZ() {
            return this.z;
        }

        public final int component1() {
            return this.x;
        }

        public final int component2() {
            return this.z;
        }

        @NotNull
        public final ChunkLocation copy(int x, int z) {
            return new ChunkLocation(x, z);
        }

        public static /* synthetic */ ChunkLocation copy$default(ChunkLocation chunkLocation, int n, int n2, int n3, Object object) {
            if ((n3 & 1) != 0) {
                n = chunkLocation.x;
            }
            if ((n3 & 2) != 0) {
                n2 = chunkLocation.z;
            }
            return chunkLocation.copy(n, n2);
        }

        @NotNull
        public String toString() {
            return "ChunkLocation(x=" + this.x + ", z=" + this.z + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.x);
            result2 = result2 * 31 + Integer.hashCode(this.z);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChunkLocation)) {
                return false;
            }
            ChunkLocation chunkLocation = (ChunkLocation)other;
            if (this.x != chunkLocation.x) {
                return false;
            }
            return this.z == chunkLocation.z;
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\r\u0010\u000e\u001a\u00020\u000bH\u0000\u00a2\u0006\u0002\b\u000fJ\b\u0010\u0010\u001a\u00020\u000bH\u0004R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/utils/render/MiniMapRegister$MiniMapTexture;", "", "<init>", "()V", "texture", "Lnet/minecraft/client/renderer/texture/DynamicTexture;", "getTexture", "()Lnet/minecraft/client/renderer/texture/DynamicTexture;", "deleted", "", "updateChunkData", "", "chunk", "Lnet/minecraft/world/chunk/Chunk;", "delete", "delete$Avocado", "finalize", "Avocado"})
    public static final class MiniMapTexture {
        @NotNull
        private final DynamicTexture texture = new DynamicTexture(16, 16);
        private boolean deleted;

        @NotNull
        public final DynamicTexture getTexture() {
            return this.texture;
        }

        public final void updateChunkData(@NotNull Chunk chunk) {
            Intrinsics.checkNotNullParameter(chunk, "chunk");
            int[] rgbValues = this.texture.getTextureData();
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    BlockPos.MutableBlockPos bp = pos.set(x, chunk.getHeightValue(x, z) - 1, z);
                    IBlockState blockState = chunk.getBlockState(bp);
                    rgbValues[rgbValues.length - 1 - (z << 4 | x)] = blockState.getBlock().getMapColor((IBlockState)blockState).colorValue | 0xFF000000;
                }
            }
            this.texture.updateDynamicTexture();
        }

        public final void delete$Avocado() {
            if (!this.deleted) {
                this.texture.deleteGlTexture();
                this.deleted = true;
            }
        }

        protected final void finalize() {
            if (!this.deleted) {
                this.texture.deleteGlTexture();
            }
        }
    }
}

