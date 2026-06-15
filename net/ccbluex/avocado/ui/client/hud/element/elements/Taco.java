/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.features.command.commands.TacoCommand;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@ElementInfo(name="Taco", priority=1)
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0018\u00a8\u0006\u001d"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Taco;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "<init>", "(DD)V", "frameSpeed", "", "getFrameSpeed", "()F", "frameSpeed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "animationSpeed", "getAnimationSpeed", "animationSpeed$delegate", "lastFrameTime", "", "image", "", "running", "tacoTextures", "", "Lnet/minecraft/util/ResourceLocation;", "[Lnet/minecraft/util/ResourceLocation;", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "updateAnimation", "", "Avocado"})
public final class Taco
extends Element {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FloatValue frameSpeed$delegate;
    @NotNull
    private final FloatValue animationSpeed$delegate;
    private long lastFrameTime;
    private int image;
    private float running;
    @NotNull
    private final ResourceLocation[] tacoTextures;

    public Taco(double x, double y) {
        super("Taco", x, y, 0.0f, null, 24, null);
        this.frameSpeed$delegate = Configurable.float$default(this, "frameSpeed", 50.0f, RangesKt.rangeTo(0.0f, 200.0f), null, null, 24, null);
        this.animationSpeed$delegate = Configurable.float$default(this, "animationSpeed", 0.15f, RangesKt.rangeTo(0.01f, 1.0f), null, null, 24, null);
        this.lastFrameTime = System.currentTimeMillis();
        int n = 0;
        ResourceLocation[] resourceLocationArray = new ResourceLocation[12];
        Taco taco = this;
        while (n < 12) {
            int n2 = n++;
            resourceLocationArray[n2] = new ResourceLocation("avocado/taco/" + (n2 + 1) + ".png");
        }
        taco.tacoTextures = resourceLocationArray;
    }

    public /* synthetic */ Taco(double d2, double d3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 2.0;
        }
        if ((n & 2) != 0) {
            d3 = 441.0;
        }
        this(d2, d3);
    }

    private final float getFrameSpeed() {
        return ((Number)this.frameSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final float getAnimationSpeed() {
        return ((Number)this.animationSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    @Override
    @NotNull
    public Border drawElement() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return new Border(0.0f, 0.0f, 0.0f, 0.0f);
        }
        EntityPlayerSP player = entityPlayerSP;
        if (TacoCommand.INSTANCE.getTacoToggle() || player.ticksExisted < 20) {
            return new Border(0.0f, 0.0f, 0.0f, 0.0f);
        }
        long currentTime = System.currentTimeMillis();
        long elapsedTime = currentTime - this.lastFrameTime;
        if ((float)elapsedTime >= this.getFrameSpeed()) {
            this.updateAnimation();
            this.lastFrameTime = currentTime;
        }
        ScaledResolution scaledScreen = new ScaledResolution(this.getMc());
        this.running += this.getAnimationSpeed() * (float)RenderUtils.INSTANCE.getDeltaTime();
        RenderUtils.drawImage$default(RenderUtils.INSTANCE, this.tacoTextures[this.image], (int)this.running, 0, 64, 32, null, 0.0f, 96, null);
        if (this.running > (float)scaledScreen.getScaledWidth()) {
            this.running = (float)(-scaledScreen.getScaledWidth()) / 4.0f;
        }
        return new Border(0.0f, 0.0f, 64.0f, 32.0f);
    }

    private final void updateAnimation() {
        this.image = (this.image + 1) % this.tacoTextures.length;
    }

    public Taco() {
        this(0.0, 0.0, 3, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Taco.class, "frameSpeed", "getFrameSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Taco.class, "animationSpeed", "getAnimationSpeed()F", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

