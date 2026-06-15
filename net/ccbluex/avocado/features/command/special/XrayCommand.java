/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.special;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.module.modules.render.XRay;
import net.ccbluex.avocado.file.FileManager;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/special/XrayCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nXrayCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XrayCommand.kt\nnet/ccbluex/avocado/features/command/special/XrayCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,132:1\n1863#2,2:133\n774#2:139\n865#2,2:140\n1557#2:142\n1628#2,3:143\n774#2:146\n865#2,2:147\n774#2:149\n865#2,2:150\n774#2:152\n865#2,2:153\n1557#2:155\n1628#2,3:156\n774#2:159\n865#2,2:160\n774#2:162\n865#2,2:163\n11165#3:135\n11500#3,3:136\n*S KotlinDebug\n*F\n+ 1 XrayCommand.kt\nnet/ccbluex/avocado/features/command/special/XrayCommand\n*L\n89#1:133,2\n104#1:139\n104#1:140,2\n111#1:142\n111#1:143,3\n112#1:146\n112#1:147,2\n113#1:149\n113#1:150,2\n114#1:152\n114#1:153,2\n119#1:155\n119#1:156,3\n120#1:159\n120#1:160,2\n121#1:162\n121#1:163,2\n103#1:135\n103#1:136,3\n*E\n"})
public final class XrayCommand
extends Command {
    @NotNull
    public static final XrayCommand INSTANCE = new XrayCommand();

    private XrayCommand() {
        super("xray", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length > 1) {
            if (StringsKt.equals(args2[1], "add", true)) {
                if (args2.length > 2) {
                    try {
                        Block block;
                        try {
                            block = Block.getBlockById(Integer.parseInt(args2[2]));
                        }
                        catch (NumberFormatException exception) {
                            Block tmpBlock = Block.getBlockFromName(args2[2]);
                            if (tmpBlock == null || Block.getIdFromBlock(tmpBlock) <= 0) {
                                this.chat("\u00a77Block \u00a78" + args2[2] + "\u00a77 does not exist!");
                                return;
                            }
                            block = tmpBlock;
                        }
                        Block block2 = block;
                        if (block2 == null || XRay.INSTANCE.getXrayBlocks().contains(block2)) {
                            this.chat("This block is already on the list.");
                            return;
                        }
                        ((Collection)XRay.INSTANCE.getXrayBlocks()).add(block2);
                        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getXrayConfig(), false, 2, null);
                        this.chat("\u00a77Added block \u00a78" + block2.getLocalizedName() + "\u00a77.");
                        this.playEdit();
                    }
                    catch (NumberFormatException exception) {
                        this.chatSyntaxError();
                    }
                    return;
                }
                this.chatSyntax("xray add <block_id>");
                return;
            }
            if (StringsKt.equals(args2[1], "remove", true)) {
                if (args2.length > 2) {
                    try {
                        Block block;
                        try {
                            block = Block.getBlockById(Integer.parseInt(args2[2]));
                        }
                        catch (NumberFormatException exception) {
                            Block tmpBlock = Block.getBlockFromName(args2[2]);
                            if (tmpBlock == null || Block.getIdFromBlock(tmpBlock) <= 0) {
                                this.chat("\u00a77Block \u00a78" + args2[2] + "\u00a77 does not exist!");
                                return;
                            }
                            block = tmpBlock;
                        }
                        Block block3 = block;
                        if (block3 == null || !XRay.INSTANCE.getXrayBlocks().contains(block3)) {
                            this.chat("This block is not on the list.");
                            return;
                        }
                        XRay.INSTANCE.getXrayBlocks().remove(block3);
                        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getXrayConfig(), false, 2, null);
                        this.chat("\u00a77Removed block \u00a78" + block3.getLocalizedName() + "\u00a77.");
                        this.playEdit();
                    }
                    catch (NumberFormatException exception) {
                        this.chatSyntaxError();
                    }
                    return;
                }
                this.chatSyntax("xray remove <block_id>");
                return;
            }
            if (StringsKt.equals(args2[1], "list", true)) {
                this.chat("\u00a78Xray blocks:");
                Iterable $this$forEach$iv = XRay.INSTANCE.getXrayBlocks();
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    Block it = (Block)element$iv;
                    boolean bl = false;
                    INSTANCE.chat("\u00a78" + it.getLocalizedName() + " \u00a77-\u00a7c " + Block.getIdFromBlock(it));
                }
                return;
            }
        }
        this.chatSyntax("xray <add, remove, list>");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        List<String> list;
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length == 0) {
            return CollectionsKt.emptyList();
        }
        switch (args2.length) {
            case 1: {
                void $this$filterTo$iv$iv;
                Iterable $this$mapTo$iv$iv;
                String[] stringArray = new String[]{"add", "remove", "list"};
                String[] $this$map$iv = stringArray;
                boolean $i$f$map = false;
                String[] stringArray2 = $this$map$iv;
                Collection destination$iv$iv = new ArrayList($this$map$iv.length);
                boolean $i$f$mapTo = false;
                int n = ((void)$this$mapTo$iv$iv).length;
                for (int j = 0; j < n; ++j) {
                    void it;
                    void item$iv$iv;
                    void var10_27 = item$iv$iv = $this$mapTo$iv$iv[j];
                    Collection collection = destination$iv$iv;
                    boolean bl = false;
                    String string = it.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                    collection.add(string);
                }
                Iterable $this$filter$iv = (List)destination$iv$iv;
                boolean $i$f$filter = false;
                $this$mapTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    String it = (String)element$iv$iv;
                    boolean bl = false;
                    if (!StringsKt.startsWith(it, args2[0], true)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                list = (List)destination$iv$iv;
                break;
            }
            case 2: {
                String string = args2[0].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                if (Intrinsics.areEqual(string2, "add")) {
                    Iterable $this$filterTo$iv$iv;
                    String it;
                    Iterable $this$mapTo$iv$iv;
                    Set set = Block.blockRegistry.getKeys();
                    Intrinsics.checkNotNullExpressionValue(set, "getKeys(...)");
                    Iterable $this$map$iv = set;
                    boolean $i$f$map = false;
                    Iterable destination$iv$iv = $this$map$iv;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    boolean $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        ResourceLocation bl = (ResourceLocation)item$iv$iv;
                        Collection collection = destination$iv$iv2;
                        boolean bl2 = false;
                        String string3 = ((ResourceLocation)((Object)it)).getResourcePath();
                        Intrinsics.checkNotNullExpressionValue(string3, "getResourcePath(...)");
                        String string4 = string3.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(string4, "toLowerCase(...)");
                        collection.add(string4);
                    }
                    Iterable $this$filter$iv = (List)destination$iv$iv2;
                    boolean $i$f$filter = false;
                    $this$mapTo$iv$iv = $this$filter$iv;
                    destination$iv$iv2 = new ArrayList();
                    boolean $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (String)element$iv$iv;
                        boolean bl = false;
                        String string5 = it.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(string5, "toLowerCase(...)");
                        if (!(Block.getBlockFromName(string5) != null)) continue;
                        destination$iv$iv2.add(element$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv2;
                    $i$f$filter = false;
                    $this$filterTo$iv$iv = $this$filter$iv;
                    destination$iv$iv2 = new ArrayList();
                    $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (String)element$iv$iv;
                        boolean bl = false;
                        Set<Block> set2 = XRay.INSTANCE.getXrayBlocks();
                        String string6 = it.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(string6, "toLowerCase(...)");
                        if (!(!set2.contains(Block.getBlockFromName(string6)))) continue;
                        destination$iv$iv2.add(element$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv2;
                    $i$f$filter = false;
                    $this$filterTo$iv$iv = $this$filter$iv;
                    destination$iv$iv2 = new ArrayList();
                    $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (String)element$iv$iv;
                        boolean bl = false;
                        if (!StringsKt.startsWith(it, args2[1], true)) continue;
                        destination$iv$iv2.add(element$iv$iv);
                    }
                    return (List)destination$iv$iv2;
                }
                if (Intrinsics.areEqual(string2, "remove")) {
                    Object it;
                    Iterable $this$mapTo$iv$iv;
                    Set set = Block.blockRegistry.getKeys();
                    Intrinsics.checkNotNullExpressionValue(set, "getKeys(...)");
                    Iterable $this$map$iv = set;
                    boolean $i$f$map = false;
                    Iterable $this$filterTo$iv$iv = $this$map$iv;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    boolean $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        it = (ResourceLocation)item$iv$iv;
                        Collection collection = destination$iv$iv;
                        boolean bl = false;
                        String string7 = ((ResourceLocation)it).getResourcePath();
                        Intrinsics.checkNotNullExpressionValue(string7, "getResourcePath(...)");
                        String string8 = string7.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(string8, "toLowerCase(...)");
                        collection.add(string8);
                    }
                    Iterable $this$filter$iv = (List)destination$iv$iv;
                    boolean $i$f$filter = false;
                    $this$mapTo$iv$iv = $this$filter$iv;
                    destination$iv$iv = new ArrayList();
                    boolean $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (String)element$iv$iv;
                        boolean bl = false;
                        if (!XRay.INSTANCE.getXrayBlocks().contains(Block.getBlockFromName((String)it))) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv;
                    $i$f$filter = false;
                    $this$filterTo$iv$iv = $this$filter$iv;
                    destination$iv$iv = new ArrayList();
                    $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (String)element$iv$iv;
                        boolean bl = false;
                        if (!StringsKt.startsWith((String)it, args2[1], true)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    return (List)destination$iv$iv;
                }
                list = CollectionsKt.emptyList();
                break;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }
}

