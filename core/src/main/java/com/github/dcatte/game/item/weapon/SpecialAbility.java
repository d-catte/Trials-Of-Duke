package com.github.dcatte.game.item.weapon;

public class SpecialAbility {
    private final int cooldown;
    private int cooldownInteractive;

    public SpecialAbility(int cooldown) {
        this.cooldown = this.cooldownInteractive = cooldown;
    }

    // TODO Pass entity
    public boolean onDamageEntity() {
        this.cooldownInteractive--;
        if (this.cooldownInteractive != 0) {
            return false; // Special not ready
        } else {
            this.cooldownInteractive = this.cooldown;
            return true; // Special is ready
        }
    }
}
