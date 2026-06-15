/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.aggregator;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;
import org.junit.jupiter.params.aggregator.ArgumentsAggregationException;

@API(status=API.Status.STABLE, since="5.7")
public interface ArgumentsAggregator {
    public Object aggregateArguments(ArgumentsAccessor var1, ParameterContext var2) throws ArgumentsAggregationException;
}

