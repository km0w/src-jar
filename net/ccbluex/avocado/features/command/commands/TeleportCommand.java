/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/TeleportCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTeleportCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeleportCommand.kt\nnet/ccbluex/avocado/features/command/commands/TeleportCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1557#2:84\n1628#2,3:85\n*S KotlinDebug\n*F\n+ 1 TeleportCommand.kt\nnet/ccbluex/avocado/features/command/commands/TeleportCommand\n*L\n28#1:84\n28#1:85,3\n*E\n"})
public final class TeleportCommand
extends Command {
    @NotNull
    public static final TeleportCommand INSTANCE = new TeleportCommand();

    private TeleportCommand() {
        String[] stringArray = new String[]{"teleport"};
        super("tp", stringArray);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void execute(@NotNull String[] args2) {
        double maxDistancePerPacket;
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(args2, "args");
        String string = args2[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String usedAlias = string;
        int n = args2.length;
        if (!(4 <= n ? n < 6 : false)) {
            this.chatSyntax(usedAlias + " <x> <y> <z> [maxDistancePerPacket = 5]");
            return;
        }
        Iterable $this$map$iv = ArraysKt.drop(args2, 1);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            String string2 = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(StringsKt.toDoubleOrNull((String)it));
        }
        List list = (List)destination$iv$iv;
        Double x = (Double)list.get(0);
        Double y = (Double)list.get(1);
        Double z = (Double)list.get(2);
        Object object = ArraysKt.getOrNull(args2, 4);
        double d2 = object != null && (object = StringsKt.toDoubleOrNull((String)object)) != null ? (Double)object : (maxDistancePerPacket = 5.0);
        if (maxDistancePerPacket <= 0.0) {
            this.chat("MaxDistancePerPacket must >= 0.");
            return;
        }
        if (x == null || y == null || z == null) {
            this.chatSyntax(usedAlias + " <x> <y> <z> [maxDistancePerPacket = 5]");
            return;
        }
        Vec3 vec3 = new Vec3(x, y, z);
        Vec3 vec32 = this.getMc().thePlayer.getPositionVector();
        Intrinsics.checkNotNullExpressionValue(vec32, "getPositionVector(...)");
        Vec3 moveVec = MathExtensionsKt.minus(vec3, vec32);
        int packetsNeeded = (int)Math.ceil(moveVec.lengthVector() / maxDistancePerPacket);
        for (int j = 0; j < packetsNeeded; ++j) {
            int it = j;
            boolean bl = false;
            double ratio = (double)it / (double)packetsNeeded;
            Vec3 vec33 = TeleportCommand.INSTANCE.getMc().thePlayer.getPositionVector();
            Intrinsics.checkNotNullExpressionValue(vec33, "getPositionVector(...)");
            Vec3 vec = MathExtensionsKt.plus(vec33, MathExtensionsKt.times(moveVec, ratio));
            double pathX = MathExtensionsKt.component1(vec);
            double pathY = MathExtensionsKt.component2(vec);
            double pathZ = MathExtensionsKt.component3(vec);
            if (it == packetsNeeded - 1) {
                TeleportCommand.INSTANCE.getMc().thePlayer.setPositionAndUpdate(x, y, z);
                continue;
            }
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(pathX, pathY, pathZ, false), false, 2, null);
        }
        this.chat("Teleported to \u00a7a" + x + " " + y + " " + z + "\u00a73.");
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        int n;
        Intrinsics.checkNotNullParameter(args2, "args");
        MovingObjectPosition rayTrace = this.getMc().thePlayer.rayTrace(500.0, 1.0f);
        if (rayTrace == null || rayTrace.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) {
            return CollectionsKt.emptyList();
        }
        BlockPos blockPos = rayTrace.getBlockPos();
        if (blockPos == null) {
            return CollectionsKt.emptyList();
        }
        BlockPos blockPos2 = blockPos;
        int x = MathExtensionsKt.component1(blockPos2);
        int y = MathExtensionsKt.component2(blockPos2);
        int z = MathExtensionsKt.component3(blockPos2);
        switch (args2.length) {
            case 1: {
                n = x;
                break;
            }
            case 2: {
                n = y + 1;
                break;
            }
            case 3: {
                n = z;
                break;
            }
            default: {
                return CollectionsKt.emptyList();
            }
        }
        String suggestion = String.valueOf(n);
        return StringsKt.startsWith$default(suggestion, ArraysKt.last(args2), false, 2, null) ? CollectionsKt.listOf(suggestion) : CollectionsKt.emptyList();
    }
}

