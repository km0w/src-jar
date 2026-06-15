/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine;

import java.util.Optional;
import java.util.function.Supplier;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ToStringBuilder;

@API(status=API.Status.STABLE, since="1.0")
public class FilterResult {
    private final boolean included;
    private final Optional<String> reason;

    public static FilterResult included(String reason) {
        return new FilterResult(true, reason);
    }

    public static FilterResult excluded(String reason) {
        return new FilterResult(false, reason);
    }

    public static FilterResult includedIf(boolean included) {
        return FilterResult.includedIf(included, () -> null, () -> null);
    }

    public static FilterResult includedIf(boolean included, Supplier<String> inclusionReasonSupplier, Supplier<String> exclusionReasonSupplier) {
        return included ? FilterResult.included(inclusionReasonSupplier.get()) : FilterResult.excluded(exclusionReasonSupplier.get());
    }

    private FilterResult(boolean included, String reason) {
        this.included = included;
        this.reason = Optional.ofNullable(reason);
    }

    public boolean included() {
        return this.included;
    }

    public boolean excluded() {
        return !this.included();
    }

    public Optional<String> getReason() {
        return this.reason;
    }

    public String toString() {
        return new ToStringBuilder(this).append("included", this.included).append("reason", this.reason.orElse("<unknown>")).toString();
    }
}

