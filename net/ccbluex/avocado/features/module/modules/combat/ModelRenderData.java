/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.combat.PositionData;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/ModelRenderData;", "", "pos", "Lnet/minecraft/util/Vec3;", "rotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "<init>", "(Lnet/minecraft/util/Vec3;Lnet/ccbluex/avocado/utils/rotation/Rotation;)V", "getPos", "()Lnet/minecraft/util/Vec3;", "setPos", "(Lnet/minecraft/util/Vec3;)V", "getRotation", "()Lnet/ccbluex/avocado/utils/rotation/Rotation;", "setRotation", "(Lnet/ccbluex/avocado/utils/rotation/Rotation;)V", "reset", "", "player", "Lnet/minecraft/client/entity/EntityPlayerSP;", "update", "positions", "Ljava/util/ArrayDeque;", "Lnet/ccbluex/avocado/features/module/modules/combat/PositionData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
public final class ModelRenderData {
    @NotNull
    private Vec3 pos;
    @NotNull
    private Rotation rotation;

    public ModelRenderData(@NotNull Vec3 pos, @NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        this.pos = pos;
        this.rotation = rotation;
    }

    @NotNull
    public final Vec3 getPos() {
        return this.pos;
    }

    public final void setPos(@NotNull Vec3 vec3) {
        Intrinsics.checkNotNullParameter(vec3, "<set-?>");
        this.pos = vec3;
    }

    @NotNull
    public final Rotation getRotation() {
        return this.rotation;
    }

    public final void setRotation(@NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(rotation, "<set-?>");
        this.rotation = rotation;
    }

    public final void reset(@NotNull EntityPlayerSP player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.pos = PlayerExtensionKt.getCurrPos(player);
        this.rotation = RotationUtils.INSTANCE.getServerRotation();
    }

    public final void update(@NotNull ArrayDeque<PositionData> positions) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        PositionData data = (PositionData)CollectionsKt.first((Iterable)positions);
        this.pos = MathExtensionsKt.lerpWith(this.pos, data.getPos(), RenderUtils.INSTANCE.deltaTimeNormalized(3));
        this.rotation = MathExtensionsKt.lerpWith(this.rotation, data.getRotation(), (Number)RenderUtils.INSTANCE.deltaTimeNormalized(1));
    }

    @NotNull
    public final Vec3 component1() {
        return this.pos;
    }

    @NotNull
    public final Rotation component2() {
        return this.rotation;
    }

    @NotNull
    public final ModelRenderData copy(@NotNull Vec3 pos, @NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        return new ModelRenderData(pos, rotation);
    }

    public static /* synthetic */ ModelRenderData copy$default(ModelRenderData modelRenderData, Vec3 vec3, Rotation rotation, int n, Object object) {
        if ((n & 1) != 0) {
            vec3 = modelRenderData.pos;
        }
        if ((n & 2) != 0) {
            rotation = modelRenderData.rotation;
        }
        return modelRenderData.copy(vec3, rotation);
    }

    @NotNull
    public String toString() {
        return "ModelRenderData(pos=" + this.pos + ", rotation=" + this.rotation + ")";
    }

    public int hashCode() {
        int result2 = this.pos.hashCode();
        result2 = result2 * 31 + this.rotation.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelRenderData)) {
            return false;
        }
        ModelRenderData modelRenderData = (ModelRenderData)other;
        if (!Intrinsics.areEqual(this.pos, modelRenderData.pos)) {
            return false;
        }
        return Intrinsics.areEqual(this.rotation, modelRenderData.rotation);
    }
}

