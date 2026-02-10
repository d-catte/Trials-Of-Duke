package com.github.dcatte.game.item.armor;

import com.github.dcatte.game.player.DamageSource;

public class Immunity {
    private final DamageSource immunityType;
    private final float immunePercent;

    public Immunity(DamageSource type, float percent) {
        this.immunityType = type;
        this.immunePercent = percent;
    }

    /**
     * Gets the type of immunity offered by this item
     * @return Immunity type
     */
    public DamageSource getImmunityType() {
        return immunityType;
    }

    /**
     * Gets the percent damage reduction from this item
     * @return Percent damage reduction
     */
    public float getImmunePercent() {
        return immunePercent;
    }
}
