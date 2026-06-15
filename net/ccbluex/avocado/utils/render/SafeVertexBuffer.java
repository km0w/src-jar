/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0004\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/utils/render/SafeVertexBuffer;", "Lnet/minecraft/client/renderer/vertex/VertexBuffer;", "vertexFormatIn", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "<init>", "(Lnet/minecraft/client/renderer/vertex/VertexFormat;)V", "finalize", "", "Avocado"})
public final class SafeVertexBuffer
extends VertexBuffer {
    public SafeVertexBuffer(@NotNull VertexFormat vertexFormatIn) {
        Intrinsics.checkNotNullParameter(vertexFormatIn, "vertexFormatIn");
        super(vertexFormatIn);
    }

    protected final void finalize() {
        this.deleteGlBuffers();
    }
}

