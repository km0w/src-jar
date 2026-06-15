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
import org.junit.jupiter.api.condition.DisabledForJreRangeCondition;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.extension.ExtendWith;

@Target(value={ElementType.TYPE, ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@ExtendWith(value={DisabledForJreRangeCondition.class})
@API(status=API.Status.STABLE, since="5.6")
public @interface DisabledForJreRange {
    public JRE min() default JRE.JAVA_8;

    public JRE max() default JRE.OTHER;

    @API(status=API.Status.STABLE, since="5.7")
    public String disabledReason() default "";
}

