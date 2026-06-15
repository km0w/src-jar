/*
 * Decompiled with CFR 0.152.
 */
package net.java.games.input;

import java.io.IOException;
import net.java.games.input.Component;
import net.java.games.input.Controller;
import net.java.games.input.DIControllers;
import net.java.games.input.Event;
import net.java.games.input.IDirectInputDevice;
import net.java.games.input.Mouse;
import net.java.games.input.Rumbler;

final class DIMouse
extends Mouse {
    private final IDirectInputDevice device;

    protected DIMouse(IDirectInputDevice device, Component[] components, Controller[] children2, Rumbler[] rumblers) {
        super(device.getProductName(), components, children2, rumblers);
        this.device = device;
    }

    public final void pollDevice() throws IOException {
        this.device.pollAll();
    }

    protected final boolean getNextDeviceEvent(Event event2) throws IOException {
        return DIControllers.getNextDeviceEvent(event2, this.device);
    }

    protected final void setDeviceEventQueueSize(int size) throws IOException {
        this.device.setBufferSize(size);
    }
}

