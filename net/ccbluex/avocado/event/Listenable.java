/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00008VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/event/Listenable;", "", "handleEvents", "", "subListeners", "", "getSubListeners", "()[Lnet/ccbluex/avocado/event/Listenable;", "parent", "getParent", "()Lnet/ccbluex/avocado/event/Listenable;", "Avocado"})
public interface Listenable {
    public boolean handleEvents();

    @NotNull
    public Listenable[] getSubListeners();

    @Nullable
    public Listenable getParent();

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static boolean handleEvents(@NotNull Listenable $this) {
            Listenable listenable = $this.getParent();
            return listenable != null ? listenable.handleEvents() : true;
        }

        @NotNull
        public static Listenable[] getSubListeners(@NotNull Listenable $this) {
            return new Listenable[0];
        }

        @Nullable
        public static Listenable getParent(@NotNull Listenable $this) {
            return null;
        }
    }
}

