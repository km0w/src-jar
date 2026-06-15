/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.features.module.modules.render.FreeCam;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/avocado/event/CameraPositionEvent;", "Lnet/ccbluex/avocado/event/Event;", "currPos", "Lnet/minecraft/util/Vec3;", "prevPos", "lastTickPos", "result", "Lnet/ccbluex/avocado/features/module/modules/render/FreeCam$PositionPair;", "<init>", "(Lnet/minecraft/util/Vec3;Lnet/minecraft/util/Vec3;Lnet/minecraft/util/Vec3;Lnet/ccbluex/avocado/features/module/modules/render/FreeCam$PositionPair;)V", "getResult", "()Lnet/ccbluex/avocado/features/module/modules/render/FreeCam$PositionPair;", "setResult", "(Lnet/ccbluex/avocado/features/module/modules/render/FreeCam$PositionPair;)V", "withY", "", "value", "", "Avocado"})
public final class CameraPositionEvent
extends Event {
    @NotNull
    private final Vec3 currPos;
    @NotNull
    private final Vec3 prevPos;
    @NotNull
    private final Vec3 lastTickPos;
    @Nullable
    private FreeCam.PositionPair result;

    public CameraPositionEvent(@NotNull Vec3 currPos, @NotNull Vec3 prevPos, @NotNull Vec3 lastTickPos, @Nullable FreeCam.PositionPair result2) {
        Intrinsics.checkNotNullParameter(currPos, "currPos");
        Intrinsics.checkNotNullParameter(prevPos, "prevPos");
        Intrinsics.checkNotNullParameter(lastTickPos, "lastTickPos");
        this.currPos = currPos;
        this.prevPos = prevPos;
        this.lastTickPos = lastTickPos;
        this.result = result2;
    }

    public /* synthetic */ CameraPositionEvent(Vec3 vec3, Vec3 vec32, Vec3 vec33, FreeCam.PositionPair positionPair, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            positionPair = null;
        }
        this(vec3, vec32, vec33, positionPair);
    }

    @Nullable
    public final FreeCam.PositionPair getResult() {
        return this.result;
    }

    public final void setResult(@Nullable FreeCam.PositionPair positionPair) {
        this.result = positionPair;
    }

    public final void withY(double value) {
        this.result = new FreeCam.PositionPair(MathExtensionsKt.withY$default(this.currPos, value, false, 2, null), MathExtensionsKt.withY$default(this.prevPos, value, false, 2, null), MathExtensionsKt.withY$default(this.lastTickPos, value, false, 2, null));
    }
}

