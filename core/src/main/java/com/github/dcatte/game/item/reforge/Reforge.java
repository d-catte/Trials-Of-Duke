package com.github.dcatte.game.item.reforge;

import com.badlogic.gdx.graphics.Color;

public enum Reforge {
    Weak(0.5F, 0.5F, 1.0F, Color.BROWN, 0.14F),
    Heavy(1.2F, 1.2F, 0.6F, Color.RED, 0.2F),
    Average(1.0F, 1.0F, 1.0F, Color.BLACK, 0.5F),
    Nimble(1.1F, 1.1F, 1.5F, Color.LIME, 0.1F),
    Strong(1.4F, 1.4F, 1.0F, Color.BLUE, 0.05F),
    Godly(1.6F, 1.6F, 1.5F, Color.GOLD, 0.01F);

    private final float damageChange; // For weapons
    private final float protectionChange; // For armor
    private final float speedChange; // For both armor and weapons
    private final Color displayColor;
    private final float reforgeChance; // The chance to get this reforge at the reforge station
    Reforge(float damageChange, float protectionChange, float speedChange, Color displayColor, float reforgeChance) {
        this.damageChange = damageChange;
        this.protectionChange = protectionChange;
        this.speedChange = speedChange;
        this.displayColor = displayColor;
        this.reforgeChance = reforgeChance;
    }

    public float getDamageChange() {
        return damageChange;
    }

    public float getProtectionChange() {
        return protectionChange;
    }

    public float getSpeedChange() {
        return speedChange;
    }

    public Color getDisplayColor() {
        return displayColor;
    }

    public float getReforgeChance() {
        return reforgeChance;
    }
}
