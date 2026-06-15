/*
 * Decompiled with CFR 0.152.
 */
package jdk.internal.dynalink.support;

import java.lang.invoke.MethodType;
import jdk.internal.dynalink.CallSiteDescriptor;
import jdk.internal.dynalink.support.AbstractCallSiteDescriptor;
import jdk.internal.dynalink.support.CallSiteDescriptorFactory;

class DefaultCallSiteDescriptor
extends AbstractCallSiteDescriptor {
    private final String[] tokenizedName;
    private final MethodType methodType;

    DefaultCallSiteDescriptor(String[] tokenizedName, MethodType methodType) {
        this.tokenizedName = tokenizedName;
        this.methodType = methodType;
    }

    @Override
    public int getNameTokenCount() {
        return this.tokenizedName.length;
    }

    @Override
    public String getNameToken(int i2) {
        try {
            return this.tokenizedName[i2];
        }
        catch (ArrayIndexOutOfBoundsException e2) {
            throw new IllegalArgumentException(e2.getMessage());
        }
    }

    String[] getTokenizedName() {
        return this.tokenizedName;
    }

    @Override
    public MethodType getMethodType() {
        return this.methodType;
    }

    @Override
    public CallSiteDescriptor changeMethodType(MethodType newMethodType) {
        return CallSiteDescriptorFactory.getCanonicalPublicDescriptor(new DefaultCallSiteDescriptor(this.tokenizedName, newMethodType));
    }
}

