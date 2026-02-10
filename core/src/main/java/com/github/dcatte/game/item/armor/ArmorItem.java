package com.github.dcatte.game.item.armor;

import com.github.dcatte.game.item.Item;
import com.github.dcatte.game.item.ItemRarity;

public class ArmorItem extends Item {
    private final int protection;
    private final Immunity[] immunities;
    public ArmorItem(String name, ItemRarity itemRarity, int protection, Immunity[] immunities) {
        super(name, itemRarity);
        this.protection = protection;
        this.immunities = immunities;
    }

    /**
     * Gets the amount of protection offered by the armor
     * @return Amount of protection the armor gives
     */
    public int getProtection() {
        return this.protection;
    }

    /**
     * Gets and array of the immunities offered by this armor
     * @return Array of immunities
     */
    public Immunity[] getImmunities() {
        return this.immunities;
    }

    @Override
    public boolean isReforgeable() {
        return true;
    }
}
