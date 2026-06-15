/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package com.viaversion.viaversion.libs.mcstructs.converter.impl.v1_20_3;

import com.viaversion.viaversion.libs.mcstructs.converter.DataConverter;
import com.viaversion.viaversion.libs.mcstructs.converter.model.Result;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public class JavaConverter_v1_20_3
implements DataConverter<Object> {
    public static final JavaConverter_v1_20_3 INSTANCE = new JavaConverter_v1_20_3();

    @Override
    public <N> N convertTo(DataConverter<N> converter, @Nullable Object element) {
        if (element == null) {
            return converter.empty();
        }
        if (element instanceof Boolean) {
            return converter.createBoolean((Boolean)element);
        }
        if (element instanceof Byte) {
            return converter.createByte((Byte)element);
        }
        if (element instanceof Short) {
            return converter.createShort((Short)element);
        }
        if (element instanceof Integer) {
            return converter.createInt((Integer)element);
        }
        if (element instanceof Long) {
            return converter.createLong((Long)element);
        }
        if (element instanceof Float) {
            return converter.createFloat(((Float)element).floatValue());
        }
        if (element instanceof Double) {
            return converter.createDouble((Double)element);
        }
        if (element instanceof Number) {
            return converter.createNumber((Number)element);
        }
        if (element instanceof String) {
            return converter.createString((String)element);
        }
        if (element instanceof byte[]) {
            return converter.createByteArray((byte[])element);
        }
        if (element instanceof int[]) {
            return converter.createIntArray((int[])element);
        }
        if (element instanceof long[]) {
            return converter.createLongArray((long[])element);
        }
        if (element instanceof List) {
            return this.convertList(converter, element);
        }
        if (element instanceof Map) {
            return this.convertMap(converter, element);
        }
        throw new IllegalArgumentException("Unknown element type: " + element.getClass().getName());
    }

    @Override
    public Object createBoolean(boolean value) {
        return value;
    }

    @Override
    public Result<Boolean> asBoolean(Object element) {
        if (element instanceof Boolean) {
            return Result.success((Boolean)element);
        }
        return Result.unexpected(element, Boolean.class);
    }

    @Override
    public Object createNumber(Number number) {
        return number;
    }

    @Override
    public Result<Number> asNumber(Object element) {
        if (element instanceof Number) {
            return Result.success((Number)element);
        }
        return Result.unexpected(element, Number.class);
    }

    @Override
    public Object createString(String value) {
        return value;
    }

    @Override
    public Result<String> asString(Object element) {
        if (element instanceof String) {
            return Result.success((String)element);
        }
        return Result.unexpected(element, String.class);
    }

    @Override
    public Result<Object> mergeList(@Nullable Object list, List<Object> values2) {
        if (list == null) {
            return Result.success(values2);
        }
        if (!(list instanceof List)) {
            return Result.unexpected(list, List.class);
        }
        List input = (List)list;
        if (input.isEmpty()) {
            return Result.success(values2);
        }
        ArrayList<Object> result2 = new ArrayList<Object>();
        result2.addAll(input);
        result2.addAll(values2);
        return Result.success(result2);
    }

    @Override
    public Result<List<Object>> asList(Object element) {
        if (element instanceof List) {
            return Result.success((List)element);
        }
        return Result.unexpected(element, List.class);
    }

    @Override
    public Object createUnsafeMap(Map<Object, Object> values2) {
        return values2;
    }

    @Override
    public Result<Object> mergeMap(@Nullable Object map2, Map<Object, Object> values2) {
        if (map2 == null) {
            return Result.success(values2);
        }
        if (!(map2 instanceof Map)) {
            return Result.unexpected(map2, Map.class);
        }
        Map input = (Map)map2;
        if (input.isEmpty()) {
            return Result.success(values2);
        }
        HashMap<Object, Object> result2 = new HashMap<Object, Object>();
        result2.putAll(input);
        result2.putAll(values2);
        return Result.success(result2);
    }

    @Override
    public Result<Map<Object, Object>> asMap(Object element) {
        if (element instanceof Map) {
            return Result.success((Map)element);
        }
        return Result.unexpected(element, Map.class);
    }

    @Override
    public Result<Map<String, Object>> asStringTypeMap(Object element) {
        if (!(element instanceof Map)) {
            return Result.unexpected(element, Map.class);
        }
        Map input = (Map)element;
        HashMap result2 = new HashMap();
        for (Map.Entry entry : input.entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                return Result.unexpected(entry.getKey(), String.class);
            }
            result2.put((String)entry.getKey(), entry.getValue());
        }
        return Result.success(result2);
    }

    @Override
    public Object createByteArray(byte[] value) {
        return value;
    }

    @Override
    public Result<byte[]> asByteArray(Object element) {
        if (element instanceof byte[]) {
            return Result.success((byte[])element);
        }
        return Result.unexpected(element, byte[].class);
    }

    @Override
    public Object createIntArray(int[] value) {
        return value;
    }

    @Override
    public Result<int[]> asIntArray(Object element) {
        if (element instanceof int[]) {
            return Result.success((int[])element);
        }
        return Result.unexpected(element, int[].class);
    }

    @Override
    public Object createLongArray(long[] value) {
        return value;
    }

    @Override
    public Result<long[]> asLongArray(Object element) {
        if (element instanceof long[]) {
            return Result.success((long[])element);
        }
        return Result.unexpected(element, long[].class);
    }
}

