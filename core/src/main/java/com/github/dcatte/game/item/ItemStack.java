package com.github.dcatte.game.item;

import com.github.dcatte.game.item.reforge.Reforge;

import java.util.concurrent.ThreadLocalRandom;

public class ItemStack {
    private final Item itemType;
    private int count;
    private Reforge reforge;

    public ItemStack(Item item, int count, Reforge reforge) {
        this.itemType = item;
        this.count = count;
        this.reforge = reforge;
    }

    public static ItemStack from(Item item) {
        return new ItemStack(item, 1, null);
    }

    public Item getItemType() {
        return itemType;
    }

    public int getCount() {
        return count;
    }

    public Reforge getReforge() {
        return reforge;
    }

    public void setCount(int count) {
        this.count = count;
    }

    /**
     * Reforges the item if possible
     */
    public void reforge() {
        if (this.itemType.isReforgeable()) {
            float rng = ThreadLocalRandom.current().nextFloat();
            for (Reforge attempt : Reforge.values()) {
                rng -= attempt.getReforgeChance();
                if (rng <= 0.0F) {
                    reforge = attempt;
                    return;
                }
            }
        }
    }
}
