/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.inventory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.ClientSlotChangeEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.inventory.SilentHotbarState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010#\u001a\u00020\u00132\b\b\u0002\u0010$\u001a\u00020\u00132\b\b\u0002\u0010%\u001a\u00020\u0013\u00a2\u0006\u0002\u0010&J\u001c\u0010'\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010#\u001a\u00020\u0013J\u0010\u0010(\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0006\u0010)\u001a\u00020\u001eJ\u000e\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0013J+\u0010,\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010.\u001a\u00020\u0013H\u0002\u00a2\u0006\u0002\u0010/J\b\u00106\u001a\u00020\u0013H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0015\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0019R\u0013\u00100\u001a\u00020\u001e\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u00104\u001a\u00020\u001e\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b5\u00102\u00a8\u00067"}, d2={"Lnet/ccbluex/avocado/utils/inventory/SilentHotbar;", "Lnet/ccbluex/avocado/event/Listenable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "hotbarState", "Lnet/ccbluex/avocado/utils/inventory/SilentHotbarState;", "getHotbarState", "()Lnet/ccbluex/avocado/utils/inventory/SilentHotbarState;", "setHotbarState", "(Lnet/ccbluex/avocado/utils/inventory/SilentHotbarState;)V", "ticksSinceLastUpdate", "", "originalSlot", "Ljava/lang/Integer;", "currentSlot", "getCurrentSlot", "()I", "modifiedThisTick", "", "getModifiedThisTick", "()Z", "ignoreSlotChange", "getIgnoreSlotChange", "setIgnoreSlotChange", "(Z)V", "pressedAtSlot", "getPressedAtSlot", "setPressedAtSlot", "selectSlotSilently", "", "requester", "", "slot", "ticksUntilReset", "immediate", "render", "resetManually", "(Ljava/lang/Object;ILjava/lang/Integer;ZZZ)V", "resetSlot", "isSlotModified", "updateSilentSlot", "renderSlot", "option", "shouldReset", "other", "keyPressCheck", "(ILjava/lang/Integer;Z)Z", "onSlotChange", "getOnSlotChange", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "handleEvents", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSilentHotbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SilentHotbar.kt\nnet/ccbluex/avocado/utils/inventory/SilentHotbar\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,150:1\n22#2,7:151\n22#2,7:158\n*S KotlinDebug\n*F\n+ 1 SilentHotbar.kt\nnet/ccbluex/avocado/utils/inventory/SilentHotbar\n*L\n105#1:151,7\n128#1:158,7\n*E\n"})
public final class SilentHotbar
implements Listenable,
MinecraftInstance {
    @NotNull
    public static final SilentHotbar INSTANCE;
    @Nullable
    private static SilentHotbarState hotbarState;
    private static int ticksSinceLastUpdate;
    @Nullable
    private static Integer originalSlot;
    private static boolean ignoreSlotChange;
    private static boolean pressedAtSlot;
    @NotNull
    private static final Unit onSlotChange;
    @NotNull
    private static final Unit onPacket;

    private SilentHotbar() {
    }

    @Nullable
    public final SilentHotbarState getHotbarState() {
        return hotbarState;
    }

    public final void setHotbarState(@Nullable SilentHotbarState silentHotbarState) {
        hotbarState = silentHotbarState;
    }

    public final int getCurrentSlot() {
        Object object;
        SilentHotbarState silentHotbarState = hotbarState;
        return silentHotbarState != null ? silentHotbarState.getEnforcedSlot() : ((object = this.getMc().thePlayer) != null && (object = ((EntityPlayerSP)object).inventory) != null ? ((InventoryPlayer)object).currentItem : 0);
    }

    public final boolean getModifiedThisTick() {
        return ticksSinceLastUpdate == 0 && hotbarState != null;
    }

    public final boolean getIgnoreSlotChange() {
        return ignoreSlotChange;
    }

    public final void setIgnoreSlotChange(boolean bl) {
        ignoreSlotChange = bl;
    }

    public final boolean getPressedAtSlot() {
        return pressedAtSlot;
    }

    public final void setPressedAtSlot(boolean bl) {
        pressedAtSlot = bl;
    }

    public final void selectSlotSilently(@Nullable Object requester, int slot, @Nullable Integer ticksUntilReset, boolean immediate, boolean render, boolean resetManually) {
        block2: {
            if (originalSlot == null) {
                Object object = this.getMc().thePlayer;
                originalSlot = object != null && (object = ((EntityPlayerSP)object).inventory) != null ? Integer.valueOf(((InventoryPlayer)object).currentItem) : Integer.valueOf(0);
            }
            hotbarState = new SilentHotbarState(slot, requester, ticksUntilReset, render, resetManually);
            ticksSinceLastUpdate = 0;
            if (!immediate) break block2;
            PlayerControllerMP playerControllerMP = this.getMc().playerController;
            if (playerControllerMP != null) {
                playerControllerMP.syncCurrentPlayItem();
            }
        }
    }

    public static /* synthetic */ void selectSlotSilently$default(SilentHotbar silentHotbar, Object object, int n, Integer n2, boolean bl, boolean bl2, boolean bl3, int n3, Object object2) {
        if ((n3 & 4) != 0) {
            n2 = null;
        }
        if ((n3 & 8) != 0) {
            bl = false;
        }
        if ((n3 & 0x10) != 0) {
            bl2 = true;
        }
        if ((n3 & 0x20) != 0) {
            bl3 = false;
        }
        silentHotbar.selectSlotSilently(object, n, n2, bl, bl2, bl3);
    }

    public final void resetSlot(@Nullable Object requester, boolean immediate) {
        block3: {
            SilentHotbarState silentHotbarState = hotbarState;
            if (silentHotbarState == null) {
                return;
            }
            SilentHotbarState state = silentHotbarState;
            if (requester != null && !Intrinsics.areEqual(state.getRequester(), requester)) break block3;
            hotbarState = null;
            originalSlot = null;
            if (requester != null && immediate) {
                PlayerControllerMP playerControllerMP = this.getMc().playerController;
                if (playerControllerMP != null) {
                    playerControllerMP.syncCurrentPlayItem();
                }
            }
        }
    }

    public static /* synthetic */ void resetSlot$default(SilentHotbar silentHotbar, Object object, boolean bl, int n, Object object2) {
        if ((n & 1) != 0) {
            object = null;
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        silentHotbar.resetSlot(object, bl);
    }

    public final boolean isSlotModified(@Nullable Object requester) {
        SilentHotbarState silentHotbarState = hotbarState;
        return Intrinsics.areEqual(silentHotbarState != null ? silentHotbarState.getRequester() : null, requester);
    }

    public final void updateSilentSlot() {
        pressedAtSlot = false;
        SilentHotbarState silentHotbarState = hotbarState;
        if (silentHotbarState == null) {
            return;
        }
        SilentHotbarState hotbarState = silentHotbarState;
        Integer n = hotbarState.getResetTicks();
        if (n != null) {
            int ticksUntilReset = ((Number)n).intValue();
            boolean bl = false;
            if (ticksSinceLastUpdate >= ticksUntilReset) {
                SilentHotbar.resetSlot$default(INSTANCE, hotbarState.getRequester(), false, 2, null);
                return;
            }
        }
        int n2 = ticksSinceLastUpdate;
        ticksSinceLastUpdate = n2 + 1;
    }

    public final int renderSlot(boolean option) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return 0;
        }
        EntityPlayerSP player = entityPlayerSP;
        int original = player.inventory.currentItem;
        SilentHotbarState silentHotbarState = hotbarState;
        if (silentHotbarState == null) {
            return original;
        }
        SilentHotbarState state = silentHotbarState;
        return option || state.getRender() ? this.getCurrentSlot() : original;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean shouldReset(int slot, Integer other, boolean keyPressCheck) {
        Integer n = other;
        if (n != null && slot == n) {
            if (!keyPressCheck) return false;
        }
        SilentHotbarState silentHotbarState = hotbarState;
        if (silentHotbarState == null) return false;
        if (!silentHotbarState.getResetManually()) return false;
        return true;
    }

    static /* synthetic */ boolean shouldReset$default(SilentHotbar silentHotbar, int n, Integer n2, boolean bl, int n3, Object object) {
        if ((n3 & 2) != 0) {
            n2 = originalSlot;
        }
        if ((n3 & 4) != 0) {
            bl = false;
        }
        return silentHotbar.shouldReset(n, n2, bl);
    }

    @NotNull
    public final Unit getOnSlotChange() {
        return onSlotChange;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    public boolean handleEvents() {
        return this.getMc().thePlayer != null && this.getMc().theWorld != null;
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

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final Unit onSlotChange$lambda$1(ClientSlotChangeEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (ignoreSlotChange) {
            event2.setModifiedSlot(event2.getSupposedSlot());
            originalSlot = null;
            ignoreSlotChange = false;
            return Unit.INSTANCE;
        }
        if (originalSlot != null) {
            if (INSTANCE.shouldReset(event2.getSupposedSlot(), originalSlot, pressedAtSlot)) {
                SilentHotbar.resetSlot$default(INSTANCE, null, false, 3, null);
                event2.setModifiedSlot(event2.getSupposedSlot());
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$2(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (!(packet instanceof C09PacketHeldItemChange)) {
            return Unit.INSTANCE;
        }
        if (SilentHotbar.shouldReset$default(INSTANCE, ((C09PacketHeldItemChange)packet).getSlotId(), INSTANCE.getCurrentSlot(), false, 4, null)) {
            SilentHotbar.resetSlot$default(INSTANCE, null, false, 3, null);
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        INSTANCE = new SilentHotbar();
        Listenable listenable = INSTANCE;
        Function1<Event, Unit> action$iv = SilentHotbar::onSlotChange$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(ClientSlotChangeEvent.class, new EventHook<ClientSlotChangeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onSlotChange = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = SilentHotbar::onPacket$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<ClientSlotChangeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

