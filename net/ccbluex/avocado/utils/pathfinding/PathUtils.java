/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.pathfinding;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.vecmath.Vector3d;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bJ8\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/utils/pathfinding/PathUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "findBlinkPath", "", "Ljavax/vecmath/Vector3d;", "tpX", "", "tpY", "tpZ", "findPath", "offset", "getDistance", "x1", "y1", "z1", "x2", "y2", "z2", "Avocado"})
public final class PathUtils
implements MinecraftInstance {
    @NotNull
    public static final PathUtils INSTANCE = new PathUtils();

    private PathUtils() {
    }

    @NotNull
    public final List<Vector3d> findBlinkPath(double tpX, double tpY, double tpZ) {
        List positions = new ArrayList();
        double curX = this.getMc().thePlayer.posX;
        double curY = this.getMc().thePlayer.posY;
        double curZ = this.getMc().thePlayer.posZ;
        double distance = Math.abs(curX - tpX) + Math.abs(curY - tpY) + Math.abs(curZ - tpZ);
        int count2 = 0;
        while (distance > 0.0) {
            distance = Math.abs(curX - tpX) + Math.abs(curY - tpY) + Math.abs(curZ - tpZ);
            double diffX = curX - tpX;
            double diffY = curY - tpY;
            double diffZ = curZ - tpZ;
            double offset = !(count2 & true) ? 0.4 : 0.1;
            double minX = RangesKt.coerceIn(diffX, -offset, offset);
            double minY = RangesKt.coerceIn(diffY, -0.25, 0.25);
            double minZ = RangesKt.coerceIn(diffZ, -offset, offset);
            ((Collection)positions).add(new Vector3d(curX -= minX, curY -= minY, curZ -= minZ));
            ++count2;
        }
        return positions;
    }

    @NotNull
    public final List<Vector3d> findPath(double tpX, double tpY, double tpZ, double offset) {
        List positions = new ArrayList();
        double steps = Math.ceil(this.getDistance(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY, this.getMc().thePlayer.posZ, tpX, tpY, tpZ) / offset);
        double dX = tpX - this.getMc().thePlayer.posX;
        double dY = tpY - this.getMc().thePlayer.posY;
        double dZ = tpZ - this.getMc().thePlayer.posZ;
        for (double d2 = 1.0; d2 <= steps; d2 += 1.0) {
            ((Collection)positions).add(new Vector3d(this.getMc().thePlayer.posX + dX * d2 / steps, this.getMc().thePlayer.posY + dY * d2 / steps, this.getMc().thePlayer.posZ + dZ * d2 / steps));
        }
        return positions;
    }

    private final double getDistance(double x1, double y1, double z1, double x2, double y2, double z2) {
        double xDiff = x1 - x2;
        double yDiff = y1 - y2;
        double zDiff = z1 - z2;
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff + zDiff * zDiff);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }
}

