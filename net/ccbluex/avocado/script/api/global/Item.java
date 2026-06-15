/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.api.global;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.inventory.ItemUtils;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/script/api/global/Item;", "", "<init>", "()V", "create", "Lnet/minecraft/item/ItemStack;", "itemArguments", "", "Avocado"})
public final class Item {
    @NotNull
    public static final Item INSTANCE = new Item();

    private Item() {
    }

    @JvmStatic
    @Nullable
    public static final ItemStack create(@NotNull String itemArguments) {
        Intrinsics.checkNotNullParameter(itemArguments, "itemArguments");
        return ItemUtils.INSTANCE.createItem(itemArguments);
    }
}

