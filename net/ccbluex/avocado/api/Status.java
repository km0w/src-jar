/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.api;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/api/Status;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "ERROR", "Avocado"})
public final class Status
extends Enum<Status> {
    @SerializedName(value="success")
    public static final /* enum */ Status SUCCESS = new Status();
    @SerializedName(value="error")
    public static final /* enum */ Status ERROR = new Status();
    private static final /* synthetic */ Status[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static Status[] values() {
        return (Status[])$VALUES.clone();
    }

    public static Status valueOf(String value) {
        return Enum.valueOf(Status.class, value);
    }

    @NotNull
    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = statusArray = new Status[]{Status.SUCCESS, Status.ERROR};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

