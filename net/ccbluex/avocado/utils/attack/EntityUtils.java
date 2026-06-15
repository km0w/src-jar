/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.attack;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.features.module.modules.combat.NoFriends;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.misc.Teams;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\tJ\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u000bR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/utils/attack/EntityUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "healthSubstrings", "", "", "[Ljava/lang/String;", "isSelected", "", "entity", "Lnet/minecraft/entity/Entity;", "canAttackCheck", "isLookingOnEntities", "", "maxAngleDifference", "", "getHealth", "", "Lnet/minecraft/entity/EntityLivingBase;", "fromScoreboard", "absorption", "colorFromDisplayName", "Ljava/awt/Color;", "Targets", "Avocado"})
public final class EntityUtils
implements MinecraftInstance {
    @NotNull
    public static final EntityUtils INSTANCE = new EntityUtils();
    @NotNull
    private static final String[] healthSubstrings;

    private EntityUtils() {
    }

    public final boolean isSelected(@Nullable Entity entity, boolean canAttackCheck) {
        if (entity instanceof EntityLivingBase && (Targets.INSTANCE.getDead() || ((EntityLivingBase)entity).isEntityAlive()) && !Intrinsics.areEqual(entity, this.getMc().thePlayer) && (Targets.INSTANCE.getInvisible() || !((EntityLivingBase)entity).isInvisible())) {
            if (Targets.INSTANCE.getPlayer() && entity instanceof EntityPlayer) {
                if (canAttackCheck) {
                    if (AntiBot.INSTANCE.isBot((EntityLivingBase)entity)) {
                        return false;
                    }
                    if (PlayerExtensionKt.isClientFriend((EntityPlayer)entity) && !NoFriends.INSTANCE.handleEvents()) {
                        return false;
                    }
                    if (((EntityPlayer)entity).isSpectator()) {
                        return false;
                    }
                    return !Teams.INSTANCE.handleEvents() || !Teams.INSTANCE.isInYourTeam((EntityLivingBase)entity);
                }
                return true;
            }
            return Targets.INSTANCE.getMob() && PlayerExtensionKt.isMob(entity) || Targets.INSTANCE.getAnimal() && PlayerExtensionKt.isAnimal(entity);
        }
        return false;
    }

    public final boolean isLookingOnEntities(@NotNull Object entity, double maxAngleDifference) {
        Vec3 vec3;
        Intrinsics.checkNotNullParameter(entity, "entity");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Intrinsics.areEqual(entity, player)) {
            return true;
        }
        float playerYaw = player.rotationYawHead;
        float playerPitch = player.rotationPitch;
        double maxAngleDifferenceRadians = Math.toRadians(maxAngleDifference);
        Vec3 lookVec = new Vec3(-Math.sin(MathExtensionsKt.toRadiansD(playerYaw)), -Math.sin(MathExtensionsKt.toRadiansD(playerPitch)), Math.cos(MathExtensionsKt.toRadiansD(playerYaw))).normalize();
        Vec3 playerPos = player.getPositionVector().addVector(0.0, player.getEyeHeight(), 0.0);
        Object object = entity;
        if (object instanceof Entity) {
            vec3 = ((Entity)entity).getPositionVector().addVector(0.0, ((Entity)entity).getEyeHeight(), 0.0);
        } else if (object instanceof TileEntity) {
            vec3 = new Vec3(((TileEntity)entity).getPos().getX(), ((TileEntity)entity).getPos().getY(), ((TileEntity)entity).getPos().getZ());
        } else {
            return false;
        }
        Vec3 entityPos = vec3;
        Vec3 directionToEntity = entityPos.subtract(playerPos).normalize();
        double dotProductThreshold = lookVec.dotProduct(directionToEntity);
        return dotProductThreshold > Math.cos(maxAngleDifferenceRadians);
    }

    public final float getHealth(@NotNull EntityLivingBase entity, boolean fromScoreboard, boolean absorption) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (fromScoreboard && entity instanceof EntityPlayer) {
            int scoreboardHealth;
            EntityUtils $this$getHealth_u24lambda_u240 = this;
            boolean bl = false;
            Scoreboard scoreboard = ((EntityPlayer)entity).getWorldScoreboard();
            Score objective = scoreboard.getValueFromObjective(((EntityPlayer)entity).getName(), scoreboard.getObjectiveInDisplaySlot(2));
            ScoreObjective scoreObjective = objective.getObjective();
            if (StringUtils.INSTANCE.contains(scoreObjective != null ? scoreObjective.getDisplayName() : null, healthSubstrings) && (scoreboardHealth = objective.getScorePoints()) > 0) {
                return scoreboardHealth;
            }
        }
        float health = entity.getHealth();
        if (absorption) {
            health += entity.getAbsorptionAmount();
        }
        return health >= 0.0f ? health : 20.0f;
    }

    public static /* synthetic */ float getHealth$default(EntityUtils entityUtils, EntityLivingBase entityLivingBase, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            bl2 = true;
        }
        return entityUtils.getHealth(entityLivingBase, bl, bl2);
    }

    @Nullable
    public final Color colorFromDisplayName(@NotNull Entity $this$colorFromDisplayName) {
        Intrinsics.checkNotNullParameter($this$colorFromDisplayName, "<this>");
        IChatComponent iChatComponent = $this$colorFromDisplayName.getDisplayName();
        if (iChatComponent == null) {
            return null;
        }
        String string = iChatComponent.getFormattedText();
        Intrinsics.checkNotNullExpressionValue(string, "getFormattedText(...)");
        char[] cArray = string.toCharArray();
        Intrinsics.checkNotNullExpressionValue(cArray, "toCharArray(...)");
        char[] chars = cArray;
        int color = Integer.MAX_VALUE;
        int n = ArraysKt.getLastIndex(chars);
        for (int i2 = 0; i2 < n; ++i2) {
            int index;
            if (chars[i2] != '\u00a7' || (index = GameFontRenderer.Companion.getColorIndex(chars[i2 + 1])) < 0 || index > 15) continue;
            color = ColorUtils.INSTANCE.getHexColors()[index];
            break;
        }
        return new Color(color);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    static {
        String[] stringArray = new String[]{"hp", "health", "\u2764", "lives"};
        healthSubstrings = stringArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR+\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR+\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\n\u00a8\u0006\u001d"}, d2={"Lnet/ccbluex/avocado/utils/attack/EntityUtils$Targets;", "Lnet/ccbluex/avocado/config/Configurable;", "<init>", "()V", "<set-?>", "", "player", "getPlayer", "()Z", "setPlayer", "(Z)V", "player$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "mob", "getMob", "setMob", "mob$delegate", "animal", "getAnimal", "setAnimal", "animal$delegate", "invisible", "getInvisible", "setInvisible", "invisible$delegate", "dead", "getDead", "setDead", "dead$delegate", "Avocado"})
    public static final class Targets
    extends Configurable {
        @NotNull
        public static final Targets INSTANCE;
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private static final BoolValue player$delegate;
        @NotNull
        private static final BoolValue mob$delegate;
        @NotNull
        private static final BoolValue animal$delegate;
        @NotNull
        private static final BoolValue invisible$delegate;
        @NotNull
        private static final BoolValue dead$delegate;

        private Targets() {
            super("Targets");
        }

        public final boolean getPlayer() {
            return (Boolean)player$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
        }

        public final void setPlayer(boolean bl) {
            player$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[0], bl);
        }

        public final boolean getMob() {
            return (Boolean)mob$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
        }

        public final void setMob(boolean bl) {
            mob$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[1], bl);
        }

        public final boolean getAnimal() {
            return (Boolean)animal$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
        }

        public final void setAnimal(boolean bl) {
            animal$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[2], bl);
        }

        public final boolean getInvisible() {
            return (Boolean)invisible$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
        }

        public final void setInvisible(boolean bl) {
            invisible$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[3], bl);
        }

        public final boolean getDead() {
            return (Boolean)dead$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
        }

        public final void setDead(boolean bl) {
            dead$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[4], bl);
        }

        static {
            KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(Targets.class, "player", "getPlayer()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Targets.class, "mob", "getMob()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Targets.class, "animal", "getAnimal()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Targets.class, "invisible", "getInvisible()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Targets.class, "dead", "getDead()Z", 0))};
            $$delegatedProperties = kPropertyArray;
            INSTANCE = new Targets();
            player$delegate = Configurable.boolean$default(INSTANCE, "Player", true, null, 4, null);
            mob$delegate = Configurable.boolean$default(INSTANCE, "Mob", true, null, 4, null);
            animal$delegate = Configurable.boolean$default(INSTANCE, "Animal", false, null, 4, null);
            invisible$delegate = Configurable.boolean$default(INSTANCE, "Invisible", false, null, 4, null);
            dead$delegate = Configurable.boolean$default(INSTANCE, "Dead", false, null, 4, null);
        }
    }
}

