/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.mcstructs.converter.model;

import com.viaversion.viaversion.libs.mcstructs.converter.model.CodecException;
import com.viaversion.viaversion.libs.mcstructs.converter.model.Result;
import java.util.Collection;

public class MergedCodecException
extends CodecException {
    private final String error;
    private final Collection<Result<?>> errors;

    public MergedCodecException(String error, Collection<Result<?>> errors) {
        this.error = error;
        this.errors = errors;
        for (Result<?> result2 : errors) {
            if (!result2.isError()) continue;
            this.addSuppressed(result2.getError());
        }
    }

    @Override
    public String getMessage() {
        StringBuilder errorMessagesBuilder = new StringBuilder(128);
        for (Result<?> result2 : this.errors) {
            if (!result2.isError()) continue;
            if (errorMessagesBuilder.length() > 0) {
                errorMessagesBuilder.append(',');
            }
            errorMessagesBuilder.append('[').append(result2.getError().getMessage()).append(']');
        }
        return this.error + ": " + errorMessagesBuilder;
    }
}

