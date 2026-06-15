/*
 * Decompiled with CFR 0.152.
 */
package kotlin.uuid;

import java.security.SecureRandom;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lkotlin/uuid/SecureRandomHolder;", "", "()V", "instance", "Ljava/security/SecureRandom;", "getInstance", "()Ljava/security/SecureRandom;", "kotlin-stdlib"})
final class SecureRandomHolder {
    @NotNull
    public static final SecureRandomHolder INSTANCE = new SecureRandomHolder();
    @NotNull
    private static final SecureRandom instance = new SecureRandom();

    private SecureRandomHolder() {
    }

    @NotNull
    public final SecureRandom getInstance() {
        return instance;
    }
}

