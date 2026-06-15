/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apiguardian.api.API;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTestExtension;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@API(status=API.Status.STABLE, since="5.7")
@TestTemplate
@ExtendWith(value={ParameterizedTestExtension.class})
public @interface ParameterizedTest {
    public static final String DISPLAY_NAME_PLACEHOLDER = "{displayName}";
    public static final String INDEX_PLACEHOLDER = "{index}";
    public static final String ARGUMENTS_PLACEHOLDER = "{arguments}";
    public static final String ARGUMENTS_WITH_NAMES_PLACEHOLDER = "{argumentsWithNames}";
    public static final String DEFAULT_DISPLAY_NAME = "[{index}] {argumentsWithNames}";

    public String name() default "{default_display_name}";

    @API(status=API.Status.STABLE, since="5.10")
    public boolean autoCloseArguments() default true;
}

