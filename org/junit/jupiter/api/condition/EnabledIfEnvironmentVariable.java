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
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apiguardian.api.API;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariableCondition;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariables;
import org.junit.jupiter.api.extension.ExtendWith;

@Target(value={ElementType.TYPE, ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@Repeatable(value=EnabledIfEnvironmentVariables.class)
@ExtendWith(value={EnabledIfEnvironmentVariableCondition.class})
@API(status=API.Status.STABLE, since="5.1")
public @interface EnabledIfEnvironmentVariable {
    public String named();

    public String matches();

    @API(status=API.Status.STABLE, since="5.7")
    public String disabledReason() default "";
}

