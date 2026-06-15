/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.descriptor;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiPredicate;
import org.apiguardian.api.API;
import org.junit.platform.engine.UniqueId;

@API(status=API.Status.INTERNAL, since="5.1")
public class DynamicDescendantFilter
implements BiPredicate<UniqueId, Integer> {
    private final Set<UniqueId> allowedUniqueIds = new HashSet<UniqueId>();
    private final Set<Integer> allowedIndices = new HashSet<Integer>();
    private Mode mode = Mode.EXPLICIT;

    public void allowUniqueIdPrefix(UniqueId uniqueId) {
        if (this.mode == Mode.EXPLICIT) {
            this.allowedUniqueIds.add(uniqueId);
        }
    }

    public void allowIndex(Set<Integer> indices) {
        if (this.mode == Mode.EXPLICIT) {
            this.allowedIndices.addAll(indices);
        }
    }

    public void allowAll() {
        this.mode = Mode.ALLOW_ALL;
        this.allowedUniqueIds.clear();
        this.allowedIndices.clear();
    }

    @Override
    public boolean test(UniqueId uniqueId, Integer index) {
        return this.isEverythingAllowed() || this.isUniqueIdAllowed(uniqueId) || this.allowedIndices.contains(index);
    }

    private boolean isEverythingAllowed() {
        return this.allowedUniqueIds.isEmpty() && this.allowedIndices.isEmpty();
    }

    private boolean isUniqueIdAllowed(UniqueId uniqueId) {
        return this.allowedUniqueIds.stream().anyMatch(allowedUniqueId -> this.isPrefixOrViceVersa(uniqueId, (UniqueId)allowedUniqueId));
    }

    private boolean isPrefixOrViceVersa(UniqueId currentUniqueId, UniqueId allowedUniqueId) {
        return allowedUniqueId.hasPrefix(currentUniqueId) || currentUniqueId.hasPrefix(allowedUniqueId);
    }

    public DynamicDescendantFilter withoutIndexFiltering() {
        return new WithoutIndexFiltering();
    }

    private static enum Mode {
        EXPLICIT,
        ALLOW_ALL;

    }

    private class WithoutIndexFiltering
    extends DynamicDescendantFilter {
        private WithoutIndexFiltering() {
        }

        @Override
        public boolean test(UniqueId uniqueId, Integer index) {
            return DynamicDescendantFilter.this.isEverythingAllowed() || DynamicDescendantFilter.this.isUniqueIdAllowed(uniqueId);
        }

        @Override
        public DynamicDescendantFilter withoutIndexFiltering() {
            return this;
        }
    }
}

