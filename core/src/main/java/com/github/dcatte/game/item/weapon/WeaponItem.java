package com.github.dcatte.game.item.weapon;

import com.github.dcatte.game.item.Item;
import com.github.dcatte.game.item.ItemRarity;

public class WeaponItem extends Item {
    private final int baseDamage;
    private final SpecialAbility ability;
    public WeaponItem(String name, ItemRarity itemRarity, int baseDamage, SpecialAbility ability) {
        super(name, itemRarity);
        this.baseDamage = baseDamage;
        this.ability = ability;
    }

    /**
     * Gets the base damage of the weapon (before modifiers)
     * @return Base damage of the weapon
     */
    public int getBaseDamage() {
        return this.baseDamage;
    }

    // TODO Use weapon
    @Override
    public void onLeftClick() {
        super.onLeftClick();
    }

    // TODO Use special ability
    @Override
    public void onRightClick() {
        super.onRightClick();
    }

    // TODO Pass entity and damage
    public void onEntityHit() {
        this.ability.onDamageEntity();
    }

    @Override
    public boolean isReforgeable() {
        return true;
    }
}
