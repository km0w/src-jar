/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.net.URI;
import java.net.URISyntaxException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/ResourcePackSpoof;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nResourcePackSpoof.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourcePackSpoof.kt\nnet/ccbluex/avocado/features/module/modules/misc/ResourcePackSpoof\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,49:1\n22#2,7:50\n*S KotlinDebug\n*F\n+ 1 ResourcePackSpoof.kt\nnet/ccbluex/avocado/features/module/modules/misc/ResourcePackSpoof\n*L\n23#1:50,7\n*E\n"})
public final class ResourcePackSpoof
extends Module {
    @NotNull
    public static final ResourcePackSpoof INSTANCE;
    @NotNull
    private static final Unit onPacket;

    private ResourcePackSpoof() {
        super("ResourcePackSpoof", Category.MISC, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private static final Unit onPacket$lambda$0(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        S48PacketResourcePackSend s48PacketResourcePackSend = packet instanceof S48PacketResourcePackSend ? (S48PacketResourcePackSend)packet : null;
        if (s48PacketResourcePackSend == null) {
            return Unit.INSTANCE;
        }
        S48PacketResourcePackSend packet2 = s48PacketResourcePackSend;
        String url = packet2.getURL();
        String hash = packet2.getHash();
        try {
            String scheme = new URI(url).getScheme();
            boolean isLevelProtocol = Intrinsics.areEqual("level", scheme);
            if (!(Intrinsics.areEqual("http", scheme) || Intrinsics.areEqual("https", scheme) || isLevelProtocol)) {
                throw new URISyntaxException(url, "Wrong protocol");
            }
            if (isLevelProtocol) {
                Intrinsics.checkNotNull(url);
                if (StringsKt.contains$default((CharSequence)url, "..", false, 2, null) || !StringsKt.endsWith$default(url, "/resources.zip", false, 2, null)) {
                    throw new URISyntaxException(url, "Invalid levelstorage resourcepack path");
                }
            }
            Packet[] packetArray = new Packet[]{new C19PacketResourcePackStatus(packet2.getHash(), C19PacketResourcePackStatus.Action.ACCEPTED), new C19PacketResourcePackStatus(packet2.getHash(), C19PacketResourcePackStatus.Action.SUCCESSFULLY_LOADED)};
            PacketUtils.sendPackets$default(packetArray, false, 2, null);
        }
        catch (URISyntaxException e2) {
            ClientUtils.INSTANCE.getLOGGER().error("Failed to handle resource pack", (Throwable)e2);
            PacketUtils.sendPacket$default(new C19PacketResourcePackStatus(hash, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new ResourcePackSpoof();
        Listenable listenable = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = ResourcePackSpoof::onPacket$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

