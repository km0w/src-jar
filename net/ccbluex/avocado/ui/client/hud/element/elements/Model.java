/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Model")
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0014\u0010\nR\u001b\u0010\u0016\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0017\u0010\u0010R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Model;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "<init>", "(DD)V", "yawMode", "", "getYawMode", "()Ljava/lang/String;", "yawMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "customYaw", "", "getCustomYaw", "()F", "customYaw$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "pitchMode", "getPitchMode", "pitchMode$delegate", "customPitch", "getCustomPitch", "customPitch$delegate", "rotate", "rotateDirection", "", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "drawEntityOnScreen", "", "yaw", "pitch", "entityLivingBase", "Lnet/minecraft/entity/EntityLivingBase;", "Avocado"})
public final class Model
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ListValue yawMode$delegate;
    @NotNull
    private final FloatValue customYaw$delegate;
    @NotNull
    private final ListValue pitchMode$delegate;
    @NotNull
    private final FloatValue customPitch$delegate;
    private float rotate;
    private boolean rotateDirection;

    public Model(double x, double y) {
        super("Model", x, y, 0.0f, null, 24, null);
        String[] stringArray = new String[]{"Player", "Animation", "Custom"};
        this.yawMode$delegate = Configurable.choices$default(this, "Yaw", stringArray, "Animation", null, 8, null);
        this.customYaw$delegate = Configurable.float$default(this, "CustomYaw", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), null, () -> Model.customYaw_delegate$lambda$0(this), 8, null);
        stringArray = new String[]{"Player", "Custom"};
        this.pitchMode$delegate = Configurable.choices$default(this, "Pitch", stringArray, "Player", null, 8, null);
        this.customPitch$delegate = Configurable.float$default(this, "CustomPitch", 0.0f, RangesKt.rangeTo(-90.0f, 90.0f), null, () -> Model.customPitch_delegate$lambda$1(this), 8, null);
    }

    public /* synthetic */ Model(double d2, double d3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 40.0;
        }
        if ((n & 2) != 0) {
            d3 = 100.0;
        }
        this(d2, d3);
    }

    private final String getYawMode() {
        return (String)this.yawMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getCustomYaw() {
        return ((Number)this.customYaw$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final String getPitchMode() {
        return (String)this.pitchMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final float getCustomPitch() {
        return ((Number)this.customPitch$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    @Override
    @NotNull
    public Border drawElement() {
        String string = this.getYawMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        float yaw = switch (string) {
            case "player" -> this.getMc().thePlayer.rotationYaw;
            case "animation" -> {
                int delta = RenderUtils.INSTANCE.getDeltaTime();
                if (this.rotateDirection) {
                    if (this.rotate <= 70.0f) {
                        this.rotate += 0.12f * (float)delta;
                    } else {
                        this.rotateDirection = false;
                        this.rotate = 70.0f;
                    }
                } else if (this.rotate >= -70.0f) {
                    this.rotate -= 0.12f * (float)delta;
                } else {
                    this.rotateDirection = true;
                    this.rotate = -70.0f;
                }
                yield this.rotate;
            }
            case "custom" -> this.getCustomYaw();
            default -> 0.0f;
        };
        String string2 = this.getPitchMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        String string3 = string2;
        float pitch = Intrinsics.areEqual(string3, "player") ? this.getMc().thePlayer.rotationPitch : (Intrinsics.areEqual(string3, "custom") ? this.getCustomPitch() : 0.0f);
        pitch = pitch > 0.0f ? -pitch : Math.abs(pitch);
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        this.drawEntityOnScreen(yaw, pitch, entityPlayerSP);
        return new Border(30.0f, 10.0f, -30.0f, -100.0f);
    }

    private final void drawEntityOnScreen(float yaw, float pitch, EntityLivingBase entityLivingBase) {
        GlStateManager.resetColor();
        GlStateManager.enableColorMaterial();
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.0f, 50.0f);
        GL11.glScalef(-50.0f, 50.0f, 50.0f);
        GL11.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
        float renderYawOffset = entityLivingBase.renderYawOffset;
        float rotationYaw = entityLivingBase.rotationYaw;
        float rotationPitch = entityLivingBase.rotationPitch;
        float prevRotationYawHead = entityLivingBase.prevRotationYawHead;
        float rotationYawHead = entityLivingBase.rotationYawHead;
        GL11.glRotatef(135.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.enableStandardItemLighting();
        GL11.glRotatef(-135.0f, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-((float)Math.atan(pitch / 40.0f)) * 20.0f, 1.0f, 0.0f, 0.0f);
        entityLivingBase.renderYawOffset = (float)Math.atan(yaw / 40.0f) * 20.0f;
        entityLivingBase.rotationYaw = (float)Math.atan(yaw / 40.0f) * 40.0f;
        entityLivingBase.rotationPitch = -((float)Math.atan(pitch / 40.0f)) * 20.0f;
        entityLivingBase.rotationYawHead = entityLivingBase.rotationYaw;
        entityLivingBase.prevRotationYawHead = entityLivingBase.rotationYaw;
        GL11.glTranslatef(0.0f, 0.0f, 0.0f);
        RenderManager renderManager = this.getMc().getRenderManager();
        renderManager.playerViewY = 180.0f;
        renderManager.setRenderShadow(false);
        renderManager.renderEntityWithPosYaw(entityLivingBase, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        renderManager.setRenderShadow(true);
        entityLivingBase.renderYawOffset = renderYawOffset;
        entityLivingBase.rotationYaw = rotationYaw;
        entityLivingBase.rotationPitch = rotationPitch;
        entityLivingBase.prevRotationYawHead = prevRotationYawHead;
        entityLivingBase.rotationYawHead = rotationYawHead;
        GL11.glPopMatrix();
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.resetColor();
    }

    private static final boolean customYaw_delegate$lambda$0(Model this$0) {
        return Intrinsics.areEqual(this$0.getYawMode(), "Custom");
    }

    private static final boolean customPitch_delegate$lambda$1(Model this$0) {
        return Intrinsics.areEqual(this$0.getPitchMode(), "Custom");
    }

    public Model() {
        this(0.0, 0.0, 3, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Model.class, "yawMode", "getYawMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Model.class, "customYaw", "getCustomYaw()F", 0)), Reflection.property1(new PropertyReference1Impl(Model.class, "pitchMode", "getPitchMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Model.class, "customPitch", "getCustomPitch()F", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

