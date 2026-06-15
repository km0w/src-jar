/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.configuration;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="enabled", type=boolean.class), @RecordComponents.Value(name="maxRate", type=int.class), @RecordComponents.Value(name="maxRateKickMessage", type=String.class), @RecordComponents.Value(name="warningRate", type=int.class), @RecordComponents.Value(name="maxWarnings", type=int.class), @RecordComponents.Value(name="trackingPeriodNanos", type=long.class), @RecordComponents.Value(name="warningKickMessage", type=String.class), @RecordComponents.Value(name="ratePlaceholder", type=String.class)})
public final class RateLimitConfig
extends J_L_Record {
    private final boolean enabled;
    private final int maxRate;
    private final String maxRateKickMessage;
    private final int warningRate;
    private final int maxWarnings;
    private final long trackingPeriodNanos;
    private final String warningKickMessage;
    private final String ratePlaceholder;

    public RateLimitConfig(boolean enabled, int maxRate, String maxRateKickMessage, int warningRate, int maxWarnings, long trackingPeriodNanos, String warningKickMessage, String ratePlaceholder) {
        this.enabled = enabled;
        this.maxRate = maxRate;
        this.maxRateKickMessage = maxRateKickMessage;
        this.warningRate = warningRate;
        this.maxWarnings = maxWarnings;
        this.trackingPeriodNanos = trackingPeriodNanos;
        this.warningKickMessage = warningKickMessage;
        this.ratePlaceholder = ratePlaceholder;
    }

    @Override
    public final String toString() {
        return RateLimitConfig.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return RateLimitConfig.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return RateLimitConfig.jvmdowngrader$equals$equals(this, o);
    }

    public boolean enabled() {
        return this.enabled;
    }

    public int maxRate() {
        return this.maxRate;
    }

    public String maxRateKickMessage() {
        return this.maxRateKickMessage;
    }

    public int warningRate() {
        return this.warningRate;
    }

    public int maxWarnings() {
        return this.maxWarnings;
    }

    public long trackingPeriodNanos() {
        return this.trackingPeriodNanos;
    }

    public String warningKickMessage() {
        return this.warningKickMessage;
    }

    public String ratePlaceholder() {
        return this.ratePlaceholder;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(RateLimitConfig rateLimitConfig) {
        RateLimitConfig rateLimitConfig2 = rateLimitConfig;
        return "RateLimitConfig[" + "enabled=" + rateLimitConfig.enabled + ", " + "maxRate=" + rateLimitConfig.maxRate + ", " + "maxRateKickMessage=" + rateLimitConfig.maxRateKickMessage + ", " + "warningRate=" + rateLimitConfig.warningRate + ", " + "maxWarnings=" + rateLimitConfig.maxWarnings + ", " + "trackingPeriodNanos=" + rateLimitConfig.trackingPeriodNanos + ", " + "warningKickMessage=" + rateLimitConfig.warningKickMessage + ", " + "ratePlaceholder=" + rateLimitConfig.ratePlaceholder + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(RateLimitConfig rateLimitConfig) {
        Object[] objectArray = new Object[]{rateLimitConfig.enabled, rateLimitConfig.maxRate, rateLimitConfig.maxRateKickMessage, rateLimitConfig.warningRate, rateLimitConfig.maxWarnings, rateLimitConfig.trackingPeriodNanos, rateLimitConfig.warningKickMessage, rateLimitConfig.ratePlaceholder};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(RateLimitConfig rateLimitConfig, Object object) {
        if (rateLimitConfig == object) {
            return true;
        }
        if (object != null && object instanceof RateLimitConfig) {
            RateLimitConfig rateLimitConfig2 = (RateLimitConfig)object;
            if (rateLimitConfig.enabled == rateLimitConfig2.enabled && rateLimitConfig.maxRate == rateLimitConfig2.maxRate && Objects.equals(rateLimitConfig.maxRateKickMessage, rateLimitConfig2.maxRateKickMessage) && rateLimitConfig.warningRate == rateLimitConfig2.warningRate && rateLimitConfig.maxWarnings == rateLimitConfig2.maxWarnings && rateLimitConfig.trackingPeriodNanos == rateLimitConfig2.trackingPeriodNanos && Objects.equals(rateLimitConfig.warningKickMessage, rateLimitConfig2.warningKickMessage) && Objects.equals(rateLimitConfig.ratePlaceholder, rateLimitConfig2.ratePlaceholder)) {
                return true;
            }
        }
        return false;
    }
}

