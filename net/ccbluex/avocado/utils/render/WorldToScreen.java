/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.render.WorldToScreenKt;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J8\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/render/WorldToScreen;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "getMatrix", "Lorg/lwjgl/util/vector/Matrix4f;", "matrix", "", "worldToScreen", "Lorg/lwjgl/util/vector/Vector2f;", "pointInWorld", "Lorg/lwjgl/util/vector/Vector3f;", "viewMatrix", "projectionMatrix", "screenWidth", "screenHeight", "Avocado"})
public final class WorldToScreen
implements MinecraftInstance {
    @NotNull
    public static final WorldToScreen INSTANCE = new WorldToScreen();

    private WorldToScreen() {
    }

    @NotNull
    public final Matrix4f getMatrix(int matrix) {
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer(16);
        GL11.glGetFloat(matrix, floatBuffer);
        Matrix matrix2 = new Matrix4f().load(floatBuffer);
        Intrinsics.checkNotNull(matrix2, "null cannot be cast to non-null type org.lwjgl.util.vector.Matrix4f");
        return (Matrix4f)matrix2;
    }

    @Nullable
    public final Vector2f worldToScreen(@NotNull Vector3f pointInWorld, @NotNull Matrix4f viewMatrix, @NotNull Matrix4f projectionMatrix, int screenWidth, int screenHeight) {
        Intrinsics.checkNotNullParameter(pointInWorld, "pointInWorld");
        Intrinsics.checkNotNullParameter(viewMatrix, "viewMatrix");
        Intrinsics.checkNotNullParameter(projectionMatrix, "projectionMatrix");
        Vector4f clipSpacePos = WorldToScreenKt.access$times(WorldToScreenKt.access$times(new Vector4f(pointInWorld.x, pointInWorld.y, pointInWorld.z, 1.0f), viewMatrix), projectionMatrix);
        Vector vector = new Vector3f(clipSpacePos.x, clipSpacePos.y, clipSpacePos.z).scale(1.0f / clipSpacePos.w);
        Intrinsics.checkNotNull(vector, "null cannot be cast to non-null type org.lwjgl.util.vector.Vector3f");
        Vector3f ndcSpacePos = (Vector3f)vector;
        float screenX = (ndcSpacePos.x + 1.0f) / 2.0f * (float)screenWidth;
        float screenY = (1.0f - ndcSpacePos.y) / 2.0f * (float)screenHeight;
        return Math.abs(ndcSpacePos.z) > 1.0f ? null : new Vector2f(screenX, screenY);
    }

    public static /* synthetic */ Vector2f worldToScreen$default(WorldToScreen worldToScreen, Vector3f vector3f, Matrix4f matrix4f, Matrix4f matrix4f2, int n, int n2, int n3, Object object) {
        if ((n3 & 2) != 0) {
            matrix4f = worldToScreen.getMatrix(2982);
        }
        if ((n3 & 4) != 0) {
            matrix4f2 = worldToScreen.getMatrix(2983);
        }
        if ((n3 & 8) != 0) {
            n = worldToScreen.getMc().displayWidth;
        }
        if ((n3 & 0x10) != 0) {
            n2 = worldToScreen.getMc().displayHeight;
        }
        return worldToScreen.worldToScreen(vector3f, matrix4f, matrix4f2, n, n2);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }
}

