/*
 * Decompiled with CFR 0.152.
 */
package net.java.games.input;

final class RawKeyboardEvent {
    private long millis;
    private int make_code;
    private int flags;
    private int vkey;
    private int message;
    private long extra_information;

    RawKeyboardEvent() {
    }

    public final void set(long millis, int make_code, int flags, int vkey, int message, long extra_information) {
        this.millis = millis;
        this.make_code = make_code;
        this.flags = flags;
        this.vkey = vkey;
        this.message = message;
        this.extra_information = extra_information;
    }

    public final void set(RawKeyboardEvent event2) {
        this.set(event2.millis, event2.make_code, event2.flags, event2.vkey, event2.message, event2.extra_information);
    }

    public final int getVKey() {
        return this.vkey;
    }

    public final int getMessage() {
        return this.message;
    }

    public final long getNanos() {
        return this.millis * 1000000L;
    }
}

