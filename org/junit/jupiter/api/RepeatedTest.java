/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apiguardian.api.API;
import org.junit.jupiter.api.TestTemplate;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@API(status=API.Status.STABLE, since="5.0")
@TestTemplate
public @interface RepeatedTest {
    public static final String DISPLAY_NAME_PLACEHOLDER = "{displayName}";
    public static final String CURRENT_REPETITION_PLACEHOLDER = "{currentRepetition}";
    public static final String TOTAL_REPETITIONS_PLACEHOLDER = "{totalRepetitions}";
    public static final String SHORT_DISPLAY_NAME = "repetition {currentRepetition} of {totalRepetitions}";
    public static final String LONG_DISPLAY_NAME = "{displayName} :: repetition {currentRepetition} of {totalRepetitions}";

    public int value();

    public String name() default "repetition {currentRepetition} of {totalRepetitions}";

    @API(status=API.Status.EXPERIMENTAL, since="5.10")
    public int failureThreshold() default 0x7FFFFFFF;
}

