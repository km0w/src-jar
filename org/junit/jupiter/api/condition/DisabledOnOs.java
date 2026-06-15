/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.condition;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apiguardian.api.API;
import org.junit.jupiter.api.condition.DisabledOnOsCondition;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.ExtendWith;

@Target(value={ElementType.TYPE, ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@ExtendWith(value={DisabledOnOsCondition.class})
@API(status=API.Status.STABLE, since="5.1")
public @interface DisabledOnOs {
    public OS[] value() default {};

    @API(status=API.Status.STABLE, since="5.9")
    public String[] architectures() default {};

    @API(status=API.Status.STABLE, since="5.7")
    public String disabledReason() default "";
}

