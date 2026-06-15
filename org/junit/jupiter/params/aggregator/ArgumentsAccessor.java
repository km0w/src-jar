/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.aggregator;

import java.util.List;
import org.apiguardian.api.API;
import org.junit.jupiter.params.aggregator.ArgumentAccessException;

@API(status=API.Status.STABLE, since="5.7")
public interface ArgumentsAccessor {
    public Object get(int var1) throws ArgumentAccessException;

    public <T> T get(int var1, Class<T> var2) throws ArgumentAccessException;

    public Character getCharacter(int var1) throws ArgumentAccessException;

    public Boolean getBoolean(int var1) throws ArgumentAccessException;

    public Byte getByte(int var1) throws ArgumentAccessException;

    public Short getShort(int var1) throws ArgumentAccessException;

    public Integer getInteger(int var1) throws ArgumentAccessException;

    public Long getLong(int var1) throws ArgumentAccessException;

    public Float getFloat(int var1) throws ArgumentAccessException;

    public Double getDouble(int var1) throws ArgumentAccessException;

    public String getString(int var1) throws ArgumentAccessException;

    public int size();

    public Object[] toArray();

    public List<Object> toList();

    public int getInvocationIndex();
}

