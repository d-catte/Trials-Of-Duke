package com.github.dcatte.game.item.consumable;

import com.github.dcatte.game.item.Item;
import com.github.dcatte.game.item.ItemRarity;

public class ConsumableItem extends Item {
    private final int healthModifier;
    private final int manaModifier;
    public ConsumableItem(String name, ItemRarity itemRarity, int healthModifier, int manaModifier) {
        super(name, itemRarity);
        this.healthModifier = healthModifier;
        this.manaModifier = manaModifier;
    }

    // TODO Update player's health and mana
    @Override
    public void onRightClick() {
        super.onRightClick();
    }

    /**
     * Gets the amount of health the consumable will change
     * @return Change in health
     */
    public int getHealthModifier() {
        return this.healthModifier;
    }

    /**
     * Gets the amount of mana the consumable will change
     * @return Change in mana
     */
    public int getManaModifier() {
        return this.manaModifier;
    }
}
