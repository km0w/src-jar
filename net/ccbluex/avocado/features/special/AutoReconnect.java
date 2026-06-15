/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.special;

import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.special.ClientFixes;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@@X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/features/special/AutoReconnect;", "", "<init>", "()V", "MAX", "", "MIN", "value", "", "isEnabled", "()Z", "setEnabled$Avocado", "(Z)V", "<set-?>", "delay", "getDelay", "()I", "setDelay", "(I)V", "delay$delegate", "Lnet/ccbluex/avocado/config/Value;", "Avocado"})
public final class AutoReconnect {
    @NotNull
    public static final AutoReconnect INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final int MAX = 60000;
    public static final int MIN = 1000;
    private static boolean isEnabled;
    @NotNull
    private static final Value delay$delegate;

    private AutoReconnect() {
    }

    public final boolean isEnabled() {
        return isEnabled;
    }

    public final void setEnabled$Avocado(boolean bl) {
        isEnabled = bl;
    }

    public final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    public final void setDelay(int n) {
        delay$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[0], n);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoReconnect.class, "delay", "getDelay()I", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new AutoReconnect();
        isEnabled = true;
        delay$delegate = ClientFixes.INSTANCE.getAutoReconnectDelayValue();
    }
}

