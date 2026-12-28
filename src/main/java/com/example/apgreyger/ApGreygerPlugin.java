package com.example.apgreyger;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ApGreygerPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("ApGreyger включён!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cТолько для игроков.");
            return true;
        }
        GreygerMenu.open(player);
        return true;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof GreygerHolder)) return;
        if (!(event.getWhoClicked() instanceof Player player)) return;

        int rawSlot = event.getRawSlot();

        if (rawSlot == GreygerMenu.INPUT_SLOT) {
            return;
        }

        event.setCancelled(true);

        if (rawSlot >= 0 && rawSlot < event.getInventory().getSize()) {
            GreygerMenu.handleClick(player, event.getInventory(), rawSlot);
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (!(event.getInventory().getHolder() instanceof GreygerHolder)) return;

        boolean touchesInput = false;
        for (int slot : event.getRawSlots()) {
            if (slot == GreygerMenu.INPUT_SLOT) {
                touchesInput = true;
                break;
            }
        }
        if (!touchesInput) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (!(event.getInventory().getHolder() instanceof GreygerHolder)) return;
        if (!(event.getPlayer() instanceof Player player)) return;
        GreygerMenu.onClose(player, event.getInventory());
    }
}
