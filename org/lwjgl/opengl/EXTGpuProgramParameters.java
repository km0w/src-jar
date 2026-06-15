/*
 * Decompiled with CFR 0.152.
 */
package org.lwjgl.opengl;

import java.nio.FloatBuffer;
import org.lwjgl.BufferChecks;
import org.lwjgl.MemoryUtil;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GLContext;

public final class EXTGpuProgramParameters {
    private EXTGpuProgramParameters() {
    }

    public static void glProgramEnvParameters4EXT(int target, int index, int count2, FloatBuffer params) {
        ContextCapabilities caps = GLContext.getCapabilities();
        long function_pointer = caps.glProgramEnvParameters4fvEXT;
        BufferChecks.checkFunctionAddress(function_pointer);
        BufferChecks.checkBuffer(params, count2 << 2);
        EXTGpuProgramParameters.nglProgramEnvParameters4fvEXT(target, index, count2, MemoryUtil.getAddress(params), function_pointer);
    }

    static native void nglProgramEnvParameters4fvEXT(int var0, int var1, int var2, long var3, long var5);

    public static void glProgramLocalParameters4EXT(int target, int index, int count2, FloatBuffer params) {
        ContextCapabilities caps = GLContext.getCapabilities();
        long function_pointer = caps.glProgramLocalParameters4fvEXT;
        BufferChecks.checkFunctionAddress(function_pointer);
        BufferChecks.checkBuffer(params, count2 << 2);
        EXTGpuProgramParameters.nglProgramLocalParameters4fvEXT(target, index, count2, MemoryUtil.getAddress(params), function_pointer);
    }

    static native void nglProgramLocalParameters4fvEXT(int var0, int var1, int var2, long var3, long var5);
}

