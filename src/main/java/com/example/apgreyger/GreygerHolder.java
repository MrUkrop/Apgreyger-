package com.example.apgreyger;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class GreygerHolder implements InventoryHolder {

    private Inventory inventory;

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
