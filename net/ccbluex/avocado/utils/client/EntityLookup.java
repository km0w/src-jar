/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004BC\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\f0\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0086\u0002J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\fJ\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\fJ\b\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\f0\u000bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/utils/client/EntityLookup;", "T", "Lnet/minecraft/entity/Entity;", "Lnet/ccbluex/avocado/event/Listenable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "owner", "entityClass", "Ljava/lang/Class;", "updateCycle", "", "predicates", "", "Ljava/util/function/Predicate;", "<init>", "(Lnet/ccbluex/avocado/event/Listenable;Ljava/lang/Class;I[Ljava/util/function/Predicate;)V", "[Ljava/util/function/Predicate;", "ticks", "entities", "", "clear", "", "getValue", "thisRef", "", "property", "Lkotlin/reflect/KProperty;", "onUpdate", "Lkotlin/Unit;", "filter", "predicate", "filterNot", "parent", "getParent", "()Lnet/ccbluex/avocado/event/Listenable;", "handleEvents", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nEntityLookup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookup\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,72:1\n22#2,7:73\n774#3:80\n865#3:81\n866#3:84\n12371#4,2:82\n*S KotlinDebug\n*F\n+ 1 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookup\n*L\n30#1:73,7\n39#1:80\n39#1:81\n39#1:84\n41#1:82,2\n*E\n"})
public final class EntityLookup<T extends Entity>
implements Listenable,
MinecraftInstance {
    @NotNull
    private final Listenable owner;
    @NotNull
    private final Class<? super T> entityClass;
    private final int updateCycle;
    @NotNull
    private Predicate<? super T>[] predicates;
    private int ticks;
    @NotNull
    private Collection<? extends T> entities;
    @NotNull
    private final Unit onUpdate;
    @NotNull
    private final Listenable parent;

    /*
     * WARNING - void declaration
     */
    public EntityLookup(@NotNull Listenable owner, @NotNull Class<? super T> entityClass, int updateCycle, @NotNull Predicate<? super T>[] predicates) {
        void $this$handler_u24default$iv;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        this.owner = owner;
        this.entityClass = entityClass;
        this.updateCycle = updateCycle;
        this.predicates = predicates;
        this.entities = CollectionsKt.emptyList();
        Listenable listenable = this;
        Function1<UpdateEvent, Unit> action$iv = arg_0 -> EntityLookup.onUpdate$lambda$2(this, arg_0);
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        this.onUpdate = Unit.INSTANCE;
        this.parent = this.owner;
    }

    public /* synthetic */ EntityLookup(Listenable listenable, Class clazz, int n, Predicate[] predicateArray, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            clazz = Entity.class;
        }
        if ((n2 & 4) != 0) {
            n = 1;
        }
        if ((n2 & 8) != 0) {
            predicateArray = new Predicate[]{};
        }
        this(listenable, clazz, n, predicateArray);
    }

    private final void clear() {
        if (!this.entities.isEmpty()) {
            this.entities = CollectionsKt.emptyList();
        }
        this.ticks = 0;
    }

    @NotNull
    public final Collection<T> getValue(@Nullable Object thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.entities;
    }

    @NotNull
    public final EntityLookup<T> filter(@NotNull Predicate<? super T> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.predicates = ArraysKt.plus(this.predicates, predicate);
        return this;
    }

    @NotNull
    public final EntityLookup<T> filterNot(@NotNull Predicate<? super T> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.predicates = ArraysKt.plus(this.predicates, predicate.negate());
        return this;
    }

    @Override
    @NotNull
    public Listenable getParent() {
        return this.parent;
    }

    @Override
    public boolean handleEvents() {
        boolean bl;
        boolean it = bl = this.owner.handleEvents();
        boolean bl2 = false;
        if (!it) {
            this.clear();
        }
        return bl;
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onUpdate$lambda$2(EntityLookup this$0, UpdateEvent it) {
        block8: {
            block7: {
                Intrinsics.checkNotNullParameter(it, "it");
                var2_2 = this$0.ticks;
                this$0.ticks = var2_2 + 1;
                this$0.ticks %= this$0.updateCycle;
                if (this$0.ticks != 0) {
                    return Unit.INSTANCE;
                }
                v0 = this$0;
                var4_3 = this$0.getMc().theWorld;
                if (var4_3 == null || (var5_4 = var4_3.loadedEntityList) == null) break block7;
                var6_5 = var5_4;
                var22_6 = v0;
                $i$f$filter = false;
                var8_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    block6: {
                        entity = (Entity)element$iv$iv;
                        $i$a$-filter-EntityLookup$onUpdate$1$1 = false;
                        if (!this$0.entityClass.isAssignableFrom(entity.getClass())) ** GOTO lbl-1000
                        $this$all$iv = this$0.predicates;
                        $i$f$all = false;
                        var18_18 = $this$all$iv.length;
                        for (var17_17 = 0; var17_17 < var18_18; ++var17_17) {
                            it = element$iv = $this$all$iv[var17_17];
                            $i$a$-all-EntityLookup$onUpdate$1$1$1 = false;
                            Intrinsics.checkNotNull(entity, "null cannot be cast to non-null type T of net.ccbluex.avocado.utils.client.EntityLookup");
                            if (it.test(entity)) continue;
                            v1 = false;
                            break block6;
                        }
                        v1 = true;
                    }
                    if (v1) {
                        v2 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v2 = false;
                    }
                    if (!v2) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                v3 = (List)destination$iv$iv;
                v0 = var22_6;
                break block8;
            }
            v3 = var3_22 = null;
        }
        if ((v4 = var3_22 instanceof Collection != false ? (Collection)var3_22 : null) == null) {
            v4 = CollectionsKt.emptyList();
        }
        v0.entities = v4;
        return Unit.INSTANCE;
    }
}

