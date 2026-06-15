/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.aac;

import kotlin.Metadata;
import net.ccbluex.avocado.features.module.modules.movement.LongJump;
import net.ccbluex.avocado.features.module.modules.movement.longjumpmodes.LongJumpMode;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/aac/AACv3;", "Lnet/ccbluex/avocado/features/module/modules/movement/longjumpmodes/LongJumpMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class AACv3
extends LongJumpMode {
    @NotNull
    public static final AACv3 INSTANCE = new AACv3();

    private AACv3() {
        super("AACv3");
    }

    @Override
    public void onUpdate() {
        if (this.getMc().thePlayer.fallDistance > 0.5f && !LongJump.INSTANCE.getTeleported()) {
            double value = 3.0;
            EnumFacing horizontalFacing = this.getMc().thePlayer.getHorizontalFacing();
            double x = 0.0;
            double z = 0.0;
            EnumFacing enumFacing = horizontalFacing;
            switch (enumFacing == null ? -1 : WhenMappings.$EnumSwitchMapping$0[enumFacing.ordinal()]) {
                case 1: {
                    z = -value;
                    break;
                }
                case 2: {
                    x = value;
                    break;
                }
                case 3: {
                    z = value;
                    break;
                }
                case 4: {
                    x = -value;
                }
            }
            this.getMc().thePlayer.setPosition(this.getMc().thePlayer.posX + x, this.getMc().thePlayer.posY, this.getMc().thePlayer.posZ + z);
            LongJump.INSTANCE.setTeleported(true);
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EnumFacing.values().length];
            try {
                nArray[EnumFacing.NORTH.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.EAST.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.SOUTH.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.WEST.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

