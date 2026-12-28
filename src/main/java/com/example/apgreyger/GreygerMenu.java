package com.example.apgreyger;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class GreygerMenu {

    public static final String TITLE = "§8ApGreyger §7— Казино";
    public static final int INPUT_SLOT = 11;
    public static final int UPGRADE_SLOT = 13;
    public static final int[] CHANCE_SLOTS = {15, 16, 17, 18};
    public static final double[] CHANCES = {0.10, 0.30, 0.50, 0.75};

    private static final Map<UUID, Double> selectedChance = new HashMap<>();
    private static final Random RANDOM = new Random();

    public static void open(Player player) {
        GreygerHolder holder = new GreygerHolder();
        Inventory inv = Bukkit.createInventory(holder, 27, Component.text(TITLE));
        holder.setInventory(inv);

        ItemStack filler = createItem(Material.GRAY_STAINED_GLASS_PANE, " ", null);
        for (int i = 0; i < 27; i++) {
            boolean isSpecial = i == INPUT_SLOT || i == UPGRADE_SLOT;
            for (int slot : CHANCE_SLOTS) {
                if (i == slot) isSpecial = true;
            }
            if (!isSpecial) {
                inv.setItem(i, filler);
            }
        }

        inv.setItem(UPGRADE_SLOT, createItem(Material.ANVIL,
                "§a§lАПНУТЬ",
                List.of("§7Нажмите, чтобы испытать удачу")));

        double currentChance = selectedChance.getOrDefault(player.getUniqueId(), 0.50);
        for (int i = 0; i < CHANCE_SLOTS.length; i++) {
            double chance = CHANCES[i];
            boolean selected = Math.abs(chance - currentChance) < 0.001;
            Material mat = selected ? Material.LIME_STAINED_GLASS_PANE
                    : Material.WHITE_STAINED_GLASS_PANE;
            String name = (selected ? "§a" : "§f") + (int) (chance * 100) + "%";
            inv.setItem(CHANCE_SLOTS[i], createItem(mat, name,
                    List.of(selected ? "§7Выбранный шанс" : "§7Нажмите, чтобы выбрать")));
        }

        player.openInventory(inv);
    }

    public static void handleClick(Player player, Inventory inv, int slot) {
        if (slot == UPGRADE_SLOT) {
            tryUpgrade(player, inv);
            return;
        }
        for (int i = 0; i < CHANCE_SLOTS.length; i++) {
            if (slot == CHANCE_SLOTS[i]) {
                selectedChance.put(player.getUniqueId(), CHANCES[i]);
                player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
                open(player);
                return;
            }
        }
    }

    private static void tryUpgrade(Player player, Inventory inv) {
        ItemStack input = inv.getItem(INPUT_SLOT);
        if (input == null || input.getType().isAir()) {
            player.sendMessage("§cПоложите предмет в слот!");
            return;
        }
        if (!ItemValueRegistry.isKnown(input.getType())) {
            player.sendMessage("§cЭтот предмет нельзя улучшить.");
            return;
        }

        double chance = selectedChance.getOrDefault(player.getUniqueId(), 0.50);
        boolean win = RANDOM.nextDouble() < chance;

        inv.setItem(INPUT_SLOT, null);

        if (win) {
            Material next = ItemValueRegistry.findHigherValue(input.getType());
            if (next == null) {
                player.sendMessage("§eЭтот предмет уже максимальный!");
                inv.setItem(INPUT_SLOT, input);
                return;
            }
            ItemStack reward = new ItemStack(next, input.getAmount());
            inv.setItem(INPUT_SLOT, reward);
            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
            player.sendMessage("§a§lВЫ ВЫИГРАЛИ! §7Предмет улучшен до §f" + next.name());
        } else {
            player.playSound(player.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 0.8f);
            player.sendMessage("§c§lВЫ ПРОИГРАЛИ! §7Предмет исчез.");
        }
    }

    public static void onClose(Player player, Inventory inv) {
        ItemStack input = inv.getItem(INPUT_SLOT);
        if (input != null && !input.getType().isAir()) {
            player.getInventory().addItem(input);
        }
    }

    private static ItemStack createItem(Material material, String name, List<String> lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(name));
            if (lore != null) {
                List<Component> loreComponents = new ArrayList<>();
                for (String line : lore) {
                    loreComponents.add(Component.text(line));
                }
                meta.lore(loreComponents);
            }
            item.setItemMeta(meta);
        }
        return item;
    }
}
