/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.io;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apiguardian.api.API;
import org.junit.jupiter.api.io.CleanupMode;
import org.junit.jupiter.api.io.TempDirFactory;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.PARAMETER})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
@API(status=API.Status.STABLE, since="5.10")
public @interface TempDir {
    @API(status=API.Status.EXPERIMENTAL, since="5.10")
    public static final String DEFAULT_FACTORY_PROPERTY_NAME = "junit.jupiter.tempdir.factory.default";
    @Deprecated
    @API(status=API.Status.DEPRECATED, since="5.9")
    public static final String SCOPE_PROPERTY_NAME = "junit.jupiter.tempdir.scope";
    @API(status=API.Status.EXPERIMENTAL, since="5.9")
    public static final String DEFAULT_CLEANUP_MODE_PROPERTY_NAME = "junit.jupiter.tempdir.cleanup.mode.default";

    @API(status=API.Status.EXPERIMENTAL, since="5.10")
    public Class<? extends TempDirFactory> factory() default TempDirFactory.class;

    @API(status=API.Status.EXPERIMENTAL, since="5.9")
    public CleanupMode cleanup() default CleanupMode.DEFAULT;
}

