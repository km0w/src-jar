/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.HttpUtilsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ(\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u001e\u0010\u0017\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\u0006\u0010\b\u001a\u00020\tH\u0002\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/utils/io/Downloader;", "", "<init>", "()V", "download", "", "url", "", "targetFile", "Ljava/io/File;", "parallelism", "", "chunkSize", "", "(Ljava/lang/String;Ljava/io/File;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileSizeAndRangeSupport", "Lkotlin/Pair;", "", "downloadWholeFile", "downloadChunk", "start", "end", "tempFile", "mergeChunks", "tempFiles", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nHttpUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpUtils.kt\nnet/ccbluex/avocado/utils/io/Downloader\n+ 2 HttpUtils.kt\nnet/ccbluex/avocado/utils/io/HttpUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n82#2:211\n1#3:212\n*S KotlinDebug\n*F\n+ 1 HttpUtils.kt\nnet/ccbluex/avocado/utils/io/Downloader\n*L\n193#1:211\n*E\n"})
public final class Downloader {
    @NotNull
    public static final Downloader INSTANCE = new Downloader();

    private Downloader() {
    }

    @Nullable
    public final Object download(@NotNull String url, @NotNull File targetFile, int parallelism, long chunkSize, @NotNull Continuation<? super Unit> $completion) {
        Object object = BuildersKt.withContext(Dispatchers.getIO(), (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(parallelism, chunkSize, url, targetFile, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ int $parallelism;
            final /* synthetic */ long $chunkSize;
            final /* synthetic */ String $url;
            final /* synthetic */ File $targetFile;
            {
                this.$parallelism = $parallelism;
                this.$chunkSize = $chunkSize;
                this.$url = $url;
                this.$targetFile = $targetFile;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var20_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$withContext = (CoroutineScope)this.L$0;
                        if (!(this.$parallelism > 0)) {
                            var4_4 = "Failed requirement.";
                            throw new IllegalArgumentException(var4_4.toString());
                        }
                        if (!(this.$chunkSize >= 1024L)) {
                            var4_5 = "Failed requirement.";
                            throw new IllegalArgumentException(var4_5.toString());
                        }
                        if (this.$parallelism == 1) {
                            Downloader.INSTANCE.downloadWholeFile(this.$url, this.$targetFile);
                            return Unit.INSTANCE;
                        }
                        var3_7 = Downloader.access$getFileSizeAndRangeSupport(Downloader.INSTANCE, this.$url);
                        fileSize = ((Number)var3_7.component1()).longValue();
                        supportsRange = (Boolean)var3_7.component2();
                        if (fileSize <= 0L || !supportsRange) {
                            Downloader.INSTANCE.downloadWholeFile(this.$url, this.$targetFile);
                            return Unit.INSTANCE;
                        }
                        maxConcurrency = (int)((fileSize + this.$chunkSize - 1L) / this.$chunkSize);
                        semaphore = SemaphoreKt.Semaphore$default(this.$parallelism, 0, 2, null);
                        ClientUtils.INSTANCE.getLOGGER().info("[HTTP] Starting " + Math.min(this.$parallelism, maxConcurrency) + " tasks for downloading " + this.$url + " to " + this.$targetFile);
                        var10_11 = this.$chunkSize;
                        var12_12 = this.$targetFile;
                        var13_13 = this.$url;
                        var14_14 = new ArrayList<Deferred>(maxConcurrency);
                        var15_15 = 0;
                        while (var15_15 < maxConcurrency) {
                            var17_17 = var16_16 = var15_15++;
                            var19_19 = var14_14;
                            $i$a$-List-Downloader$download$2$tempFiles$1 = false;
                            var19_19.add(BuildersKt.async$default($this$withContext, null, null, new Function2<CoroutineScope, Continuation<? super File>, Object>(semaphore, (int)chunkIndex, var10_11, fileSize, var12_12, var13_13, null){
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                int I$0;
                                long J$0;
                                long J$1;
                                int label;
                                final /* synthetic */ Semaphore $semaphore;
                                final /* synthetic */ int $chunkIndex;
                                final /* synthetic */ long $chunkSize;
                                final /* synthetic */ long $fileSize;
                                final /* synthetic */ File $targetFile;
                                final /* synthetic */ String $url;
                                {
                                    this.$semaphore = $semaphore;
                                    this.$chunkIndex = $chunkIndex;
                                    this.$chunkSize = $chunkSize;
                                    this.$fileSize = $fileSize;
                                    this.$targetFile = $targetFile;
                                    this.$url = $url;
                                    super(2, $completion);
                                }

                                /*
                                 * WARNING - Removed try catching itself - possible behaviour change.
                                 * Unable to fully structure code
                                 */
                                public final Object invokeSuspend(Object var1_1) {
                                    var19_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure(var1_1);
                                            var2_3 = this.$semaphore;
                                            var3_4 = this.$chunkIndex;
                                            var4_5 = this.$chunkSize;
                                            var6_6 = this.$fileSize;
                                            var8_7 = this.$targetFile;
                                            var9_8 = this.$url;
                                            $i$f$withPermit = false;
                                            this.L$0 = $this$withPermit$iv;
                                            this.L$1 = var8_7;
                                            this.L$2 = var9_8;
                                            this.I$0 = var3_4;
                                            this.J$0 = var4_5;
                                            this.J$1 = var6_6;
                                            this.label = 1;
                                            v0 = $this$withPermit$iv.acquire(this);
                                            if (v0 == var19_2) {
                                                return var19_2;
                                            }
                                            ** GOTO lbl34
                                        }
                                        case 1: {
                                            $i$f$withPermit = false;
                                            var6_6 = this.J$1;
                                            var4_5 = this.J$0;
                                            var3_4 = this.I$0;
                                            var9_8 = (String)this.L$2;
                                            var8_7 = (File)this.L$1;
                                            $this$withPermit$iv = (Semaphore)this.L$0;
                                            ResultKt.throwOnFailure($result);
                                            v0 = $result;
lbl34:
                                            // 2 sources

                                            try {
                                                $i$a$-withPermit-Downloader$download$2$tempFiles$1$1$1 = false;
                                                start = (long)var3_4 * var4_5;
                                                end = Math.min((long)(var3_4 + 1) * var4_5 - 1L, var6_6 - 1L);
                                                tempFile = new File(var8_7.getParent(), "chunk_" + var3_4 + ".tmp");
                                                Downloader.access$downloadChunk(Downloader.INSTANCE, var9_8, start, end, tempFile);
                                                var17_15 = tempFile;
                                            }
                                            finally {
                                                $this$withPermit$iv.release();
                                            }
                                            return var17_15;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super File> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }, 3, null));
                        }
                        this.label = 1;
                        v0 = AwaitKt.awaitAll((Collection)var14_14, (Continuation)this);
                        if (v0 == var20_2) {
                            return var20_2;
                        }
                        ** GOTO lbl46
                    }
                    case 1: {
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl46:
                        // 2 sources

                        tempFiles = (List)v0;
                        Downloader.access$mergeChunks(Downloader.INSTANCE, tempFiles, this.$targetFile);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object download$default(Downloader downloader, String string, File file, int n, long l, Continuation continuation, int n2, Object object) {
        if ((n2 & 4) != 0) {
            n = 4;
        }
        if ((n2 & 8) != 0) {
            l = 0x200000L;
        }
        return downloader.download(string, file, n, l, continuation);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final Pair<Long, Boolean> getFileSizeAndRangeSupport(String url) {
        Pair<Long, Boolean> pair;
        Closeable closeable = HttpUtilsKt.head(HttpUtilsKt.getHttpClient(), url);
        Throwable throwable = null;
        try {
            Response response = (Response)closeable;
            boolean bl = false;
            if (!response.isSuccessful()) {
                Pair<Long, Boolean> pair2 = new Pair<Long, Boolean>(-1L, false);
                return pair2;
            }
            Object object = Response.header$default(response, "Content-Length", null, 2, null);
            long contentLength = object != null && (object = StringsKt.toLongOrNull((String)object)) != null ? (Long)object : -1L;
            String acceptRanges = Response.header$default(response, "Accept-Ranges", null, 2, null);
            boolean supportsRange = Intrinsics.areEqual(acceptRanges, "bytes");
            pair = new Pair<Long, Boolean>(contentLength, supportsRange);
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
        return pair;
    }

    public final void downloadWholeFile(@NotNull String url, @NotNull File targetFile) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(targetFile, "targetFile");
        HttpUtilsKt.toFile(HttpUtilsKt.get(HttpUtilsKt.getHttpClient(), url), targetFile);
    }

    /*
     * WARNING - void declaration
     */
    private final void downloadChunk(String url, long start, long end, File tempFile) {
        try {
            void $this$downloadChunk_u24lambda_u241;
            Request.Builder builder;
            OkHttpClient $this$newCall$iv = HttpUtilsKt.getHttpClient();
            boolean $i$f$newCall = false;
            Request.Builder builder2 = builder = new Request.Builder();
            OkHttpClient okHttpClient = $this$newCall$iv;
            boolean bl = false;
            $this$downloadChunk_u24lambda_u241.url(url).addHeader("Range", "bytes=" + start + "-" + end);
            HttpUtilsKt.toFile(okHttpClient.newCall(builder.build()).execute(), tempFile);
        }
        catch (IOException e2) {
            throw new IOException("Failed to download chunk from " + start + " to " + end, e2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void mergeChunks(List<? extends File> tempFiles2, File targetFile) {
        Closeable closeable = Okio.buffer(Okio.sink$default(targetFile, false, 1, null));
        Throwable throwable = null;
        try {
            BufferedSink mergedSink = (BufferedSink)closeable;
            boolean bl = false;
            for (File file : tempFiles2) {
                Closeable closeable2 = Okio.buffer(Okio.source(file));
                Throwable throwable2 = null;
                try {
                    Source p0 = (Source)closeable2;
                    boolean bl2 = false;
                    boolean $i$f$mergeChunks$lambda$2$stub_for_inlining = false;
                    long l = mergedSink.writeAll(p0);
                }
                catch (Throwable throwable3) {
                    throwable2 = throwable3;
                    throw throwable3;
                }
                finally {
                    CloseableKt.closeFinally(closeable2, throwable2);
                }
                file.delete();
            }
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable4) {
            throwable = throwable4;
            throw throwable4;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    public static final /* synthetic */ Pair access$getFileSizeAndRangeSupport(Downloader $this, String url) {
        return $this.getFileSizeAndRangeSupport(url);
    }

    public static final /* synthetic */ void access$mergeChunks(Downloader $this, List tempFiles2, File targetFile) {
        $this.mergeChunks(tempFiles2, targetFile);
    }

    public static final /* synthetic */ void access$downloadChunk(Downloader $this, String url, long start, long end, File tempFile) {
        $this.downloadChunk(url, start, end, tempFile);
    }
}

