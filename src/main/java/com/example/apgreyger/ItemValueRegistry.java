package com.example.apgreyger;

import org.bukkit.Material;

import java.util.HashMap;
import java.util.Map;

public class ItemValueRegistry {

    private static final Map<Material, Integer> VALUES = new HashMap<>();

    static {
        // ===== 1. Базовые блоки и строительные материалы =====
        VALUES.put(Material.COBBLESTONE, 1);
        VALUES.put(Material.STONE, 1);
        VALUES.put(Material.DIRT, 1);
        VALUES.put(Material.SAND, 1);
        VALUES.put(Material.GRAVEL, 1);
        VALUES.put(Material.OAK_LOG, 2);
        VALUES.put(Material.SPRUCE_LOG, 2);
        VALUES.put(Material.BIRCH_LOG, 2);
        VALUES.put(Material.JUNGLE_LOG, 2);
        VALUES.put(Material.ACACIA_LOG, 2);
        VALUES.put(Material.DARK_OAK_LOG, 2);
        VALUES.put(Material.MANGROVE_LOG, 2);
        VALUES.put(Material.CHERRY_LOG, 2);
        VALUES.put(Material.OAK_PLANKS, 2);
        VALUES.put(Material.GLASS, 2);
        VALUES.put(Material.BRICKS, 3);
        VALUES.put(Material.STONE_BRICKS, 3);
        VALUES.put(Material.SANDSTONE, 3);
        VALUES.put(Material.QUARTZ_BLOCK, 4);
        VALUES.put(Material.PRISMARINE, 4);
        VALUES.put(Material.DARK_PRISMARINE, 4);
        VALUES.put(Material.OBSIDIAN, 6);
        VALUES.put(Material.CRYING_OBSIDIAN, 8);
        VALUES.put(Material.NETHER_BRICKS, 4);
        VALUES.put(Material.RED_NETHER_BRICKS, 4);
        VALUES.put(Material.BLACKSTONE, 3);
        VALUES.put(Material.BASALT, 2);
        VALUES.put(Material.END_STONE, 3);
        VALUES.put(Material.PURPUR_BLOCK, 4);
        VALUES.put(Material.AMETHYST_BLOCK, 8);
        VALUES.put(Material.COPPER_BLOCK, 5);
        VALUES.put(Material.EXPOSED_COPPER, 5);
        VALUES.put(Material.WEATHERED_COPPER, 5);
        VALUES.put(Material.OXIDIZED_COPPER, 5);

        // ===== 2. Руды и слитки =====
        VALUES.put(Material.COAL, 2);
        VALUES.put(Material.CHARCOAL, 2);
        VALUES.put(Material.RAW_IRON, 3);
        VALUES.put(Material.IRON_INGOT, 5);
        VALUES.put(Material.IRON_NUGGET, 1);
        VALUES.put(Material.RAW_COPPER, 3);
        VALUES.put(Material.COPPER_INGOT, 4);
        VALUES.put(Material.COPPER_NUGGET, 1);
        VALUES.put(Material.RAW_GOLD, 6);
        VALUES.put(Material.GOLD_INGOT, 8);
        VALUES.put(Material.GOLD_NUGGET, 2);
        VALUES.put(Material.REDSTONE, 3);
        VALUES.put(Material.LAPIS_LAZULI, 4);
        VALUES.put(Material.DIAMOND, 20);
        VALUES.put(Material.EMERALD, 25);
        VALUES.put(Material.NETHERITE_SCRAP, 15);
        VALUES.put(Material.NETHERITE_INGOT, 60);
        VALUES.put(Material.ANCIENT_DEBRIS, 30);
        VALUES.put(Material.QUARTZ, 4);
        VALUES.put(Material.AMETHYST_SHARD, 6);

        // ===== 3. Инструменты и оружие =====
        VALUES.put(Material.WOODEN_SWORD, 2);
        VALUES.put(Material.WOODEN_PICKAXE, 2);
        VALUES.put(Material.WOODEN_AXE, 2);
        VALUES.put(Material.WOODEN_SHOVEL, 2);
        VALUES.put(Material.WOODEN_HOE, 2);
        VALUES.put(Material.STONE_SWORD, 4);
        VALUES.put(Material.STONE_PICKAXE, 4);
        VALUES.put(Material.STONE_AXE, 4);
        VALUES.put(Material.STONE_SHOVEL, 4);
        VALUES.put(Material.STONE_HOE, 4);
        VALUES.put(Material.IRON_SWORD, 8);
        VALUES.put(Material.IRON_PICKAXE, 8);
        VALUES.put(Material.IRON_AXE, 8);
        VALUES.put(Material.IRON_SHOVEL, 8);
        VALUES.put(Material.IRON_HOE, 8);
        VALUES.put(Material.GOLDEN_SWORD, 6);
        VALUES.put(Material.GOLDEN_PICKAXE, 6);
        VALUES.put(Material.GOLDEN_AXE, 6);
        VALUES.put(Material.GOLDEN_SHOVEL, 6);
        VALUES.put(Material.GOLDEN_HOE, 6);
        VALUES.put(Material.DIAMOND_SWORD, 22);
        VALUES.put(Material.DIAMOND_PICKAXE, 22);
        VALUES.put(Material.DIAMOND_AXE, 22);
        VALUES.put(Material.DIAMOND_SHOVEL, 22);
        VALUES.put(Material.DIAMOND_HOE, 22);
        VALUES.put(Material.NETHERITE_SWORD, 65);
        VALUES.put(Material.NETHERITE_PICKAXE, 65);
        VALUES.put(Material.NETHERITE_AXE, 65);
        VALUES.put(Material.NETHERITE_SHOVEL, 65);
        VALUES.put(Material.NETHERITE_HOE, 65);
        VALUES.put(Material.BOW, 6);
        VALUES.put(Material.CROSSBOW, 8);
        VALUES.put(Material.TRIDENT, 35);
        VALUES.put(Material.SHIELD, 6);
        VALUES.put(Material.MACE, 70);

        // ===== 4. Броня =====
        VALUES.put(Material.LEATHER_HELMET, 2);
        VALUES.put(Material.LEATHER_CHESTPLATE, 3);
        VALUES.put(Material.LEATHER_LEGGINGS, 3);
        VALUES.put(Material.LEATHER_BOOTS, 2);
        VALUES.put(Material.IRON_HELMET, 8);
        VALUES.put(Material.IRON_CHESTPLATE, 10);
        VALUES.put(Material.IRON_LEGGINGS, 9);
        VALUES.put(Material.IRON_BOOTS, 8);
        VALUES.put(Material.GOLDEN_HELMET, 6);
        VALUES.put(Material.GOLDEN_CHESTPLATE, 7);
        VALUES.put(Material.GOLDEN_LEGGINGS, 7);
        VALUES.put(Material.GOLDEN_BOOTS, 6);
        VALUES.put(Material.DIAMOND_HELMET, 22);
        VALUES.put(Material.DIAMOND_CHESTPLATE, 25);
        VALUES.put(Material.DIAMOND_LEGGINGS, 24);
        VALUES.put(Material.DIAMOND_BOOTS, 22);
        VALUES.put(Material.NETHERITE_HELMET, 65);
        VALUES.put(Material.NETHERITE_CHESTPLATE, 70);
        VALUES.put(Material.NETHERITE_LEGGINGS, 68);
        VALUES.put(Material.NETHERITE_BOOTS, 65);
        VALUES.put(Material.TURTLE_HELMET, 10);

        // ===== 5. Еда и растения =====
        VALUES.put(Material.WHEAT, 1);
        VALUES.put(Material.WHEAT_SEEDS, 1);
        VALUES.put(Material.BEETROOT, 1);
        VALUES.put(Material.BEETROOT_SEEDS, 1);
        VALUES.put(Material.CARROT, 1);
        VALUES.put(Material.POTATO, 1);
        VALUES.put(Material.BAKED_POTATO, 2);
        VALUES.put(Material.BREAD, 2);
        VALUES.put(Material.APPLE, 2);
        VALUES.put(Material.GOLDEN_APPLE, 15);
        VALUES.put(Material.ENCHANTED_GOLDEN_APPLE, 120);
        VALUES.put(Material.GOLDEN_CARROT, 12);
        VALUES.put(Material.MELON_SLICE, 1);
        VALUES.put(Material.PUMPKIN, 1);
        VALUES.put(Material.PUMPKIN_PIE, 3);
        VALUES.put(Material.COOKED_BEEF, 3);
        VALUES.put(Material.COOKED_PORKCHOP, 3);
        VALUES.put(Material.COOKED_CHICKEN, 3);
        VALUES.put(Material.COOKED_MUTTON, 3);
        VALUES.put(Material.COOKED_SALMON, 3);
        VALUES.put(Material.COOKED_COD, 3);
        VALUES.put(Material.COOKED_RABBIT, 3);
        VALUES.put(Material.BEEF, 2);
        VALUES.put(Material.PORKCHOP, 2);
        VALUES.put(Material.CHICKEN, 2);
        VALUES.put(Material.MUTTON, 2);
        VALUES.put(Material.RABBIT, 2);
        VALUES.put(Material.SALMON, 2);
        VALUES.put(Material.COD, 2);
        VALUES.put(Material.TROPICAL_FISH, 3);
        VALUES.put(Material.PUFFERFISH, 4);
        VALUES.put(Material.SWEET_BERRIES, 1);
        VALUES.put(Material.GLOW_BERRIES, 2);
        VALUES.put(Material.HONEY_BOTTLE, 4);
        VALUES.put(Material.CAKE, 5);
        VALUES.put(Material.COOKIE, 2);
        VALUES.put(Material.MUSHROOM_STEW, 3);
        VALUES.put(Material.RABBIT_STEW, 4);
        VALUES.put(Material.BEETROOT_SOUP, 3);
        VALUES.put(Material.SUSPICIOUS_STEW, 8);

        // ===== 6. Редкие предметы =====
        VALUES.put(Material.ENDER_PEARL, 12);
        VALUES.put(Material.ENDER_EYE, 15);
        VALUES.put(Material.BLAZE_ROD, 12);
        VALUES.put(Material.BLAZE_POWDER, 6);
        VALUES.put(Material.GHAST_TEAR, 15);
        VALUES.put(Material.MAGMA_CREAM, 8);
        VALUES.put(Material.NETHER_STAR, 100);
        VALUES.put(Material.DRAGON_EGG, 200);
        VALUES.put(Material.DRAGON_BREATH, 25);
        VALUES.put(Material.SHULKER_SHELL, 20);
        VALUES.put(Material.ELYTRA, 80);
        VALUES.put(Material.TOTEM_OF_UNDYING, 60);
        VALUES.put(Material.HEART_OF_THE_SEA, 40);
        VALUES.put(Material.NAUTILUS_SHELL, 10);
        VALUES.put(Material.PRISMARINE_SHARD, 5);
        VALUES.put(Material.PRISMARINE_CRYSTALS, 6);
        VALUES.put(Material.SCUTE, 8);
        VALUES.put(Material.ARMADILLO_SCUTE, 8);
        VALUES.put(Material.PHANTOM_MEMBRANE, 8);
        VALUES.put(Material.EXPERIENCE_BOTTLE, 5);
        VALUES.put(Material.ENCHANTED_BOOK, 20);
        VALUES.put(Material.END_CRYSTAL, 15);
        VALUES.put(Material.CHORUS_FRUIT, 4);
        VALUES.put(Material.POPPED_CHORUS_FRUIT, 5);
        VALUES.put(Material.ECHO_SHARD, 12);
        VALUES.put(Material.BREEZE_ROD, 12);
        VALUES.put(Material.HEAVY_CORE, 50);

        // ===== 7. Музыкальные пластинки =====
        VALUES.put(Material.MUSIC_DISC_13, 15);
        VALUES.put(Material.MUSIC_DISC_CAT, 15);
        VALUES.put(Material.MUSIC_DISC_BLOCKS, 15);
        VALUES.put(Material.MUSIC_DISC_CHIRP, 15);
        VALUES.put(Material.MUSIC_DISC_FAR, 15);
        VALUES.put(Material.MUSIC_DISC_MALL, 15);
        VALUES.put(Material.MUSIC_DISC_MELLOHI, 15);
        VALUES.put(Material.MUSIC_DISC_STAL, 15);
        VALUES.put(Material.MUSIC_DISC_STRAD, 15);
        VALUES.put(Material.MUSIC_DISC_WARD, 15);
        VALUES.put(Material.MUSIC_DISC_11, 15);
        VALUES.put(Material.MUSIC_DISC_WAIT, 15);
        VALUES.put(Material.MUSIC_DISC_OTHERSIDE, 30);
        VALUES.put(Material.MUSIC_DISC_PIGSTEP, 35);
        VALUES.put(Material.MUSIC_DISC_TEARS, 40);
        VALUES.put(Material.MUSIC_DISC_RELIC, 30);
        VALUES.put(Material.MUSIC_DISC_CREATOR, 30);
        VALUES.put(Material.MUSIC_DISC_CREATOR_MUSIC_BOX, 30);
        VALUES.put(Material.MUSIC_DISC_PRECIPICE, 30);

        // ===== 8. Шаблоны брони =====
        VALUES.put(Material.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.VEX_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.WILD_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.WARD_ARMOR_TRIM_SMITHING_TEMPLATE, 20);
        VALUES.put(Material.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, 40);
        VALUES.put(Material.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, 20);
        VALUES.put(Material.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, 20);
        VALUES.put(Material.RIB_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, 15);
        VALUES.put(Material.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE, 20);
        VALUES.put(Material.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE, 20);

        // ===== 9. Черепки =====
        VALUES.put(Material.BLADE_POTTERY_SHERD, 12);
        VALUES.put(Material.BREWER_POTTERY_SHERD, 12);
        VALUES.put(Material.BURN_POTTERY_SHERD, 12);
        VALUES.put(Material.DANGER_POTTERY_SHERD, 12);
        VALUES.put(Material.EXPLORER_POTTERY_SHERD, 12);
        VALUES.put(Material.FRIEND_POTTERY_SHERD, 12);
        VALUES.put(Material.HEART_POTTERY_SHERD, 12);
        VALUES.put(Material.HEARTBREAK_POTTERY_SHERD, 12);
        VALUES.put(Material.HOWL_POTTERY_SHERD, 12);
        VALUES.put(Material.MINER_POTTERY_SHERD, 12);
        VALUES.put(Material.MOURNER_POTTERY_SHERD, 12);
        VALUES.put(Material.PLENTY_POTTERY_SHERD, 12);
        VALUES.put(Material.PRIZE_POTTERY_SHERD, 12);
        VALUES.put(Material.SHEAF_POTTERY_SHERD, 12);
        VALUES.put(Material.SHELTER_POTTERY_SHERD, 12);
        VALUES.put(Material.SKULL_POTTERY_SHERD, 12);
        VALUES.put(Material.SNORT_POTTERY_SHERD, 12);
        VALUES.put(Material.ARCHER_POTTERY_SHERD, 12);
        VALUES.put(Material.ARMS_UP_POTTERY_SHERD, 12);
        VALUES.put(Material.GUSTER_POTTERY_SHERD, 12);
        VALUES.put(Material.SCRAPE_POTTERY_SHERD, 12);

        // ===== 10. Прочие полезные предметы =====
        VALUES.put(Material.STICK, 1);
        VALUES.put(Material.STRING, 2);
        VALUES.put(Material.FEATHER, 2);
        VALUES.put(Material.FLINT, 2);
        VALUES.put(Material.LEATHER, 3);
        VALUES.put(Material.PAPER, 2);
        VALUES.put(Material.BOOK, 3);
        VALUES.put(Material.INK_SAC, 2);
        VALUES.put(Material.GLOW_INK_SAC, 5);
        VALUES.put(Material.SLIME_BALL, 4);
        VALUES.put(Material.GUNPOWDER, 4);
        VALUES.put(Material.BONE, 2);
        VALUES.put(Material.BONE_MEAL, 1);
        VALUES.put(Material.ROTTEN_FLESH, 1);
        VALUES.put(Material.SPIDER_EYE, 2);
        VALUES.put(Material.FERMENTED_SPIDER_EYE, 4);
        VALUES.put(Material.GLISTERING_MELON_SLICE, 5);
        VALUES.put(Material.NETHER_WART, 4);
        VALUES.put(Material.REDSTONE_TORCH, 2);
        VALUES.put(Material.REDSTONE_BLOCK, 8);
        VALUES.put(Material.LAPIS_BLOCK, 10);
        VALUES.put(Material.DIAMOND_BLOCK, 50);
        VALUES.put(Material.EMERALD_BLOCK, 60);
        VALUES.put(Material.GOLD_BLOCK, 20);
        VALUES.put(Material.IRON_BLOCK, 12);
        VALUES.put(Material.NETHERITE_BLOCK, 150);
        VALUES.put(Material.COAL_BLOCK, 5);
        VALUES.put(Material.AMETHYST_CLUSTER, 10);
        VALUES.put(Material.BUDDING_AMETHYST, 15);
        VALUES.put(Material.SPONGE, 8);
        VALUES.put(Material.WET_SPONGE, 8);
        VALUES.put(Material.HONEYCOMB, 4);
        VALUES.put(Material.HONEY_BLOCK, 5);
        VALUES.put(Material.SLIME_BLOCK, 6);
        VALUES.put(Material.TNT, 6);
        VALUES.put(Material.ENDER_CHEST, 15);
        VALUES.put(Material.ANVIL, 10);
        VALUES.put(Material.ENCHANTING_TABLE, 20);
        VALUES.put(Material.BEACON, 80);
        VALUES.put(Material.CONDUIT, 45);
        VALUES.put(Material.SMITHING_TABLE, 6);
        VALUES.put(Material.FLETCHING_TABLE, 5);
        VALUES.put(Material.CARTOGRAPHY_TABLE, 5);
        VALUES.put(Material.LOOM, 4);
        VALUES.put(Material.COMPOSTER, 3);
        VALUES.put(Material.BARREL, 3);
        VALUES.put(Material.SMOKER, 5);
        VALUES.put(Material.BLAST_FURNACE, 8);
        VALUES.put(Material.FURNACE, 4);
        VALUES.put(Material.CRAFTING_TABLE, 2);
        VALUES.put(Material.CHEST, 2);
        VALUES.put(Material.TRAPPED_CHEST, 4);
        VALUES.put(Material.HOPPER, 6);
        VALUES.put(Material.DROPPER, 4);
        VALUES.put(Material.DISPENSER, 6);
        VALUES.put(Material.PISTON, 5);
        VALUES.put(Material.STICKY_PISTON, 7);
        VALUES.put(Material.OBSERVER, 6);
        VALUES.put(Material.REPEATER, 4);
        VALUES.put(Material.COMPARATOR, 5);
        VALUES.put(Material.RAIL, 3);
        VALUES.put(Material.POWERED_RAIL, 8);
        VALUES.put(Material.DETECTOR_RAIL, 6);
        VALUES.put(Material.ACTIVATOR_RAIL, 6);
        VALUES.put(Material.MINECART, 5);
        VALUES.put(Material.CHEST_MINECART, 6);
        VALUES.put(Material.HOPPER_MINECART, 7);
        VALUES.put(Material.FURNACE_MINECART, 6);
        VALUES.put(Material.TNT_MINECART, 7);
        VALUES.put(Material.BOAT, 3);
        VALUES.put(Material.CHEST_BOAT, 4);
        VALUES.put(Material.SADDLE, 10);
        VALUES.put(Material.NAME_TAG, 15);
        VALUES.put(Material.LEAD, 4);
        VALUES.put(Material.SHEARS, 5);
        VALUES.put(Material.FISHING_ROD, 4);
        VALUES.put(Material.CARROT_ON_A_STICK, 5);
        VALUES.put(Material.WARPED_FUNGUS_ON_A_STICK, 6);
        VALUES.put(Material.FIREWORK_ROCKET, 3);
        VALUES.put(Material.FIREWORK_STAR, 4);
        VALUES.put(Material.MAP, 3);
        VALUES.put(Material.FILLED_MAP, 4);
        VALUES.put(Material.COMPASS, 4);
        VALUES.put(Material.CLOCK, 5);
        VALUES.put(Material.SPYGLASS, 8);
        VALUES.put(Material.BRUSH, 10);
        VALUES.put(Material.GOAT_HORN, 12);
        VALUES.put(Material.BUNDLE, 5);
        VALUES.put(Material.TORCH, 1);
        VALUES.put(Material.LANTERN, 3);
        VALUES.put(Material.SOUL_LANTERN, 4);
        VALUES.put(Material.CAMPFIRE, 3);
        VALUES.put(Material.SOUL_CAMPFIRE, 4);
        VALUES.put(Material.LADDER, 2);
        VALUES.put(Material.SCAFFOLDING, 3);
        VALUES.put(Material.VINE, 2);
        VALUES.put(Material.GLOW_LICHEN, 3);
        VALUES.put(Material.SCULK, 4);
        VALUES.put(Material.SCULK_VEIN, 3);
        VALUES.put(Material.SCULK_CATALYST, 8);
        VALUES.put(Material.SCULK_SHRIEKER, 12);
        VALUES.put(Material.SCULK_SENSOR, 6);
        VALUES.put(Material.CALIBRATED_SCULK_SENSOR, 10);
    }

    private static int heuristicValue(Material material) {
        String name = material.name();

        if (name.endsWith("_SPAWN_EGG")) {
            if (name.contains("WARDEN") || name.contains("WITHER") || name.contains("ENDER_DRAGON")) {
                return 50;
            }
            if (name.contains("SNIFFER") || name.contains("ARMADILLO") || name.contains("BOGGED")) {
                return 20;
            }
            return 10;
        }

        if (name.contains("_BOAT") || name.contains("_DOOR") || name.contains("_SIGN")
                || name.contains("_FENCE") || name.contains("_GATE") || name.contains("_SLAB")
                || name.contains("_STAIRS") || name.contains("_WALL") || name.contains("_TRAPDOOR")
                || name.contains("_PRESSURE_PLATE") || name.contains("_BUTTON")) {
            return 2;
        }

        if (name.contains("WOOL") || name.contains("CONCRETE") || name.contains("TERRACOTTA")
                || name.contains("GLASS") || name.contains("CARPET") || name.contains("CANDLE")) {
            return 2;
        }

        if (name.contains("BANNER") || name.contains("PATTERN")) {
            return 3;
        }

        if (name.contains("POT") || name.contains("FLOWER") || name.contains("SAPLING")
                || name.contains("LEAVES") || name.contains("CORAL")) {
            return 2;
        }

        if (name.contains("REDSTONE") || name.contains("PISTON") || name.contains("OBSERVER")
                || name.contains("COMPARATOR") || name.contains("REPEATER")) {
            return 5;
        }

        return 3;
    }

    public static int getValue(Material material) {
        Integer v = VALUES.get(material);
        if (v != null) return v;
        if (material.isAir()) return 0;
        return heuristicValue(material);
    }

    public static Material findHigherValue(Material current) {
        int currentVal = getValue(current);
        Material best = null;
        int bestVal = Integer.MAX_VALUE;

        for (Material m : Material.values()) {
            if (m.isAir() || !m.isItem()) continue;
            int val = getValue(m);
            if (val > currentVal && val < bestVal) {
                bestVal = val;
                best = m;
            }
        }
        return best;
    }

    public static boolean isKnown(Material material) {
        return VALUES.containsKey(material) || material.isItem();
    }
}
