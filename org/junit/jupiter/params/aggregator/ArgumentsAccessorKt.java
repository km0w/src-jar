/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.aggregator;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apiguardian.api.API;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;

@API(status=API.Status.STABLE, since="5.7")
@Metadata(mv={1, 1, 18}, bv={1, 0, 3}, k=2, d1={"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"get", "T", "", "Lorg/junit/jupiter/params/aggregator/ArgumentsAccessor;", "index", "", "(Lorg/junit/jupiter/params/aggregator/ArgumentsAccessor;I)Ljava/lang/Object;", "junit-jupiter-params"})
public final class ArgumentsAccessorKt {
    public static final /* synthetic */ <T> T get(ArgumentsAccessor $this$get, int index) {
        int $i$f$get = 0;
        Intrinsics.checkParameterIsNotNull($this$get, "$this$get");
        Intrinsics.reifiedOperationMarker(4, "T");
        Object object = $this$get.get(index, Object.class);
        Intrinsics.checkExpressionValueIsNotNull(object, "this.get(index, T::class.java)");
        return (T)object;
    }
}

