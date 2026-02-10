package com.github.dcatte.saves;

// TODO Save Inventory
public record GameSave(
    int bytes, // Bytes are the currency
    int health, // Health the player current has
    String world, // The world that the player is in
    int level // The level in the world that the player is on
) {

}
