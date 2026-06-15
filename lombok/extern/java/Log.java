/*
 * Decompiled with CFR 0.152.
 */
package lombok.extern.java;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import lombok.AccessLevel;

@Retention(value=RetentionPolicy.SOURCE)
@Target(value={ElementType.TYPE})
public @interface Log {
    public AccessLevel access() default AccessLevel.PRIVATE;

    public String topic() default "";
}

