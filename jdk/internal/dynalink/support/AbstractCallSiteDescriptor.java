/*
 * Decompiled with CFR 0.152.
 */
package jdk.internal.dynalink.support;

import java.lang.invoke.MethodHandles;
import java.util.Objects;
import jdk.internal.dynalink.CallSiteDescriptor;

public abstract class AbstractCallSiteDescriptor
implements CallSiteDescriptor {
    @Override
    public String getName() {
        return this.appendName(new StringBuilder(this.getNameLength())).toString();
    }

    @Override
    public MethodHandles.Lookup getLookup() {
        return MethodHandles.publicLookup();
    }

    public boolean equals(Object obj) {
        return obj instanceof CallSiteDescriptor && this.equals((CallSiteDescriptor)obj);
    }

    public boolean equals(CallSiteDescriptor csd) {
        if (csd == null) {
            return false;
        }
        if (csd == this) {
            return true;
        }
        int ntc = this.getNameTokenCount();
        if (ntc != csd.getNameTokenCount()) {
            return false;
        }
        int i2 = ntc;
        while (i2-- > 0) {
            if (Objects.equals(this.getNameToken(i2), csd.getNameToken(i2))) continue;
            return false;
        }
        if (!this.getMethodType().equals((Object)csd.getMethodType())) {
            return false;
        }
        return AbstractCallSiteDescriptor.lookupsEqual(this.getLookup(), csd.getLookup());
    }

    public int hashCode() {
        MethodHandles.Lookup lookup = this.getLookup();
        int h = lookup.lookupClass().hashCode() + 31 * lookup.lookupModes();
        int c2 = this.getNameTokenCount();
        for (int i2 = 0; i2 < c2; ++i2) {
            h = h * 31 + this.getNameToken(i2).hashCode();
        }
        return h * 31 + this.getMethodType().hashCode();
    }

    public String toString() {
        String mt = this.getMethodType().toString();
        String l = this.getLookup().toString();
        StringBuilder b2 = new StringBuilder(l.length() + 1 + mt.length() + this.getNameLength());
        return this.appendName(b2).append(mt).append("@").append(l).toString();
    }

    private int getNameLength() {
        int c2 = this.getNameTokenCount();
        int l = 0;
        for (int i2 = 0; i2 < c2; ++i2) {
            l += this.getNameToken(i2).length();
        }
        return l + c2 - 1;
    }

    private StringBuilder appendName(StringBuilder b2) {
        b2.append(this.getNameToken(0));
        int c2 = this.getNameTokenCount();
        for (int i2 = 1; i2 < c2; ++i2) {
            b2.append(':').append(this.getNameToken(i2));
        }
        return b2;
    }

    private static boolean lookupsEqual(MethodHandles.Lookup l1, MethodHandles.Lookup l2) {
        if (l1 == l2) {
            return true;
        }
        if (l1.lookupClass() != l2.lookupClass()) {
            return false;
        }
        return l1.lookupModes() == l2.lookupModes();
    }
}

