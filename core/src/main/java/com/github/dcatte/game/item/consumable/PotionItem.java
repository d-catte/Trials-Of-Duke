package com.github.dcatte.game.item.consumable;

import com.github.dcatte.game.item.ItemRarity;
import com.github.dcatte.game.item.armor.Immunity;

public class PotionItem extends ConsumableItem {
    private final Immunity[] immunities;
    public PotionItem(String name, ItemRarity itemRarity, int healthModifier, int manaModifier, Immunity[] immunities) {
        super(name, itemRarity, healthModifier, manaModifier);
        this.immunities = immunities;
    }
    /**
     * Gets and array of the immunities offered when drinking this potion
     * @return Array of immunities
     */
    public Immunity[] getImmunities() {
        return this.immunities;
    }
}
