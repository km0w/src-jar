/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.minecraft.entity.Entity;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0086\b\u001a9\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\bH\u0086\b\u00a8\u0006\t"}, d2={"EntityLookup", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "T", "Lnet/minecraft/entity/Entity;", "Lnet/ccbluex/avocado/event/Listenable;", "updateCycle", "", "predicate", "Ljava/util/function/Predicate;", "Avocado"})
public final class EntityLookupKt {
    public static final /* synthetic */ <T extends Entity> EntityLookup<T> EntityLookup(Listenable $this$EntityLookup, int updateCycle) {
        Intrinsics.checkNotNullParameter($this$EntityLookup, "<this>");
        boolean $i$f$EntityLookup = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        return new EntityLookup($this$EntityLookup, Entity.class, updateCycle, null, 8, null);
    }

    public static /* synthetic */ EntityLookup EntityLookup$default(Listenable $this$EntityLookup_u24default, int updateCycle, int n, Object object) {
        if ((n & 1) != 0) {
            updateCycle = 1;
        }
        Intrinsics.checkNotNullParameter($this$EntityLookup_u24default, "<this>");
        boolean $i$f$EntityLookup = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        return new EntityLookup($this$EntityLookup_u24default, Entity.class, updateCycle, null, 8, null);
    }

    public static final /* synthetic */ <T extends Entity> EntityLookup<T> EntityLookup(Listenable $this$EntityLookup, int updateCycle, Predicate<? super T> predicate) {
        Intrinsics.checkNotNullParameter($this$EntityLookup, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean $i$f$EntityLookup = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        Predicate[] predicateArray = new Predicate[]{predicate};
        return new EntityLookup<Entity>($this$EntityLookup, Entity.class, updateCycle, predicateArray);
    }

    public static /* synthetic */ EntityLookup EntityLookup$default(Listenable $this$EntityLookup_u24default, int updateCycle, Predicate predicate, int n, Object predicateArray) {
        if ((n & 1) != 0) {
            updateCycle = 1;
        }
        Intrinsics.checkNotNullParameter($this$EntityLookup_u24default, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean $i$f$EntityLookup = false;
        Intrinsics.reifiedOperationMarker(4, "T");
        predicateArray = new Predicate[]{predicate};
        return new EntityLookup<Entity>($this$EntityLookup_u24default, Entity.class, updateCycle, predicateArray);
    }
}

