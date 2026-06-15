/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.remapper;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.Downloader;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u001a\u0010\u0017\u001a\u00020\u00052\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u001a\u001a\u00020\u0005J\"\u0010\u001b\u001a\u00020\u00052\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rRb\u0010\u000e\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00100\u000fj*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0010`\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000Rb\u0010\u0011\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00100\u000fj*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0010`\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lnet/ccbluex/avocado/script/remapper/Remapper;", "", "<init>", "()V", "CLIENT_CLOUD", "", "SRG_NAME", "srgFile", "Ljava/io/File;", "value", "", "mappingsLoaded", "getMappingsLoaded", "()Z", "fields", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "methods", "loadSrg", "", "hashMatches", "sha256File", "parseSrg", "remapField", "clazz", "Ljava/lang/Class;", "name", "remapMethod", "desc", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRemapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Remapper.kt\nnet/ccbluex/avocado/script/remapper/Remapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,133:1\n381#2,7:134\n381#2,7:141\n*S KotlinDebug\n*F\n+ 1 Remapper.kt\nnet/ccbluex/avocado/script/remapper/Remapper\n*L\n103#1:134,7\n115#1:141,7\n*E\n"})
public final class Remapper {
    @NotNull
    public static final Remapper INSTANCE = new Remapper();
    @NotNull
    private static final String CLIENT_CLOUD = "https://cloud.liquidbounce.net/LiquidBounce";
    @NotNull
    private static final String SRG_NAME = "stable_22";
    @NotNull
    private static final File srgFile = new File(FileManager.INSTANCE.getDir(), "mcp-stable_22.srg");
    private static boolean mappingsLoaded;
    @NotNull
    private static final HashMap<String, HashMap<String, String>> fields;
    @NotNull
    private static final HashMap<String, HashMap<String, String>> methods;

    private Remapper() {
    }

    public final boolean getMappingsLoaded() {
        return mappingsLoaded;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void loadSrg() {
        if (mappingsLoaded) {
            return;
        }
        Remapper remapper = this;
        synchronized (remapper) {
            boolean bl = false;
            if (mappingsLoaded) {
                return;
            }
            mappingsLoaded = false;
            File sha256File = new File(FileManager.INSTANCE.getDir(), "mcp-stable_22.srg.sha256");
            if (!sha256File.exists() || !sha256File.isFile() || FileExtensionsKt.isEmpty(sha256File)) {
                sha256File.createNewFile();
                Downloader.INSTANCE.downloadWholeFile("https://cloud.liquidbounce.net/LiquidBounce/srgs/mcp-stable_22.srg.sha256", sha256File);
                ClientUtils.INSTANCE.getLOGGER().info("[Remapper] Downloaded stable_22 sha256.");
            }
            if (!srgFile.exists() || !INSTANCE.hashMatches(srgFile, sha256File)) {
                srgFile.createNewFile();
                BuildersKt.runBlocking$default(null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
                    int label;

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure(object);
                                this.label = 1;
                                Object object3 = Downloader.download$default(Downloader.INSTANCE, "https://cloud.liquidbounce.net/LiquidBounce/srgs/mcp-stable_22.srg", Remapper.access$getSrgFile$p(), 0, 0L, this, 12, null);
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure($result);
                                Object object3 = $result;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }, 1, null);
                ClientUtils.INSTANCE.getLOGGER().info("[Remapper] Downloaded stable_22.");
            }
            INSTANCE.parseSrg();
            mappingsLoaded = true;
            ClientUtils.INSTANCE.getLOGGER().info("[Remapper] Successfully loaded SRG mappings.");
            Unit unit = Unit.INSTANCE;
        }
    }

    private final boolean hashMatches(File srgFile, File sha256File) {
        if (!sha256File.exists()) {
            ClientUtils.INSTANCE.getLOGGER().warn("[Remapper] No sha256 file found.");
            return false;
        }
        String hash = FileExtensionsKt.sha256(srgFile);
        String sha256 = StringsKt.substringBefore$default(FilesKt.readText$default(sha256File, null, 1, null), ' ', null, 2, null);
        return Intrinsics.areEqual(sha256, hash);
    }

    private final void parseSrg() {
        FilesKt.forEachLine$default(srgFile, null, Remapper::parseSrg$lambda$2, 1, null);
    }

    @NotNull
    public final String remapField(@NotNull Class<?> clazz, @NotNull String name) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap<String, String> hashMap = fields.get(clazz.getName());
        if (hashMap == null || (hashMap = hashMap.get(name)) == null) {
            hashMap = name;
        }
        return hashMap;
    }

    @NotNull
    public final String remapMethod(@NotNull Class<?> clazz, @NotNull String name, @NotNull String desc) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        HashMap<String, String> hashMap = methods.get(clazz.getName());
        if (hashMap == null || (hashMap = (String)hashMap.get(name + desc)) == null) {
            hashMap = name;
        }
        return hashMap;
    }

    private static final Unit parseSrg$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        char[] cArray = new char[]{' '};
        List args2 = StringsKt.split$default((CharSequence)it, cArray, false, 0, 6, null);
        if (StringsKt.startsWith$default(it, "FD:", false, 2, null)) {
            Object object;
            name = (String)args2.get(1);
            String srg = (String)args2.get(2);
            String className = StringsKt.replace$default(StringsKt.substringBeforeLast$default(name, '/', null, 2, null), '/', '.', false, 4, null);
            String fieldName = StringsKt.substringAfterLast$default(name, '/', null, 2, null);
            String fieldSrg = StringsKt.substringAfterLast$default(srg, '/', null, 2, null);
            Map $this$getOrPut$iv = fields;
            boolean $i$f$getOrPut = false;
            Object value$iv = $this$getOrPut$iv.get(className);
            if (value$iv == null) {
                boolean bl = false;
                boolean $i$f$parseSrg$lambda$2$stub_for_inlining = false;
                HashMap answer$iv = new HashMap();
                $this$getOrPut$iv.put(className, answer$iv);
                object = answer$iv;
            } else {
                object = value$iv;
            }
            ((Map)object).put(fieldSrg, fieldName);
        } else if (StringsKt.startsWith$default(it, "MD:", false, 2, null)) {
            Object object;
            name = (String)args2.get(1);
            String desc = (String)args2.get(2);
            String srg = (String)args2.get(3);
            String className = StringsKt.replace$default(StringsKt.substringBeforeLast$default(name, '/', null, 2, null), '/', '.', false, 4, null);
            String methodName = StringsKt.substringAfterLast$default(name, '/', null, 2, null);
            String methodSrg = StringsKt.substringAfterLast$default(srg, '/', null, 2, null);
            Map $this$getOrPut$iv = methods;
            boolean $i$f$getOrPut = false;
            Object value$iv = $this$getOrPut$iv.get(className);
            if (value$iv == null) {
                boolean bl = false;
                boolean $i$f$parseSrg$lambda$2$stub_for_inlining$1 = false;
                HashMap answer$iv = new HashMap();
                $this$getOrPut$iv.put(className, answer$iv);
                object = answer$iv;
            } else {
                object = value$iv;
            }
            Map map2 = (Map)object;
            map2.put(methodSrg + desc, methodName);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ File access$getSrgFile$p() {
        return srgFile;
    }

    static {
        fields = new HashMap();
        methods = new HashMap();
    }
}

