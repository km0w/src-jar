/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.connection;

import com.google.common.cache.CacheBuilder;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.data.item.ItemHasher;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.platform.ViaInjector;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.packet.PacketTracker;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.VarIntType;
import com.viaversion.viaversion.connection.ProtocolInfoImpl;
import com.viaversion.viaversion.exception.CancelException;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectOpenHashMap;
import com.viaversion.viaversion.protocol.packet.PacketWrapperImpl;
import com.viaversion.viaversion.util.ChatColorUtil;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.CodecException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import org.checkerframework.checker.nullness.qual.Nullable;

public class UserConnectionImpl
implements UserConnection {
    private static final int PASSTHROUGH_DATA_BYTES = 18;
    private static final AtomicLong IDS = new AtomicLong();
    private final long id = IDS.incrementAndGet();
    private final Map<Class<?>, StorableObject> storedObjects = new ConcurrentHashMap();
    private final Map<Class<? extends Protocol>, EntityTracker> entityTrackers = new Reference2ObjectOpenHashMap<Class<? extends Protocol>, EntityTracker>();
    private final Map<Class<? extends Protocol>, ItemHasher> itemHashers = new Reference2ObjectOpenHashMap<Class<? extends Protocol>, ItemHasher>();
    private final Map<Class<? extends Protocol>, ClientWorld> clientWorlds = new Reference2ObjectOpenHashMap<Class<? extends Protocol>, ClientWorld>();
    private final PacketTracker packetTracker = new PacketTracker(this);
    private final Set<UUID> passthroughTokens = Collections.newSetFromMap(CacheBuilder.newBuilder().expireAfterWrite(10L, TimeUnit.SECONDS).build().asMap());
    private final ProtocolInfo protocolInfo = new ProtocolInfoImpl();
    private final Channel channel;
    private final boolean clientSide;
    private boolean active = true;
    private boolean pendingDisconnect;

    public UserConnectionImpl(@Nullable Channel channel, boolean clientSide) {
        this.channel = channel;
        this.clientSide = clientSide;
    }

    public UserConnectionImpl(@Nullable Channel channel) {
        this(channel, false);
    }

    @Override
    public <T extends StorableObject> @Nullable T get(Class<T> objectClass) {
        return (T)this.storedObjects.get(objectClass);
    }

    @Override
    public boolean has(Class<? extends StorableObject> objectClass) {
        return this.storedObjects.containsKey(objectClass);
    }

    @Override
    public <T extends StorableObject> @Nullable T remove(Class<T> objectClass) {
        StorableObject object = this.storedObjects.remove(objectClass);
        if (object != null) {
            object.onRemove();
        }
        return (T)object;
    }

    @Override
    public void put(StorableObject object) {
        StorableObject previousObject = this.storedObjects.put(object.getClass(), object);
        if (previousObject != null) {
            previousObject.onRemove();
        }
    }

    @Override
    public Collection<EntityTracker> getEntityTrackers() {
        return this.entityTrackers.values();
    }

    @Override
    public <T extends EntityTracker> @Nullable T getEntityTracker(Class<? extends Protocol> protocolClass) {
        return (T)this.entityTrackers.get(protocolClass);
    }

    @Override
    public void addEntityTracker(Class<? extends Protocol> protocolClass, EntityTracker tracker) {
        this.entityTrackers.putIfAbsent(protocolClass, tracker);
    }

    @Override
    public void addItemHasher(Class<? extends Protocol> protocolClass, ItemHasher itemHasher) {
        this.itemHashers.putIfAbsent(protocolClass, itemHasher);
    }

    @Override
    public <T extends ItemHasher> @Nullable T getItemHasher(Class<? extends Protocol> protocolClass) {
        return (T)this.itemHashers.get(protocolClass);
    }

    @Override
    public <T extends ClientWorld> @Nullable T getClientWorld(Class<? extends Protocol> protocolClass) {
        return (T)this.clientWorlds.get(protocolClass);
    }

    @Override
    public void addClientWorld(Class<? extends Protocol> protocolClass, ClientWorld clientWorld) {
        this.clientWorlds.putIfAbsent(protocolClass, clientWorld);
    }

    @Override
    public void clearStoredObjects() {
        for (StorableObject object : this.storedObjects.values()) {
            object.onRemove();
        }
        this.storedObjects.clear();
        this.entityTrackers.clear();
        this.itemHashers.clear();
        this.clientWorlds.clear();
    }

    @Override
    public void sendRawPacket(ByteBuf packet) {
        this.sendRawPacket(packet, true);
    }

    @Override
    public void scheduleSendRawPacket(ByteBuf packet) {
        this.sendRawPacket(packet, false);
    }

    private void sendRawPacket(ByteBuf packet, boolean currentThread) {
        if (currentThread) {
            this.sendRawPacketNow(packet);
        } else {
            try {
                this.channel.eventLoop().execute(() -> this.sendRawPacketNow(packet));
            }
            catch (Throwable e2) {
                packet.release();
                e2.printStackTrace();
            }
        }
    }

    private void sendRawPacketNow(ByteBuf buf) {
        ChannelPipeline pipeline = this.getChannel().pipeline();
        ViaInjector injector = Via.getManager().getInjector();
        if (this.clientSide) {
            pipeline.context(injector.getDecoderName()).fireChannelRead(buf);
        } else {
            pipeline.context(injector.getEncoderName()).writeAndFlush(buf);
        }
    }

    @Override
    public ChannelFuture sendRawPacketFuture(ByteBuf packet) {
        if (this.clientSide) {
            this.getChannel().pipeline().context(Via.getManager().getInjector().getDecoderName()).fireChannelRead(packet);
            return this.getChannel().newSucceededFuture();
        }
        return this.channel.pipeline().context(Via.getManager().getInjector().getEncoderName()).writeAndFlush(packet);
    }

    @Override
    public PacketTracker getPacketTracker() {
        return this.packetTracker;
    }

    @Override
    public void disconnect(String reason) {
        if (!this.channel.isOpen() || this.pendingDisconnect) {
            return;
        }
        this.pendingDisconnect = true;
        if (this.isServerSide()) {
            Via.getPlatform().runSync(() -> {
                if (!Via.getPlatform().kickPlayer(this, ChatColorUtil.translateAlternateColorCodes(reason))) {
                    this.channel.close();
                }
            });
        } else {
            this.channel.close();
        }
    }

    @Override
    public void sendRawPacketToServer(ByteBuf packet) {
        if (this.clientSide) {
            this.sendRawPacketToServerClientSide(packet, true);
        } else {
            this.sendRawPacketToServerServerSide(packet, true);
        }
    }

    @Override
    public void scheduleSendRawPacketToServer(ByteBuf packet) {
        if (this.clientSide) {
            this.sendRawPacketToServerClientSide(packet, false);
        } else {
            this.sendRawPacketToServerServerSide(packet, false);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void sendRawPacketToServerServerSide(ByteBuf packet, boolean currentThread) {
        block7: {
            int initialCapacity = this.active ? packet.readableBytes() + 18 : packet.readableBytes();
            ByteBuf buf = packet.alloc().buffer(initialCapacity);
            try {
                ChannelHandlerContext context = PipelineUtil.getPreviousContext(Via.getManager().getInjector().getDecoderName(), this.channel.pipeline());
                if (this.shouldTransformPacket()) {
                    Types.VAR_INT.writePrimitive(buf, 1000);
                    Types.UUID.write(buf, this.generatePassthroughToken());
                }
                buf.writeBytes(packet);
                if (currentThread) {
                    this.fireChannelRead(context, buf);
                    break block7;
                }
                try {
                    this.channel.eventLoop().execute(() -> this.fireChannelRead(context, buf));
                }
                catch (Throwable t) {
                    buf.release();
                    throw t;
                }
            }
            finally {
                packet.release();
            }
        }
    }

    private void fireChannelRead(@Nullable ChannelHandlerContext context, ByteBuf buf) {
        if (context != null) {
            context.fireChannelRead(buf);
        } else {
            this.channel.pipeline().fireChannelRead(buf);
        }
    }

    private void sendRawPacketToServerClientSide(ByteBuf packet, boolean currentThread) {
        if (currentThread) {
            this.writeAndFlush(packet);
        } else {
            try {
                this.getChannel().eventLoop().execute(() -> this.writeAndFlush(packet));
            }
            catch (Throwable e2) {
                e2.printStackTrace();
                packet.release();
            }
        }
    }

    private void writeAndFlush(ByteBuf buf) {
        this.getChannel().pipeline().context(Via.getManager().getInjector().getEncoderName()).writeAndFlush(buf);
    }

    @Override
    public boolean checkServerboundPacket(int bytes) {
        if (this.pendingDisconnect) {
            return false;
        }
        if (!this.packetTracker.isPacketLimiterEnabled()) {
            return true;
        }
        this.packetTracker.incrementReceived(bytes);
        return !this.packetTracker.exceedsLimits();
    }

    @Override
    public boolean checkClientboundPacket() {
        this.packetTracker.incrementSent();
        return true;
    }

    @Override
    public boolean shouldTransformPacket() {
        return this.active;
    }

    @Override
    public void transformClientbound(ByteBuf buf, Function<Throwable, CodecException> cancelSupplier) throws InformativeException, CodecException {
        this.transform(buf, Direction.CLIENTBOUND, cancelSupplier);
    }

    @Override
    public void transformServerbound(ByteBuf buf, Function<Throwable, CodecException> cancelSupplier) throws InformativeException, CodecException {
        this.transform(buf, Direction.SERVERBOUND, cancelSupplier);
    }

    private void transform(ByteBuf buf, Direction direction, Function<Throwable, CodecException> cancelSupplier) throws InformativeException, CodecException {
        if (!buf.isReadable()) {
            return;
        }
        int id = Types.VAR_INT.readPrimitive(buf);
        if (id == 1000) {
            if (!this.passthroughTokens.remove(Types.UUID.read(buf))) {
                throw new IllegalArgumentException("Invalid token");
            }
            return;
        }
        int valuesReaderIndex = buf.readerIndex();
        PacketWrapperImpl wrapper = new PacketWrapperImpl(id, buf, (UserConnection)this);
        try {
            this.protocolInfo.getPipeline().transform(direction, this.protocolInfo.getState(direction), wrapper);
        }
        catch (CancelException ex) {
            throw cancelSupplier.apply(ex);
        }
        this.writeToBuffer(wrapper, buf, id, valuesReaderIndex);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void writeToBuffer(PacketWrapperImpl wrapper, ByteBuf buf, int originalId, int originalReaderIndex) {
        int remainingBytes = buf.readableBytes();
        if (buf.readerIndex() == originalReaderIndex && wrapper.areStoredPacketValuesEmpty()) {
            if (wrapper.getId() == originalId) {
                buf.setIndex(0, originalReaderIndex + remainingBytes);
                return;
            }
            if (VarIntType.varIntLength(wrapper.getId()) == VarIntType.varIntLength(originalId)) {
                buf.setIndex(0, 0);
                Types.VAR_INT.writePrimitive(buf, wrapper.getId());
                buf.writerIndex(originalReaderIndex + remainingBytes);
                return;
            }
        }
        ByteBuf remainingBuf = buf.alloc().buffer(remainingBytes, remainingBytes);
        try {
            remainingBuf.writeBytes(buf, remainingBytes);
            buf.setIndex(0, 0);
            wrapper.writeProcessedValues(buf);
            buf.writeBytes(remainingBuf);
        }
        finally {
            remainingBuf.release();
        }
    }

    @Override
    public long getId() {
        return this.id;
    }

    @Override
    public @Nullable Channel getChannel() {
        return this.channel;
    }

    @Override
    public ProtocolInfo getProtocolInfo() {
        return this.protocolInfo;
    }

    @Override
    public Map<Class<?>, StorableObject> getStoredObjects() {
        return this.storedObjects;
    }

    @Override
    public boolean isActive() {
        return this.active;
    }

    @Override
    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean isPendingDisconnect() {
        return this.pendingDisconnect;
    }

    @Override
    public void setPendingDisconnect(boolean pendingDisconnect) {
        this.pendingDisconnect = pendingDisconnect;
    }

    @Override
    public boolean isClientSide() {
        return this.clientSide;
    }

    @Override
    public UUID generatePassthroughToken() {
        UUID token2 = UUID.randomUUID();
        this.passthroughTokens.add(token2);
        return token2;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UserConnectionImpl that = (UserConnectionImpl)o;
        return this.id == that.id;
    }

    public int hashCode() {
        return Long.hashCode(this.id);
    }
}

