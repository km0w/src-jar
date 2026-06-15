/*
 * Decompiled with CFR 0.152.
 */
package org.lwjgl.opengl;

import java.nio.IntBuffer;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengl.GL44;

public final class ARBMultiBind {
    private ARBMultiBind() {
    }

    public static void glBindBuffersBase(int target, int first2, int count2, IntBuffer buffers) {
        GL44.glBindBuffersBase(target, first2, count2, buffers);
    }

    public static void glBindBuffersRange(int target, int first2, int count2, IntBuffer buffers, PointerBuffer offsets, PointerBuffer sizes) {
        GL44.glBindBuffersRange(target, first2, count2, buffers, offsets, sizes);
    }

    public static void glBindTextures(int first2, int count2, IntBuffer textures) {
        GL44.glBindTextures(first2, count2, textures);
    }

    public static void glBindSamplers(int first2, int count2, IntBuffer samplers) {
        GL44.glBindSamplers(first2, count2, samplers);
    }

    public static void glBindImageTextures(int first2, int count2, IntBuffer textures) {
        GL44.glBindImageTextures(first2, count2, textures);
    }

    public static void glBindVertexBuffers(int first2, int count2, IntBuffer buffers, PointerBuffer offsets, IntBuffer strides) {
        GL44.glBindVertexBuffers(first2, count2, buffers, offsets, strides);
    }
}

