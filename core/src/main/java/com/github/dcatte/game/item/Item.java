package com.github.dcatte.game.item;

import com.google.gson.annotations.Expose;

public class Item {
    @Expose
    private final String name;
    @Expose(serialize = false, deserialize = false)
    private final ItemRarity rarity;

    public Item(String name, ItemRarity itemRarity) {
        this.name = name;
        this.rarity = itemRarity;
    }

    /**
     * Gets the name (the id) of the item
     * @return Name of the item
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the rarity of the item
     * @return The rarity of the item
     */
    public ItemRarity getRarity() {
        return rarity;
    }

    /**
     * Executed when the player is holding the item and left clicks
     */
    public void onLeftClick() {}

    /**
     * Executed when the player is holding an item and right clicks
     */
    public void onRightClick() {}

    /**
     * Whether the item can be reforged or not
     * @return If the item can be reforged
     */
    public boolean isReforgeable() {
        return false;
    }
}
