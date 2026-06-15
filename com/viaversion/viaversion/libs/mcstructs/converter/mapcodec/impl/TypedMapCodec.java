/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.mcstructs.converter.mapcodec.impl;

import com.viaversion.viaversion.libs.mcstructs.converter.DataConverter;
import com.viaversion.viaversion.libs.mcstructs.converter.codec.Codec;
import com.viaversion.viaversion.libs.mcstructs.converter.mapcodec.MapCodec;
import com.viaversion.viaversion.libs.mcstructs.converter.model.Result;
import java.util.Map;
import java.util.function.Function;

public class TypedMapCodec<K, V>
implements MapCodec<V> {
    private final String typeKey;
    private final Codec<K> keyCodec;
    private final Function<V, K> typeMapper;
    private final Function<K, MapCodec<? extends V>> continuation;

    public TypedMapCodec(String typeKey, Codec<K> keyCodec, Function<V, K> typeMapper, Function<K, MapCodec<? extends V>> continuation) {
        this.typeKey = typeKey;
        this.keyCodec = keyCodec;
        this.typeMapper = typeMapper;
        this.continuation = continuation;
    }

    @Override
    public <S> Result<Map<S, S>> serialize(DataConverter<S> converter, Map<S, S> map2, V element) {
        K key = this.typeMapper.apply(element);
        if (key == null) {
            return Result.error("No key found for element: " + element);
        }
        MapCodec<V> codec = this.continuation.apply(key);
        if (codec == null) {
            return Result.error("No codec found for key '" + key + "'");
        }
        Result<Map<S, S>> result2 = codec.serialize(converter, map2, element);
        if (result2.isError()) {
            return result2.mapError();
        }
        map2 = result2.get();
        Result<S> serializedKey = this.keyCodec.serialize(converter, key);
        if (serializedKey.isError()) {
            return serializedKey.mapError();
        }
        map2.put(converter.createString(this.typeKey), serializedKey.get());
        return Result.success(map2);
    }

    @Override
    public <S> Result<V> deserialize(DataConverter<S> converter, Map<S, S> map2) {
        S rawKey = map2.get(converter.createString(this.typeKey));
        if (rawKey == null) {
            return Result.error("Input does not contain key '" + this.typeKey + "': " + map2);
        }
        Result key = this.keyCodec.deserialize(converter, rawKey);
        if (key.isError()) {
            return key.mapError();
        }
        MapCodec<V> codec = this.continuation.apply(key.get());
        if (codec == null) {
            return Result.error("No codec found for key '" + key.get() + "'");
        }
        return codec.deserialize(converter, map2);
    }
}

