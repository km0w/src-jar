/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.api;

import java.util.Collection;
import java.util.List;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.inventory.ItemUtils;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/script/api/ScriptTab;", "Lnet/minecraft/creativetab/CreativeTabs;", "tabObject", "Ljdk/nashorn/api/scripting/JSObject;", "<init>", "(Ljdk/nashorn/api/scripting/JSObject;)V", "items", "", "Lnet/minecraft/item/ItemStack;", "getItems", "()[Lnet/minecraft/item/ItemStack;", "[Lnet/minecraft/item/ItemStack;", "getTabIconItem", "Lnet/minecraft/item/Item;", "getTranslatedTabLabel", "", "displayAllReleventItems", "", "", "Companion", "Avocado"})
@SourceDebugExtension(value={"SMAP\nScriptTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScriptTab.kt\nnet/ccbluex/avocado/script/api/ScriptTab\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1863#2,2:35\n*S KotlinDebug\n*F\n+ 1 ScriptTab.kt\nnet/ccbluex/avocado/script/api/ScriptTab\n*L\n33#1:35,2\n*E\n"})
public final class ScriptTab
extends CreativeTabs {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final JSObject tabObject;
    @NotNull
    private final ItemStack[] items;

    public ScriptTab(@NotNull JSObject tabObject) {
        Intrinsics.checkNotNullParameter(tabObject, "tabObject");
        int n = ScriptTab.Companion.getNextTabId();
        Object object = tabObject.getMember("name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        super(n, (String)object);
        this.tabObject = tabObject;
        Object object2 = ScriptUtils.convert(this.tabObject.getMember("items"), ItemStack[].class);
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Array<net.minecraft.item.ItemStack>");
        this.items = (ItemStack[])object2;
    }

    @NotNull
    public final ItemStack[] getItems() {
        return this.items;
    }

    @Override
    @Nullable
    public Item getTabIconItem() {
        Object object = this.tabObject.getMember("icon");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        ItemStack itemStack = ItemUtils.INSTANCE.createItem((String)object);
        return itemStack != null ? itemStack.getItem() : null;
    }

    @Override
    @NotNull
    public String getTranslatedTabLabel() {
        Object object = this.tabObject.getMember("name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        return (String)object;
    }

    @Override
    public void displayAllReleventItems(@NotNull List<ItemStack> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Iterable $this$forEach$iv = items;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            ItemStack it = (ItemStack)element$iv;
            boolean bl = false;
            ((Collection)items).add(it);
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/script/api/ScriptTab$Companion;", "", "<init>", "()V", "getNextTabId", "", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        private final int getNextTabId() {
            int n = CreativeTabs.creativeTabArray.length;
            for (int i2 = 0; i2 < n; ++i2) {
                if (CreativeTabs.creativeTabArray[i2] != null) continue;
                return i2;
            }
            throw new IllegalStateException("No free CreativeTabs slots");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

