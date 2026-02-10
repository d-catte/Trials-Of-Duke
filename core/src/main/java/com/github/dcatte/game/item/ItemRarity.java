package com.github.dcatte.game.item;

import com.badlogic.gdx.graphics.Color;

public enum ItemRarity {
    Common(Color.GRAY),
    Uncommon(Color.BLUE),
    Rare(Color.GOLD),
    Mythic(Color.LIGHT_GRAY);

    private Color displayColor;
    ItemRarity(Color displayColor) {
        this.displayColor = displayColor;
    }

    public Color getDisplayColor() {
        return this.displayColor;
    }
}
