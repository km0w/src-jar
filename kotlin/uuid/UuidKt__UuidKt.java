/*
 * Decompiled with CFR 0.152.
 */
package kotlin.uuid;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.HexExtensionsKt;
import kotlin.uuid.ExperimentalUuidApi;
import kotlin.uuid.Uuid;
import kotlin.uuid.UuidKt__UuidJVMKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=5, xi=49, d1={"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a\u0019\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u00a2\u0006\u0002\b\t\u001a)\u0010\n\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002\u00a2\u0006\u0002\b\u000f\u001a!\u0010\u0010\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0002\u00a2\u0006\u0002\b\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\u0013\u001a\u00020\bH\u0002\u00a2\u0006\u0002\b\u0014\u00a8\u0006\u0015"}, d2={"uuidFromRandomBytes", "Lkotlin/uuid/Uuid;", "randomBytes", "", "checkHyphenAt", "", "", "index", "", "checkHyphenAt$UuidKt__UuidKt", "formatBytesInto", "", "dst", "dstOffset", "count", "formatBytesInto$UuidKt__UuidKt", "toByteArray", "toByteArray$UuidKt__UuidKt", "toLong", "startIndex", "toLong$UuidKt__UuidKt", "kotlin-stdlib"}, xs="kotlin/uuid/UuidKt")
@SourceDebugExtension(value={"SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/UuidKt__UuidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,447:1\n1#2:448\n*E\n"})
class UuidKt__UuidKt
extends UuidKt__UuidJVMKt {
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid uuidFromRandomBytes(@NotNull byte[] randomBytes) {
        Intrinsics.checkNotNullParameter(randomBytes, "randomBytes");
        randomBytes[6] = (byte)(randomBytes[6] & 0xF);
        randomBytes[6] = (byte)(randomBytes[6] | 0x40);
        randomBytes[8] = (byte)(randomBytes[8] & 0x3F);
        randomBytes[8] = (byte)(randomBytes[8] | 0x80);
        return Uuid.Companion.fromByteArray(randomBytes);
    }

    private static final long toLong$UuidKt__UuidKt(byte[] $this$toLong, int startIndex) {
        return ((long)$this$toLong[startIndex + 0] & 0xFFL) << 56 | ((long)$this$toLong[startIndex + 1] & 0xFFL) << 48 | ((long)$this$toLong[startIndex + 2] & 0xFFL) << 40 | ((long)$this$toLong[startIndex + 3] & 0xFFL) << 32 | ((long)$this$toLong[startIndex + 4] & 0xFFL) << 24 | ((long)$this$toLong[startIndex + 5] & 0xFFL) << 16 | ((long)$this$toLong[startIndex + 6] & 0xFFL) << 8 | (long)$this$toLong[startIndex + 7] & 0xFFL;
    }

    private static final void formatBytesInto$UuidKt__UuidKt(long $this$formatBytesInto, byte[] dst, int dstOffset, int count2) {
        long l = 0L;
        l = $this$formatBytesInto;
        int dstIndex = 0;
        dstIndex = dstOffset + 2 * count2;
        int n = 0;
        while (n < count2) {
            int it = n++;
            boolean bl = false;
            int n2 = (int)(l & 0xFFL);
            int byteDigits = HexExtensionsKt.getBYTE_TO_LOWER_CASE_HEX_DIGITS()[n2];
            dst[dstIndex += -1] = (byte)byteDigits;
            dst[dstIndex += -1] = (byte)(byteDigits >> 8);
            l >>= 8;
        }
    }

    private static final void checkHyphenAt$UuidKt__UuidKt(String $this$checkHyphenAt, int index) {
        boolean bl;
        boolean bl2 = bl = $this$checkHyphenAt.charAt(index) == '-';
        if (!bl) {
            boolean bl3 = false;
            String string = "Expected '-' (hyphen) at index 8, but was " + $this$checkHyphenAt.charAt(index);
            throw new IllegalArgumentException(string.toString());
        }
    }

    private static final void toByteArray$UuidKt__UuidKt(long $this$toByteArray, byte[] dst, int dstOffset) {
        for (int index = 0; index < 8; ++index) {
            int shift = 8 * (7 - index);
            dst[dstOffset + index] = (byte)($this$toByteArray >>> shift);
        }
    }

    public static final /* synthetic */ void access$formatBytesInto(long $receiver, byte[] dst, int dstOffset, int count2) {
        UuidKt__UuidKt.formatBytesInto$UuidKt__UuidKt($receiver, dst, dstOffset, count2);
    }

    public static final /* synthetic */ void access$toByteArray(long $receiver, byte[] dst, int dstOffset) {
        UuidKt__UuidKt.toByteArray$UuidKt__UuidKt($receiver, dst, dstOffset);
    }

    public static final /* synthetic */ long access$toLong(byte[] $receiver, int startIndex) {
        return UuidKt__UuidKt.toLong$UuidKt__UuidKt($receiver, startIndex);
    }

    public static final /* synthetic */ void access$checkHyphenAt(String $receiver, int index) {
        UuidKt__UuidKt.checkHyphenAt$UuidKt__UuidKt($receiver, index);
    }
}

