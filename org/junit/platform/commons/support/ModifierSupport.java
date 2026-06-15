/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.support;

import java.lang.reflect.Member;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ReflectionUtils;

@API(status=API.Status.MAINTAINED, since="1.4")
public final class ModifierSupport {
    private ModifierSupport() {
    }

    public static boolean isPublic(Class<?> clazz) {
        return ReflectionUtils.isPublic(clazz);
    }

    public static boolean isPublic(Member member) {
        return ReflectionUtils.isPublic(member);
    }

    public static boolean isPrivate(Class<?> clazz) {
        return ReflectionUtils.isPrivate(clazz);
    }

    public static boolean isPrivate(Member member) {
        return ReflectionUtils.isPrivate(member);
    }

    public static boolean isNotPrivate(Class<?> clazz) {
        return ReflectionUtils.isNotPrivate(clazz);
    }

    public static boolean isNotPrivate(Member member) {
        return ReflectionUtils.isNotPrivate(member);
    }

    public static boolean isAbstract(Class<?> clazz) {
        return ReflectionUtils.isAbstract(clazz);
    }

    public static boolean isAbstract(Member member) {
        return ReflectionUtils.isAbstract(member);
    }

    public static boolean isStatic(Class<?> clazz) {
        return ReflectionUtils.isStatic(clazz);
    }

    public static boolean isStatic(Member member) {
        return ReflectionUtils.isStatic(member);
    }

    public static boolean isNotStatic(Class<?> clazz) {
        return ReflectionUtils.isNotStatic(clazz);
    }

    public static boolean isNotStatic(Member member) {
        return ReflectionUtils.isNotStatic(member);
    }

    @API(status=API.Status.MAINTAINED, since="1.5")
    public static boolean isFinal(Class<?> clazz) {
        return ReflectionUtils.isFinal(clazz);
    }

    @API(status=API.Status.MAINTAINED, since="1.5")
    public static boolean isNotFinal(Class<?> clazz) {
        return ReflectionUtils.isNotFinal(clazz);
    }

    @API(status=API.Status.MAINTAINED, since="1.5")
    public static boolean isFinal(Member member) {
        return ReflectionUtils.isFinal(member);
    }

    @API(status=API.Status.MAINTAINED, since="1.5")
    public static boolean isNotFinal(Member member) {
        return ReflectionUtils.isNotFinal(member);
    }
}

