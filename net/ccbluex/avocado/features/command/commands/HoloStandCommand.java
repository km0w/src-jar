/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/command/commands/HoloStandCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
@SourceDebugExtension(value={"SMAP\nHoloStandCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoloStandCommand.kt\nnet/ccbluex/avocado/features/command/commands/HoloStandCommand\n+ 2 NBTExtensions.kt\nnet/ccbluex/avocado/utils/extensions/NBTExtensionsKt\n*L\n1#1,66:1\n60#2:67\n60#2:68\n20#2,2:69\n36#2,2:71\n20#2,2:73\n20#2,2:75\n64#2:77\n56#2,2:78\n52#2,2:80\n*S KotlinDebug\n*F\n+ 1 HoloStandCommand.kt\nnet/ccbluex/avocado/features/command/commands/HoloStandCommand\n*L\n38#1:67\n39#1:68\n40#1:69,2\n41#1:71,2\n42#1:73,2\n43#1:75,2\n44#1:77\n44#1:78,2\n39#1:80,2\n*E\n"})
public final class HoloStandCommand
extends Command {
    @NotNull
    public static final HoloStandCommand INSTANCE = new HoloStandCommand();

    private HoloStandCommand() {
        super("holostand", new String[0]);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length > 4) {
            if (this.getMc().playerController.isNotCreative()) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to be in creative mode.");
                return;
            }
            try {
                void value$iv;
                void key$iv;
                void $this$set$iv;
                String key$iv2;
                NBTTagCompound $this$set$iv2;
                NBTTagCompound nBTTagCompound;
                void $this$execute_u24lambda_u242;
                NBTTagCompound nBTTagCompound2;
                double x = Double.parseDouble(args2[1]);
                double y = Double.parseDouble(args2[2]);
                double z = Double.parseDouble(args2[3]);
                String message = StringUtils.INSTANCE.toCompleteString(args2, 4);
                ItemStack itemStack = new ItemStack(Items.armor_stand);
                boolean $i$f$NBTTagCompound = false;
                NBTTagCompound nBTTagCompound3 = nBTTagCompound2 = new NBTTagCompound();
                ItemStack itemStack2 = itemStack;
                boolean bl = false;
                void var14_13 = $this$execute_u24lambda_u242;
                String string = "EntityTag";
                boolean $i$f$NBTTagCompound22 = false;
                NBTTagCompound $this$execute_u24lambda_u242_u24lambda_u241 = nBTTagCompound = new NBTTagCompound();
                boolean bl2 = false;
                NBTTagCompound nBTTagCompound4 = $this$execute_u24lambda_u242_u24lambda_u241;
                String string2 = "Invisible";
                int value$iv2 = 1;
                boolean $i$f$set = false;
                $this$set$iv2.setInteger(key$iv2, value$iv2);
                $this$set$iv2 = $this$execute_u24lambda_u242_u24lambda_u241;
                key$iv2 = "CustomName";
                boolean $i$f$set2 = false;
                $this$set$iv2.setString(key$iv2, message);
                $this$set$iv2 = $this$execute_u24lambda_u242_u24lambda_u241;
                key$iv2 = "CustomNameVisible";
                value$iv2 = 1;
                $i$f$set = false;
                $this$set$iv2.setInteger(key$iv2, value$iv2);
                $this$set$iv2 = $this$execute_u24lambda_u242_u24lambda_u241;
                key$iv2 = "NoGravity";
                value$iv2 = 1;
                $i$f$set = false;
                $this$set$iv2.setInteger(key$iv2, value$iv2);
                $this$set$iv2 = $this$execute_u24lambda_u242_u24lambda_u241;
                key$iv2 = "Pos";
                boolean $i$f$NBTTagList22 = false;
                NBTTagList $this$execute_u24lambda_u242_u24lambda_u241_u24lambda_u240 = $i$f$set = new NBTTagList();
                boolean bl3 = false;
                $this$execute_u24lambda_u242_u24lambda_u241_u24lambda_u240.appendTag(new NBTTagDouble(x));
                $this$execute_u24lambda_u242_u24lambda_u241_u24lambda_u240.appendTag(new NBTTagDouble(y));
                $this$execute_u24lambda_u242_u24lambda_u241_u24lambda_u240.appendTag(new NBTTagDouble(z));
                NBTTagList $i$f$NBTTagList22 = $i$f$set;
                $i$f$set = false;
                $this$set$iv2.setTag(key$iv2, (NBTBase)value$iv);
                NBTTagCompound $i$f$NBTTagCompound22 = nBTTagCompound;
                boolean $i$f$set3 = false;
                $this$set$iv.setTag((String)key$iv, (NBTBase)value$iv);
                itemStack2.setTagCompound(nBTTagCompound2);
                itemStack.setStackDisplayName("\u00a7c\u00a7lHolo\u00a7eStand");
                PacketUtils.sendPacket$default(new C10PacketCreativeInventoryAction(36, itemStack), false, 2, null);
                this.chat("The HoloStand was successfully added to your inventory.");
            }
            catch (NumberFormatException exception) {
                this.chatSyntaxError();
            }
            return;
        }
        this.chatSyntax("holostand <x> <y> <z> <message...>");
    }
}

