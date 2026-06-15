/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.platform;

import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={1.class})
public interface ViaPlatformLoader {
    public static final ViaPlatformLoader NOOP = new ViaPlatformLoader(){

        @Override
        public void load() {
        }

        @Override
        public void unload() {
        }
    };

    public void load();

    public void unload();
}

