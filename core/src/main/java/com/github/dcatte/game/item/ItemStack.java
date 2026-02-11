package com.github.dcatte.game.item;

import com.github.dcatte.game.item.reforge.Reforge;
import com.github.dcatte.game.player.inventory.Inventory;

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

    public void decrement(Inventory inventory) {
        this.count--;
    }

    /**
     * Safely attempts to decrement items
     * @param inventory Player's inventory
     * @param by The amount to decrement
     * @return True if the item decrement was successful, false if there weren't enough items present
     */
    public boolean decrement(Inventory inventory, int by) {
        int newCount = this.count - by;
        if (newCount < 0) {
            return false;
        } else if (newCount == 0) {
            inventory.removeEntire(this);
        } else {
            this.count = newCount;
        }
        return true;
    }

    public void increment() {
        this.count++;
    }

    public void increment(int by) {
        this.count += by;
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
