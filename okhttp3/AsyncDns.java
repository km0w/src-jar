/*
 * Decompiled with CFR 0.152.
 */
package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Dns;
import okhttp3.ExperimentalOkHttpApi;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \t2\u00020\u0001:\u0003\b\t\nJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\u000b\u00c0\u0006\u0001"}, d2={"Lokhttp3/AsyncDns;", "", "query", "", "hostname", "", "callback", "Lokhttp3/AsyncDns$Callback;", "Callback", "Companion", "DnsClass", "okhttp"})
@ExperimentalOkHttpApi
public interface AsyncDns {
    @NotNull
    public static final Companion Companion = okhttp3.AsyncDns$Companion.$$INSTANCE;
    public static final int TYPE_A = 1;
    public static final int TYPE_AAAA = 28;

    public void query(@NotNull String var1, @NotNull Callback var2);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\r\u00c0\u0006\u0001"}, d2={"Lokhttp3/AsyncDns$Callback;", "", "onFailure", "", "hostname", "", "e", "Ljava/io/IOException;", "Lokio/IOException;", "onResponse", "addresses", "", "Ljava/net/InetAddress;", "okhttp"})
    @ExperimentalOkHttpApi
    public static interface Callback {
        public void onResponse(@NotNull String var1, @NotNull List<? extends InetAddress> var2);

        public void onFailure(@NotNull String var1, @NotNull IOException var2);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001f\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lokhttp3/AsyncDns$Companion;", "", "()V", "TYPE_A", "", "TYPE_AAAA", "toDns", "Lokhttp3/Dns;", "asyncDns", "", "Lokhttp3/AsyncDns;", "([Lokhttp3/AsyncDns;)Lokhttp3/Dns;", "okhttp"})
    @ExperimentalOkHttpApi
    @SourceDebugExtension(value={"SMAP\nAsyncDns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncDns.kt\nokhttp3/AsyncDns$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n13309#2,2:138\n1855#3,2:140\n*S KotlinDebug\n*F\n+ 1 AsyncDns.kt\nokhttp3/AsyncDns$Companion\n*L\n93#1:138,2\n126#1:140,2\n*E\n"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        public static final int TYPE_A = 1;
        public static final int TYPE_AAAA = 28;

        private Companion() {
        }

        @NotNull
        public final Dns toDns(AsyncDns ... asyncDns) {
            Intrinsics.checkNotNullParameter(asyncDns, "asyncDns");
            return arg_0 -> Companion.toDns$lambda$2(asyncDns, arg_0);
        }

        private static final List toDns$lambda$2(AsyncDns[] $asyncDns, String hostname) {
            Object it;
            Intrinsics.checkNotNullParameter($asyncDns, "$asyncDns");
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            List allAddresses = new ArrayList();
            List allExceptions = new ArrayList();
            CountDownLatch latch = new CountDownLatch($asyncDns.length);
            AsyncDns[] $this$forEach$iv = $asyncDns;
            boolean $i$f$forEach = false;
            for (AsyncDns element$iv : $this$forEach$iv) {
                it = element$iv;
                boolean bl = false;
                it.query(hostname, new Callback(allAddresses, latch, allExceptions){
                    final /* synthetic */ List<InetAddress> $allAddresses;
                    final /* synthetic */ CountDownLatch $latch;
                    final /* synthetic */ List<IOException> $allExceptions;
                    {
                        this.$allAddresses = $allAddresses;
                        this.$latch = $latch;
                        this.$allExceptions = $allExceptions;
                    }

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     */
                    public void onResponse(@NotNull String hostname, @NotNull List<? extends InetAddress> addresses) {
                        Intrinsics.checkNotNullParameter(hostname, "hostname");
                        Intrinsics.checkNotNullParameter(addresses, "addresses");
                        List<InetAddress> list = this.$allAddresses;
                        List<InetAddress> list2 = this.$allAddresses;
                        List<InetAddress> list3 = list;
                        synchronized (list3) {
                            boolean bl = false;
                            boolean bl2 = list2.addAll((Collection<InetAddress>)addresses);
                        }
                        this.$latch.countDown();
                    }

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     */
                    public void onFailure(@NotNull String hostname, @NotNull IOException e2) {
                        Intrinsics.checkNotNullParameter(hostname, "hostname");
                        Intrinsics.checkNotNullParameter(e2, "e");
                        List<IOException> list = this.$allExceptions;
                        List<IOException> list2 = this.$allExceptions;
                        List<IOException> list3 = list;
                        synchronized (list3) {
                            boolean bl = false;
                            boolean bl2 = list2.add(e2);
                        }
                        this.$latch.countDown();
                    }
                });
            }
            latch.await();
            if (allAddresses.isEmpty()) {
                IOException iOException = (IOException)CollectionsKt.firstOrNull(allExceptions);
                if (iOException == null) {
                    iOException = new UnknownHostException("No results for " + hostname);
                }
                IOException first2 = iOException;
                Iterable $this$forEach$iv2 = CollectionsKt.drop(allExceptions, 1);
                boolean $i$f$forEach2 = false;
                for (AsyncDns element$iv : $this$forEach$iv2) {
                    it = (IOException)((Object)element$iv);
                    boolean bl = false;
                    ExceptionsKt.addSuppressed(first2, (Throwable)it);
                }
                throw first2;
            }
            return allAddresses;
        }

        static {
            $$INSTANCE = new Companion();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lokhttp3/AsyncDns$DnsClass;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "IPV4", "IPV6", "okhttp"})
    @ExperimentalOkHttpApi
    public static final class DnsClass
    extends Enum<DnsClass> {
        private final int type;
        public static final /* enum */ DnsClass IPV4 = new DnsClass(1);
        public static final /* enum */ DnsClass IPV6 = new DnsClass(28);
        private static final /* synthetic */ DnsClass[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private DnsClass(int type) {
            this.type = type;
        }

        public final int getType() {
            return this.type;
        }

        public static DnsClass[] values() {
            return (DnsClass[])$VALUES.clone();
        }

        public static DnsClass valueOf(String value) {
            return Enum.valueOf(DnsClass.class, value);
        }

        @NotNull
        public static EnumEntries<DnsClass> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = dnsClassArray = new DnsClass[]{DnsClass.IPV4, DnsClass.IPV6};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

