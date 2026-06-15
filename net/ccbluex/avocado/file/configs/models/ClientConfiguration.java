/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.file.configs.models;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.render.IconUtils;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.Display;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0006\u00102\u001a\u000203R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR+\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u000bR+\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000bR+\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R+\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020&8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u0010.\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020&8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b/\u0010)\"\u0004\b0\u0010+\u00a8\u00064"}, d2={"Lnet/ccbluex/avocado/file/configs/models/ClientConfiguration;", "Lnet/ccbluex/avocado/config/Configurable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "<set-?>", "", "clientTitle", "getClientTitle", "()Z", "setClientTitle", "(Z)V", "clientTitle$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "customBackground", "getCustomBackground", "setCustomBackground", "customBackground$delegate", "particles", "getParticles", "setParticles", "particles$delegate", "stylisedAlts", "getStylisedAlts", "setStylisedAlts", "stylisedAlts$delegate", "unformattedAlts", "getUnformattedAlts", "setUnformattedAlts", "unformattedAlts$delegate", "", "altsLength", "getAltsLength", "()I", "setAltsLength", "(I)V", "altsLength$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "", "altsPrefix", "getAltsPrefix", "()Ljava/lang/String;", "setAltsPrefix", "(Ljava/lang/String;)V", "altsPrefix$delegate", "Lnet/ccbluex/avocado/config/TextValue;", "overrideLanguage", "getOverrideLanguage", "setOverrideLanguage", "overrideLanguage$delegate", "updateClientWindow", "", "Avocado"})
public final class ClientConfiguration
extends Configurable
implements MinecraftInstance {
    @NotNull
    public static final ClientConfiguration INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue clientTitle$delegate;
    @NotNull
    private static final BoolValue customBackground$delegate;
    @NotNull
    private static final BoolValue particles$delegate;
    @NotNull
    private static final BoolValue stylisedAlts$delegate;
    @NotNull
    private static final BoolValue unformattedAlts$delegate;
    @NotNull
    private static final IntValue altsLength$delegate;
    @NotNull
    private static final TextValue altsPrefix$delegate;
    @NotNull
    private static final TextValue overrideLanguage$delegate;

    private ClientConfiguration() {
        super("ClientConfiguration");
    }

    public final boolean getClientTitle() {
        return (Boolean)clientTitle$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final void setClientTitle(boolean bl) {
        clientTitle$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[0], bl);
    }

    public final boolean getCustomBackground() {
        return (Boolean)customBackground$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final void setCustomBackground(boolean bl) {
        customBackground$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[1], bl);
    }

    public final boolean getParticles() {
        return (Boolean)particles$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    public final void setParticles(boolean bl) {
        particles$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[2], bl);
    }

    public final boolean getStylisedAlts() {
        return (Boolean)stylisedAlts$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    public final void setStylisedAlts(boolean bl) {
        stylisedAlts$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[3], bl);
    }

    public final boolean getUnformattedAlts() {
        return (Boolean)unformattedAlts$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    public final void setUnformattedAlts(boolean bl) {
        unformattedAlts$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[4], bl);
    }

    public final int getAltsLength() {
        return ((Number)altsLength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    public final void setAltsLength(int n) {
        altsLength$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[5], n);
    }

    @NotNull
    public final String getAltsPrefix() {
        return (String)altsPrefix$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    public final void setAltsPrefix(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        altsPrefix$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[6], string);
    }

    @NotNull
    public final String getOverrideLanguage() {
        return (String)overrideLanguage$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    public final void setOverrideLanguage(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        overrideLanguage$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[7], string);
    }

    public final void updateClientWindow() {
        if (this.getClientTitle()) {
            Display.setTitle(Avocado.INSTANCE.getClientTitle());
            ByteBuffer[] byteBufferArray = IconUtils.INSTANCE.getFavicon();
            if (byteBufferArray != null) {
                ByteBuffer[] icons = byteBufferArray;
                boolean bl = false;
                Display.setIcon(icons);
            }
        } else {
            Display.setTitle("Minecraft 1.8.9");
            this.getMc().setWindowIcon();
        }
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "clientTitle", "getClientTitle()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "customBackground", "getCustomBackground()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "particles", "getParticles()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "stylisedAlts", "getStylisedAlts()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "unformattedAlts", "getUnformattedAlts()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "altsLength", "getAltsLength()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "altsPrefix", "getAltsPrefix()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientConfiguration.class, "overrideLanguage", "getOverrideLanguage()Ljava/lang/String;", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new ClientConfiguration();
        clientTitle$delegate = Configurable.boolean$default(INSTANCE, "ClientTitle", true, null, 4, null);
        customBackground$delegate = Configurable.boolean$default(INSTANCE, "CustomBackground", true, null, 4, null);
        particles$delegate = Configurable.boolean$default(INSTANCE, "Particles", false, null, 4, null);
        stylisedAlts$delegate = Configurable.boolean$default(INSTANCE, "StylisedAlts", true, null, 4, null);
        unformattedAlts$delegate = Configurable.boolean$default(INSTANCE, "CleanAlts", true, null, 4, null);
        altsLength$delegate = Configurable.int$default(INSTANCE, "AltsLength", 16, new IntRange(4, 20), null, null, 24, null);
        altsPrefix$delegate = Configurable.text$default(INSTANCE, "AltsPrefix", "", null, 4, null);
        overrideLanguage$delegate = Configurable.text$default(INSTANCE, "OverrideLanguage", "", null, 4, null);
    }
}

