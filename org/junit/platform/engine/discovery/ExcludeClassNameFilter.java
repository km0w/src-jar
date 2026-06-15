/*
 * Decompiled with CFR 0.152.
 */
package org.junit.platform.engine.discovery;

import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.junit.platform.engine.FilterResult;
import org.junit.platform.engine.discovery.AbstractClassNameFilter;

class ExcludeClassNameFilter
extends AbstractClassNameFilter {
    ExcludeClassNameFilter(String ... patterns) {
        super(patterns);
    }

    @Override
    public FilterResult apply(String className) {
        return this.findMatchingPattern(className).map(pattern -> FilterResult.excluded(this.formatExclusionReason(className, (Pattern)pattern))).orElseGet(() -> FilterResult.included(this.formatInclusionReason(className)));
    }

    private String formatInclusionReason(String className) {
        return String.format("Class name [%s] does not match any excluded pattern: %s", className, this.patternDescription);
    }

    private String formatExclusionReason(String className, Pattern pattern) {
        return String.format("Class name [%s] matches excluded pattern: '%s'", className, pattern);
    }

    @Override
    public Predicate<String> toPredicate() {
        return className -> !this.findMatchingPattern((String)className).isPresent();
    }

    public String toString() {
        return String.format("%s that excludes class names that match one of the following regular expressions: %s", this.getClass().getSimpleName(), this.patternDescription);
    }
}

