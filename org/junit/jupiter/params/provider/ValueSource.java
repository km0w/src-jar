/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.provider;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apiguardian.api.API;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.ValueArgumentsProvider;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@API(status=API.Status.STABLE, since="5.7")
@ArgumentsSource(value=ValueArgumentsProvider.class)
public @interface ValueSource {
    public short[] shorts() default {};

    public byte[] bytes() default {};

    public int[] ints() default {};

    public long[] longs() default {};

    public float[] floats() default {};

    public double[] doubles() default {};

    public char[] chars() default {};

    public boolean[] booleans() default {};

    public String[] strings() default {};

    public Class<?>[] classes() default {};
}

