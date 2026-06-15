/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.support;

import java.lang.annotation.Annotation;
import java.util.function.Consumer;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status=API.Status.STABLE, since="5.7")
public interface AnnotationConsumer<A extends Annotation>
extends Consumer<A> {
}

