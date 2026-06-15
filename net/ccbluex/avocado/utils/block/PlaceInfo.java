/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.block;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/utils/block/PlaceInfo;", "", "blockPos", "Lnet/minecraft/util/BlockPos;", "enumFacing", "Lnet/minecraft/util/EnumFacing;", "vec3", "Lnet/minecraft/util/Vec3;", "<init>", "(Lnet/minecraft/util/BlockPos;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/Vec3;)V", "getBlockPos", "()Lnet/minecraft/util/BlockPos;", "getEnumFacing", "()Lnet/minecraft/util/EnumFacing;", "getVec3", "()Lnet/minecraft/util/Vec3;", "setVec3", "(Lnet/minecraft/util/Vec3;)V", "Companion", "Avocado"})
public final class PlaceInfo {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final BlockPos blockPos;
    @NotNull
    private final EnumFacing enumFacing;
    @NotNull
    private Vec3 vec3;

    public PlaceInfo(@NotNull BlockPos blockPos, @NotNull EnumFacing enumFacing, @NotNull Vec3 vec3) {
        Intrinsics.checkNotNullParameter(blockPos, "blockPos");
        Intrinsics.checkNotNullParameter(enumFacing, "enumFacing");
        Intrinsics.checkNotNullParameter(vec3, "vec3");
        this.blockPos = blockPos;
        this.enumFacing = enumFacing;
        this.vec3 = vec3;
    }

    public /* synthetic */ PlaceInfo(BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            vec3 = BlockExtensionKt.getCenter(blockPos);
        }
        this(blockPos, enumFacing, vec3);
    }

    @NotNull
    public final BlockPos getBlockPos() {
        return this.blockPos;
    }

    @NotNull
    public final EnumFacing getEnumFacing() {
        return this.enumFacing;
    }

    @NotNull
    public final Vec3 getVec3() {
        return this.vec3;
    }

    public final void setVec3(@NotNull Vec3 vec3) {
        Intrinsics.checkNotNullParameter(vec3, "<set-?>");
        this.vec3 = vec3;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/utils/block/PlaceInfo$Companion;", "", "<init>", "()V", "get", "Lnet/ccbluex/avocado/utils/block/PlaceInfo;", "pos", "Lnet/minecraft/util/BlockPos;", "Avocado"})
    @SourceDebugExtension(value={"SMAP\nPlaceInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceInfo.kt\nnet/ccbluex/avocado/utils/block/PlaceInfo$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * Unable to fully structure code
         */
        @Nullable
        public final PlaceInfo get(@NotNull BlockPos pos) {
            block5: {
                Intrinsics.checkNotNullParameter(pos, "pos");
                var3_2 = EntriesMappings.entries$0;
                for (T var5_5 : var3_2) {
                    it = (EnumFacing)var5_5;
                    $i$a$-find-PlaceInfo$Companion$get$1 = false;
                    if (it == EnumFacing.UP) ** GOTO lbl-1000
                    v0 = pos.offset(it);
                    Intrinsics.checkNotNullExpressionValue(v0, "offset(...)");
                    if (BlockExtensionKt.canBeClicked(v0)) {
                        v1 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v1 = false;
                    }
                    if (!v1) continue;
                    v2 = var5_5;
                    break block5;
                }
                v2 = null;
            }
            var2_8 = v2;
            if (var2_8 != null) {
                side = var2_8;
                $i$a$-let-PlaceInfo$Companion$get$2 = false;
                v3 = pos.offset(side);
                Intrinsics.checkNotNullExpressionValue(v3, "offset(...)");
                v4 = side.getOpposite();
                Intrinsics.checkNotNullExpressionValue(v4, "getOpposite(...)");
                v5 = new PlaceInfo(v3, v4, null, 4, null);
            } else {
                v5 = null;
            }
            return v5;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        @Metadata(mv={2, 0, 0}, k=3, xi=48)
        public final class EntriesMappings {
            public static final /* synthetic */ EnumEntries<EnumFacing> entries$0;

            static {
                entries$0 = EnumEntriesKt.enumEntries((Enum[])EnumFacing.values());
            }
        }
    }
}

