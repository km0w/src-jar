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
import org.junit.jupiter.params.provider.CsvFileArgumentsProvider;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@API(status=API.Status.STABLE, since="5.7")
@ArgumentsSource(value=CsvFileArgumentsProvider.class)
public @interface CsvFileSource {
    public String[] resources() default {};

    public String[] files() default {};

    public String encoding() default "UTF-8";

    public String lineSeparator() default "\n";

    @API(status=API.Status.STABLE, since="5.10")
    public boolean useHeadersInDisplayName() default false;

    @API(status=API.Status.STABLE, since="5.10")
    public char quoteCharacter() default 34;

    public char delimiter() default 0;

    public String delimiterString() default "";

    public int numLinesToSkip() default 0;

    public String emptyValue() default "";

    public String[] nullValues() default {};

    @API(status=API.Status.STABLE, since="5.10")
    public int maxCharsPerColumn() default 4096;

    @API(status=API.Status.STABLE, since="5.10")
    public boolean ignoreLeadingAndTrailingWhitespace() default true;
}

