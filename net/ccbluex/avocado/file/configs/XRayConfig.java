/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.file.configs;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.features.module.modules.render.XRay;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/file/configs/XRayConfig;", "Lnet/ccbluex/avocado/file/FileConfig;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "loadConfig", "", "saveConfig", "Avocado"})
@SourceDebugExtension(value={"SMAP\nXRayConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XRayConfig.kt\nnet/ccbluex/avocado/file/configs/XRayConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1619#2:46\n1863#2:47\n1864#2:50\n1620#2:51\n1557#2:52\n1628#2,3:53\n1#3:48\n1#3:49\n*S KotlinDebug\n*F\n+ 1 XRayConfig.kt\nnet/ccbluex/avocado/file/configs/XRayConfig\n*L\n31#1:46\n31#1:47\n31#1:50\n31#1:51\n43#1:52\n43#1:53,3\n31#1:49\n*E\n"})
public final class XRayConfig
extends FileConfig {
    public XRayConfig(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(file);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void loadConfig() throws IOException {
        void $this$mapNotNullTo$iv;
        JsonElement jsonElement = FileExtensionsKt.readJson(this.getFile());
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray)jsonElement : null;
        if (jsonArray == null) {
            return;
        }
        JsonArray json = jsonArray;
        XRay.INSTANCE.getXrayBlocks().clear();
        Iterable iterable = json;
        Collection destination$iv = XRay.INSTANCE.getXrayBlocks();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv = $this$mapNotNullTo$iv;
        boolean $i$f$forEach = false;
        Iterator iterator2 = $this$forEach$iv$iv.iterator();
        while (iterator2.hasNext()) {
            Block it$iv;
            Block block;
            Object element$iv$iv;
            Object element$iv = element$iv$iv = iterator2.next();
            boolean bl = false;
            JsonElement it = (JsonElement)element$iv;
            boolean bl2 = false;
            Block b2 = block = BlockExtensionKt.getBlockById(it.getAsInt());
            boolean bl3 = false;
            if ((!Intrinsics.areEqual(b2, Blocks.air) ? block : null) == null) continue;
            it$iv = it$iv;
            boolean bl4 = false;
            destination$iv.add(it$iv);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void saveConfig() throws IOException {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = XRay.INSTANCE.getXrayBlocks();
        File file = this.getFile();
        boolean $i$f$map = false;
        void var3_4 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Block block = (Block)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Intrinsics.checkNotNull(it);
            collection.add(BlockExtensionKt.getId((Block)it));
        }
        FileExtensionsKt.writeJson$default(file, CollectionsKt.sorted((List)destination$iv$iv), null, 2, null);
    }
}

