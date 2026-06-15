/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J0\u00108\u001a\u0002022\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020:H\u0002J(\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u00020:2\u0006\u0010C\u001a\u00020:2\u0006\u00109\u001a\u00020:2\u0006\u0010D\u001a\u00020:H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0019\u0010\u0007R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010!\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u000f\u001a\u0004\b\"\u0010\rR\u001b\u0010$\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u000f\u001a\u0004\b%\u0010\rR\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\u0011X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u00100R\u0013\u00101\u001a\u000202\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0013\u00106\u001a\u000202\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b7\u00104R\u0013\u0010?\u001a\u000202\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b@\u00104\u00a8\u0006E"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AntiFireball;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "indicators", "", "getIndicators", "()Z", "indicators$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "swing", "", "getSwing", "()Ljava/lang/String;", "swing$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "fireballTickCheck", "getFireballTickCheck", "fireballTickCheck$delegate", "minFireballTick", "", "getMinFireballTick", "()I", "minFireballTick$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "scale", "getScale", "scale$delegate", "radius", "getRadius", "radius$delegate", "target", "Lnet/minecraft/entity/Entity;", "distance", "getDistance", "setDistance", "(F)V", "displayName", "getDisplayName", "setDisplayName", "(Ljava/lang/String;)V", "onRotationUpdate", "", "getOnRotationUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender2D", "getOnRender2D", "drawArrow", "x", "", "y", "angle", "size", "degrees", "onTick", "getOnTick", "getRotations", "eX", "eZ", "z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAntiFireball.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AntiFireball.kt\nnet/ccbluex/avocado/features/module/modules/player/AntiFireball\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 PlayerExtension.kt\nnet/ccbluex/avocado/utils/extensions/PlayerExtensionKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,184:1\n808#2,11:185\n1053#2:196\n314#3,18:197\n22#4,7:215\n22#4,7:222\n22#4,7:229\n*S KotlinDebug\n*F\n+ 1 AntiFireball.kt\nnet/ccbluex/avocado/features/module/modules/player/AntiFireball\n*L\n56#1:185,11\n57#1:196\n168#1:197,18\n50#1:215,7\n83#1:222,7\n160#1:229,7\n*E\n"})
public final class AntiFireball
extends Module {
    @NotNull
    public static final AntiFireball INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue indicators$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final ListValue swing$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final BoolValue fireballTickCheck$delegate;
    @NotNull
    private static final IntValue minFireballTick$delegate;
    @NotNull
    private static final FloatValue scale$delegate;
    @NotNull
    private static final FloatValue radius$delegate;
    @Nullable
    private static Entity target;
    private static float distance;
    public static String displayName;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onRender2D;
    @NotNull
    private static final Unit onTick;

    private AntiFireball() {
        super("AntiFireball", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getIndicators() {
        return (Boolean)indicators$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final String getSwing() {
        return (String)swing$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final boolean getFireballTickCheck() {
        return (Boolean)fireballTickCheck$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final int getMinFireballTick() {
        return ((Number)minFireballTick$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final float getScale() {
        return ((Number)scale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final float getRadius() {
        return ((Number)radius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    public final float getDistance() {
        return distance;
    }

    public final void setDistance(float f) {
        distance = f;
    }

    @NotNull
    public final String getDisplayName() {
        String string = displayName;
        if (string != null) {
            return string;
        }
        Intrinsics.throwUninitializedPropertyAccessException("displayName");
        return null;
    }

    public final void setDisplayName(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        displayName = string;
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void drawArrow(double x, double y, double angle, double size, double degrees) {
        GL11.glEnable(2848);
        try {
            double arrowSize = size * (double)2;
            double arrowX = x - arrowSize * Math.cos(angle);
            double arrowY = y - arrowSize * Math.sin(angle);
            double arrowAngle1 = angle + Math.toRadians(degrees);
            double arrowAngle2 = angle - Math.toRadians(degrees);
            RenderUtils.INSTANCE.drawLine(x, y, arrowX + arrowSize * Math.cos(arrowAngle1), arrowY + arrowSize * Math.sin(arrowAngle1), (float)size);
            RenderUtils.INSTANCE.drawLine(x, y, arrowX + arrowSize * Math.cos(arrowAngle2), arrowY + arrowSize * Math.sin(arrowAngle2), (float)size);
        }
        finally {
            GL11.glDisable(2848);
        }
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    private final double getRotations(double eX, double eZ, double x, double z) {
        double xDiff = eX - x;
        double zDiff = eZ - z;
        return -(Math.atan2(xDiff, zDiff) * 57.29577951308232);
    }

    private static final boolean minFireballTick_delegate$lambda$0() {
        return INSTANCE.getFireballTickCheck();
    }

    private static final boolean scale_delegate$lambda$1() {
        return INSTANCE.getIndicators();
    }

    private static final boolean radius_delegate$lambda$2() {
        return INSTANCE.getIndicators();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onRotationUpdate$lambda$4(RotationUpdateEvent it) {
        void $this$sortedBy$iv;
        void $this$filterIsInstanceTo$iv$iv;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = AntiFireball.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = AntiFireball.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        target = null;
        List list = world.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
        Iterable $this$filterIsInstance$iv = list;
        boolean $i$f$filterIsInstance = false;
        Iterable iterable = $this$filterIsInstance$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterIsInstanceTo = false;
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (!(element$iv$iv instanceof EntityFireball)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filterIsInstance$iv = (List)destination$iv$iv;
        boolean $i$f$sortedBy = false;
        for (EntityFireball entity : CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(player){
            final /* synthetic */ EntityPlayerSP $player$inlined;
            {
                this.$player$inlined = entityPlayerSP;
            }

            public final int compare(T a2, T b2) {
                EntityFireball it = (EntityFireball)a2;
                boolean bl = false;
                Comparable comparable = Double.valueOf(PlayerExtensionKt.getDistanceToBox(this.$player$inlined, PlayerExtensionKt.getHitBox(it)));
                it = (EntityFireball)b2;
                Comparable comparable2 = comparable;
                bl = false;
                return ComparisonsKt.compareValues(comparable2, PlayerExtensionKt.getDistanceToBox(this.$player$inlined, PlayerExtensionKt.getHitBox(it)));
            }
        })) {
            Vec3 nearestPoint = PlayerExtensionKt.getNearestPointBB(PlayerExtensionKt.getEyes(player), PlayerExtensionKt.getHitBox(entity));
            Vec3 entityPrediction = MathExtensionsKt.minus(PlayerExtensionKt.getCurrPos(entity), PlayerExtensionKt.getPrevPos(entity));
            double normalDistance = PlayerExtensionKt.getDistanceToBox(player, PlayerExtensionKt.getHitBox(entity));
            Entity entity2 = player;
            AxisAlignedBB axisAlignedBB = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(entity), entityPrediction);
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "offset(...)");
            double predictedDistance = PlayerExtensionKt.getDistanceToBox(entity2, axisAlignedBB);
            if (predictedDistance >= normalDistance || predictedDistance > (double)INSTANCE.getRange() || INSTANCE.getFireballTickCheck() && entity.ticksExisted <= INSTANCE.getMinFireballTick()) continue;
            if (options.getRotationsActive()) {
                RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, RotationUtils.toRotation$default(RotationUtils.INSTANCE, nearestPoint, true, null, 4, null), options, 0, 4, null);
            }
            target = entity;
            break;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRender2D$lambda$5(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ScaledResolution t = new ScaledResolution(INSTANCE.getMc());
        for (Entity entity : AntiFireball.INSTANCE.getMc().theWorld.loadedEntityList) {
            if (!Intrinsics.areEqual(entity.getName(), "Fireball")) continue;
            distance = (float)Math.floor(AntiFireball.INSTANCE.getMc().thePlayer.getDistanceToEntity(entity));
            INSTANCE.setDisplayName(entity.getName());
            float scaleFactor = INSTANCE.getScale();
            double entX = entity.posX;
            double entZ = entity.posZ;
            double px = AntiFireball.INSTANCE.getMc().thePlayer.posX;
            double pz = AntiFireball.INSTANCE.getMc().thePlayer.posZ;
            float pYaw = AntiFireball.INSTANCE.getMc().thePlayer.rotationYaw;
            float radiusFactor = INSTANCE.getRadius();
            double yaw = Math.toRadians(INSTANCE.getRotations(entX, entZ, px, pz) - (double)pYaw);
            double arrowX = (double)(t.getScaledWidth() / 2) + (double)radiusFactor * Math.sin(yaw);
            double arrowY = (double)(t.getScaledHeight() / 2) - (double)radiusFactor * Math.cos(yaw);
            double textX = (double)(t.getScaledWidth() / 2) + (double)(radiusFactor - (float)13) * Math.sin(yaw);
            double textY = (double)(t.getScaledHeight() / 2) - (double)(radiusFactor - (float)13) * Math.cos(yaw);
            double imgX = (double)(t.getScaledWidth() / 2) + (double)(radiusFactor - (float)18) * Math.sin(yaw);
            double imgY = (double)(t.getScaledHeight() / 2) - (double)(radiusFactor - (float)18) * Math.cos(yaw);
            double arrowAngle = Math.atan2(arrowY - (double)(t.getScaledHeight() / 2), arrowX - (double)(t.getScaledWidth() / 2));
            INSTANCE.drawArrow(arrowX, arrowY, arrowAngle, 3.0, 100.0);
            GlStateManager.color(255.0f, 255.0f, 255.0f, 255.0f);
            if (Intrinsics.areEqual(INSTANCE.getDisplayName(), "Fireball") && INSTANCE.getIndicators()) {
                GlStateManager.scale(scaleFactor, scaleFactor, scaleFactor);
                RenderUtils.drawImage$default(RenderUtils.INSTANCE, new ResourceLocation("textures/items/fireball.png"), (int)(imgX / (double)scaleFactor - (double)5), (int)(imgY / (double)scaleFactor - (double)5), 32, 32, null, 0.0f, 96, null);
                GlStateManager.scale(1.0f / scaleFactor, 1.0f / scaleFactor, 1.0f / scaleFactor);
            }
            GlStateManager.scale(scaleFactor, scaleFactor, scaleFactor);
            Fonts.INSTANCE.getMinecraftFont().drawStringWithShadow(distance + "m", (float)(textX / (double)scaleFactor - (double)(Fonts.INSTANCE.getMinecraftFont().getStringWidth(distance + "m") / 2)), (float)(textY / (double)scaleFactor - (double)4), -1);
            GlStateManager.scale(1.0f / scaleFactor, 1.0f / scaleFactor, 1.0f / scaleFactor);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$7(GameTickEvent it) {
        Rotation rotation;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = AntiFireball.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Entity entity = target;
        if (entity == null) {
            return Unit.INSTANCE;
        }
        Entity entity2 = entity;
        Rotation rotation2 = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation2 == null) {
            rotation2 = rotation = PlayerExtensionKt.getRotation(player);
        }
        if (!options.getRotationsActive() && PlayerExtensionKt.getDistanceToBox(player, PlayerExtensionKt.getHitBox(entity2)) <= (double)INSTANCE.getRange() || RotationUtils.INSTANCE.isRotationFaced(entity2, INSTANCE.getRange(), rotation)) {
            EntityPlayerSP $this$attackEntityWithModifiedSprint_u24default$iv = player;
            Boolean affectMovementBySprint$iv = null;
            boolean $i$f$attackEntityWithModifiedSprint = false;
            boolean bl = false;
            String string = INSTANCE.getSwing();
            if (Intrinsics.areEqual(string, "Normal")) {
                AntiFireball.INSTANCE.getMc().thePlayer.swingItem();
            } else if (Intrinsics.areEqual(string, "Packet")) {
                PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
            }
            MovementUtils.INSTANCE.setAffectSprintOnAttack(affectMovementBySprint$iv);
            try {
                PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
                if (playerControllerMP != null) {
                    playerControllerMP.attackEntity($this$attackEntityWithModifiedSprint_u24default$iv, entity2);
                }
            }
            catch (Exception any$iv) {
                any$iv.printStackTrace();
            }
            MovementUtils.INSTANCE.setAffectSprintOnAttack(null);
            CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.LEFT);
            target = null;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AntiFireball.class, "indicators", "getIndicators()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiFireball.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(AntiFireball.class, "swing", "getSwing()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AntiFireball.class, "fireballTickCheck", "getFireballTickCheck()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiFireball.class, "minFireballTick", "getMinFireballTick()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiFireball.class, "scale", "getScale()F", 0)), Reflection.property1(new PropertyReference1Impl(AntiFireball.class, "radius", "getRadius()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AntiFireball();
        indicators$delegate = Configurable.boolean$default(INSTANCE, "Indicator", true, null, 4, null);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 4.5f, RangesKt.rangeTo(3.0f, 8.0f), null, null, 24, null);
        object = new String[]{"Normal", "Packet", "None"};
        swing$delegate = Configurable.choices$default(INSTANCE, "Swing", (String[])object, "Normal", null, 8, null);
        options = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        fireballTickCheck$delegate = Configurable.boolean$default(INSTANCE, "FireballTickCheck", true, null, 4, null);
        minFireballTick$delegate = Configurable.int$default(INSTANCE, "MinFireballTick", 10, new IntRange(1, 20), null, AntiFireball::minFireballTick_delegate$lambda$0, 8, null);
        scale$delegate = Configurable.float$default(INSTANCE, "Size", 0.7f, RangesKt.rangeTo(0.65f, 1.25f), null, AntiFireball::scale_delegate$lambda$1, 8, null);
        radius$delegate = Configurable.float$default(INSTANCE, "Radius", 50.0f, RangesKt.rangeTo(15.0f, 150.0f), null, AntiFireball::radius_delegate$lambda$2, 8, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AntiFireball::onRotationUpdate$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AntiFireball::onRender2D$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AntiFireball::onTick$lambda$7;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
    }
}

