package com.github.dcatte.game.player.inventory;

import com.github.dcatte.game.item.Item;
import com.github.dcatte.game.item.ItemStack;

import java.util.HashMap;

public class Inventory {
    private final HashMap<String, ItemStack> inventory = new HashMap<>();

    public void add(Item item) {
        if (inventory.containsKey(item.getName())) {
            inventory.get(item.getName()).increment();
        } else {
            inventory.put(item.getName(), ItemStack.from(item));
        }
    }

    public void add(ItemStack stack) {
        if (inventory.containsKey(stack.getItemType().getName())) {
            inventory.get(stack.getItemType().getName()).increment(stack.getCount());
        } else {
            inventory.put(stack.getItemType().getName(), stack);
        }
    }

    public void removeEntire(ItemStack stack) {
        inventory.remove(stack.getItemType().getName());
    }

    public boolean remove(ItemStack stack) {
        if (inventory.containsKey(stack.getItemType().getName())) {
            return inventory.get(stack.getItemType().getName()).decrement(this, stack.getCount());
        }
        return false;
    }

    public boolean remove(Item item) {
        if (inventory.containsKey(item.getName())) {
            inventory.get(item.getName()).decrement(this);
            return true;
        }
        return false;
    }
}
