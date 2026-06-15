/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.MovementInputEvent;
import net.ccbluex.avocado.features.module.modules.combat.SuperKnockback;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MovementInput;

public class MovementInputFromOptions
extends MovementInput {
    private final GameSettings gameSettings;

    public MovementInputFromOptions(GameSettings gameSettingsIn) {
        this.gameSettings = gameSettingsIn;
    }

    @Override
    public void updatePlayerMoveState() {
        SuperKnockback superKnockback;
        this.moveStrafe = 0.0f;
        this.moveForward = 0.0f;
        if (this.gameSettings.keyBindForward.isKeyDown()) {
            this.moveForward += 1.0f;
        }
        if (this.gameSettings.keyBindBack.isKeyDown()) {
            this.moveForward -= 1.0f;
        }
        if (this.gameSettings.keyBindLeft.isKeyDown()) {
            this.moveStrafe += 1.0f;
        }
        if (this.gameSettings.keyBindRight.isKeyDown()) {
            this.moveStrafe -= 1.0f;
        }
        if ((superKnockback = SuperKnockback.INSTANCE).shouldBlockInput() && superKnockback.getOnlyMove()) {
            this.moveForward = 0.0f;
            if (!superKnockback.getOnlyMoveForward()) {
                this.moveStrafe = 0.0f;
            }
        }
        Scaffold.INSTANCE.handleMovementOptions(this);
        this.jump = this.gameSettings.keyBindJump.isKeyDown();
        this.sneak = this.gameSettings.keyBindSneak.isKeyDown();
        EventManager.INSTANCE.call(new MovementInputEvent(this));
        if (this.sneak) {
            this.moveStrafe = (float)((double)this.moveStrafe * 0.3);
            this.moveForward = (float)((double)this.moveForward * 0.3);
        }
    }
}

