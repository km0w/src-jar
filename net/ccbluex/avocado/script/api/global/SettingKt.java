/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.api.global;

import jdk.nashorn.api.scripting.JSObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0002\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0082\u0002\u00a8\u0006\t"}, d2={"toInt", "", "", "toFloat", "", "get", "Ljdk/nashorn/api/scripting/JSObject;", "key", "", "Avocado"})
public final class SettingKt {
    private static final int toInt(Object $this$toInt) {
        Intrinsics.checkNotNull($this$toInt, "null cannot be cast to non-null type kotlin.Number");
        return ((Number)$this$toInt).intValue();
    }

    private static final float toFloat(Object $this$toFloat) {
        Intrinsics.checkNotNull($this$toFloat, "null cannot be cast to non-null type kotlin.Number");
        return ((Number)$this$toFloat).floatValue();
    }

    private static final Object get(JSObject $this$get, String key) {
        Intrinsics.checkNotNullParameter($this$get, "<this>");
        return $this$get.hasMember(key) ? $this$get.getMember(key) : null;
    }

    public static final /* synthetic */ Object access$get(JSObject $receiver, String key) {
        return SettingKt.get($receiver, key);
    }

    public static final /* synthetic */ int access$toInt(Object $receiver) {
        return SettingKt.toInt($receiver);
    }

    public static final /* synthetic */ float access$toFloat(Object $receiver) {
        return SettingKt.toFloat($receiver);
    }
}

