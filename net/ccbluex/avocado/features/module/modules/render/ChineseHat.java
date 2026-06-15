/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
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
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.misc.Teams;
import net.ccbluex.avocado.features.module.modules.render.FreeCam;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u000208H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u0015R\u001b\u0010\u001e\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b\u001f\u0010\u0007R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u001b\u0010'\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\t\u001a\u0004\b(\u0010\u0007R\u001b\u0010*\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010\u0017\u001a\u0004\b+\u0010\u0015R\u001b\u0010-\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\t\u001a\u0004\b.\u0010\u0007R\u001b\u00100\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010\t\u001a\u0004\b1\u0010\u0007R\u001b\u00103\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u0010\t\u001a\u0004\b4\u0010\u0007R!\u00106\u001a\b\u0012\u0004\u0012\u000208078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b9\u0010:R\u0013\u0010=\u001a\u00020>\u00a2\u0006\n\n\u0002\u0010A\u001a\u0004\b?\u0010@\u00a8\u0006E"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/ChineseHat;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "useChineseHatTexture", "", "getUseChineseHatTexture", "()Z", "useChineseHatTexture$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "colorMode", "", "getColorMode", "()Ljava/lang/String;", "colorMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "colors", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "playerHeight", "", "getPlayerHeight", "()F", "playerHeight$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "coneWidth", "getConeWidth", "coneWidth$delegate", "coneHeight", "getConeHeight", "coneHeight$delegate", "renderSelf", "getRenderSelf", "renderSelf$delegate", "maxRenderDistance", "", "getMaxRenderDistance", "()I", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "onLook", "getOnLook", "onLook$delegate", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "bots", "getBots", "bots$delegate", "teams", "getTeams", "teams$delegate", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "entityLookup", "", "Lnet/minecraft/entity/EntityLivingBase;", "getEntityLookup", "()Ljava/util/Collection;", "entityLookup$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "render", "", "getRender", "()Lkotlin/Unit;", "Lkotlin/Unit;", "figureOutColor", "Ljava/awt/Color;", "entity", "Avocado"})
@SourceDebugExtension(value={"SMAP\nChineseHat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChineseHat.kt\nnet/ccbluex/avocado/features/module/modules/render/ChineseHat\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,106:1\n65#2,2:107\n22#3,7:109\n*S KotlinDebug\n*F\n+ 1 ChineseHat.kt\nnet/ccbluex/avocado/features/module/modules/render/ChineseHat\n*L\n53#1:107,2\n59#1:109,7\n*E\n"})
public final class ChineseHat
extends Module {
    @NotNull
    public static final ChineseHat INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue useChineseHatTexture$delegate;
    @NotNull
    private static final ListValue colorMode$delegate;
    @NotNull
    private static final ColorSettingsInteger colors;
    @NotNull
    private static final FloatValue playerHeight$delegate;
    @NotNull
    private static final FloatValue coneWidth$delegate;
    @NotNull
    private static final FloatValue coneHeight$delegate;
    @NotNull
    private static final BoolValue renderSelf$delegate;
    @NotNull
    private static final IntValue maxRenderDistance$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue bots$delegate;
    @NotNull
    private static final BoolValue teams$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    @NotNull
    private static final EntityLookup entityLookup$delegate;
    @NotNull
    private static final Unit render;

    private ChineseHat() {
        super("ChineseHat", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getUseChineseHatTexture() {
        return (Boolean)useChineseHatTexture$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final String getColorMode() {
        return (String)colorMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final float getPlayerHeight() {
        return ((Number)playerHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final float getConeWidth() {
        return ((Number)coneWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final float getConeHeight() {
        return ((Number)coneHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final boolean getRenderSelf() {
        return (Boolean)renderSelf$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final boolean getBots() {
        return (Boolean)bots$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getTeams() {
        return (Boolean)teams$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final Collection<EntityLivingBase> getEntityLookup() {
        return entityLookup$delegate.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final Unit getRender() {
        return render;
    }

    private final Color figureOutColor(EntityLivingBase entity) {
        int dist = (int)RangesKt.coerceAtMost(this.getMc().thePlayer.getDistanceSqToEntity(entity), 255.0);
        Color color = entity instanceof EntityPlayer && PlayerExtensionKt.isClientFriend((EntityPlayer)entity) ? new Color(0, 0, 255) : (this.getTeams() && Teams.INSTANCE.isInYourTeam(entity) ? new Color(0, 162, 232) : (Intrinsics.areEqual(this.getColorMode(), "Custom") ? colors.color() : (Intrinsics.areEqual(this.getColorMode(), "DistanceColor") ? new Color(255 - dist, dist, 0) : Color.WHITE)));
        Intrinsics.checkNotNull(color);
        return ColorUtils.INSTANCE.withAlpha(color, colors.color().getAlpha());
    }

    private static final boolean colors$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getColorMode(), "Custom");
    }

    private static final boolean maxAngleDifference_delegate$lambda$1() {
        return INSTANCE.getOnLook();
    }

    private static final boolean entityLookup_delegate$lambda$2(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ChineseHat.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(it) <= (double)(INSTANCE.getMaxRenderDistance() * INSTANCE.getMaxRenderDistance());
    }

    private static final boolean entityLookup_delegate$lambda$3(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entityLookup_delegate$lambda$4(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getBots() || !AntiBot.INSTANCE.isBot(it);
    }

    private static final boolean entityLookup_delegate$lambda$5(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entityLookup_delegate$lambda$6(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.getOnLook() || EntityUtils.INSTANCE.isLookingOnEntities(it, INSTANCE.getMaxAngleDifference());
    }

    private static final boolean entityLookup_delegate$lambda$7(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entityLookup_delegate$lambda$8(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getThruBlocks() || RotationUtils.INSTANCE.isEntityHeightVisible(it);
    }

    private static final boolean entityLookup_delegate$lambda$9(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit render$lambda$11$lambda$10() {
        for (EntityLivingBase entity : INSTANCE.getEntityLookup()) {
            boolean isRenderingSelf;
            boolean bl = isRenderingSelf = Intrinsics.areEqual(entity, ChineseHat.INSTANCE.getMc().thePlayer) && (ChineseHat.INSTANCE.getMc().gameSettings.thirdPersonView != 0 || FreeCam.INSTANCE.handleEvents());
            if ((!isRenderingSelf || !INSTANCE.getRenderSelf()) && !EntityUtils.INSTANCE.isSelected(entity, false)) continue;
            if (isRenderingSelf) {
                FreeCam.INSTANCE.restoreOriginalPosition();
            }
            Vec3 vec3 = PlayerExtensionKt.interpolatedPosition(entity, PlayerExtensionKt.getLastTickPos(entity), Float.valueOf(entity.getEyeHeight() + INSTANCE.getPlayerHeight()));
            RenderManager renderManager = INSTANCE.getMc().getRenderManager();
            Intrinsics.checkNotNullExpressionValue(renderManager, "getRenderManager(...)");
            Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
            double x = MathExtensionsKt.component1(vec32);
            double y = MathExtensionsKt.component2(vec32);
            double z = MathExtensionsKt.component3(vec32);
            Render render = INSTANCE.getMc().getRenderManager().getEntityRenderObject(entity);
            float coneWidth = (render != null ? render.shadowSize : 0.5f) + INSTANCE.getConeWidth();
            GlStateManager.pushMatrix();
            GlStateManager.translate(x, y, z);
            RenderUtils.INSTANCE.glStateManagerColor(INSTANCE.figureOutColor(entity));
            RenderUtils.INSTANCE.drawCone(coneWidth, INSTANCE.getConeHeight(), INSTANCE.getUseChineseHatTexture());
            GlStateManager.popMatrix();
            if (!isRenderingSelf) continue;
            FreeCam.INSTANCE.useModifiedPosition();
        }
        return Unit.INSTANCE;
    }

    private static final Unit render$lambda$11(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RenderUtils.INSTANCE.drawConesForEntities(ChineseHat::render$lambda$11$lambda$10);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "useChineseHatTexture", "getUseChineseHatTexture()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "colorMode", "getColorMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "playerHeight", "getPlayerHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "coneWidth", "getConeWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "coneHeight", "getConeHeight()F", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "renderSelf", "getRenderSelf()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "bots", "getBots()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "teams", "getTeams()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChineseHat.class, "entityLookup", "getEntityLookup()Ljava/util/Collection;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new ChineseHat();
        useChineseHatTexture$delegate = Configurable.boolean$default(INSTANCE, "UseChineseHatTexture", false, null, 4, null);
        objectArray = new String[]{"Custom", "DistanceColor"};
        colorMode$delegate = Configurable.choices$default(INSTANCE, "ColorMode", (String[])objectArray, "Custom", null, 8, null);
        colors = new ColorSettingsInteger(INSTANCE, null, null, false, ChineseHat::colors$lambda$0, 14, null).with(0, 160, 255, 150);
        playerHeight$delegate = Configurable.float$default(INSTANCE, "PlayerHeight", 0.5f, RangesKt.rangeTo(0.25f, 2.0f), null, null, 24, null);
        coneWidth$delegate = Configurable.float$default(INSTANCE, "ConeWidth", 0.5f, RangesKt.rangeTo(0.0f, 2.0f), null, null, 24, null);
        coneHeight$delegate = Configurable.float$default(INSTANCE, "ConeHeight", 0.5f, RangesKt.rangeTo(0.1f, 2.0f), null, null, 24, null);
        renderSelf$delegate = Configurable.boolean$default(INSTANCE, "RenderSelf", false, null, 4, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 100, new IntRange(1, 200), null, null, 24, null);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, ChineseHat::maxAngleDifference_delegate$lambda$1, 8, null);
        bots$delegate = Configurable.boolean$default(INSTANCE, "Bots", true, null, 4, null);
        teams$delegate = Configurable.boolean$default(INSTANCE, "Teams", false, null, 4, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entityLookup$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, null, 8, null).filter(arg_0 -> ChineseHat.entityLookup_delegate$lambda$3(ChineseHat::entityLookup_delegate$lambda$2, arg_0)).filter(arg_0 -> ChineseHat.entityLookup_delegate$lambda$5(ChineseHat::entityLookup_delegate$lambda$4, arg_0)).filter(arg_0 -> ChineseHat.entityLookup_delegate$lambda$7(ChineseHat::entityLookup_delegate$lambda$6, arg_0)).filter(arg_0 -> ChineseHat.entityLookup_delegate$lambda$9(ChineseHat::entityLookup_delegate$lambda$8, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = ChineseHat::render$lambda$11;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        render = Unit.INSTANCE;
    }
}

