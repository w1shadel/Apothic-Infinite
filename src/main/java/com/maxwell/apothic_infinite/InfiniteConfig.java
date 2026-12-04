package com.maxwell.apothic_infinite;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public class InfiniteConfig {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue MAX_SOCKETS;
    public static final ModConfigSpec.DoubleValue MAX_AFFIX_LEVEL;
    public static final ModConfigSpec.BooleanValue ENABLE_ALL_ITEMS_REFORGE;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> REFORGEABLE_CATEGORY_LIST;
    public static final ModConfigSpec.IntValue MAX_ENCHANTMENT_LEVEL;
    public static final ModConfigSpec.BooleanValue ENABLE_INFINITE_ENCHANTING;
    public static final ModConfigSpec.BooleanValue ALLOW_HIGH_LEVEL_CURSES;
    public static final ModConfigSpec.BooleanValue GIVE_CONFIG_BOOK_ON_JOIN;
    public static final ModConfigSpec.BooleanValue ENABLE_WORLD_DESTRUCTION;
    public static final ModConfigSpec.BooleanValue ENABLE_UNLIMITED_ENCHANT_LEVEL;
    public static final ModConfigSpec.BooleanValue FORCE_CLAMP_EXISTING_ENCHANTS;

    static {
        BUILDER.comment(
                "==================================================",
                " Apotheosis: Infinite Configuration ",
                "=================================================="
        ).push("General Settings");

        BUILDER.push("Sockets");
        MAX_SOCKETS = BUILDER
                .comment("The maximum number of sockets that can be inherited and combined during the reforging process.")
                .defineInRange("max_sockets", 50, 1, Integer.MAX_VALUE);
        BUILDER.pop();

        BUILDER.comment("--------------------------------------------------").push("Affixes");
        MAX_AFFIX_LEVEL = BUILDER
                .comment(
                        "The maximum effectiveness multiplier for affixes.",
                        "1.0 represents the original intended maximum (100%).",
                        "Increasing this value allows affixes to be upgraded beyond their limits,",
                        "resulting in exponentially higher stats."
                )
                .defineInRange("max_affix_level", 10.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();

        BUILDER.comment("--------------------------------------------------").push("Reforging");
        ENABLE_ALL_ITEMS_REFORGE = BUILDER
                .comment(
                        "If true, items that do not naturally support Apotheosis affixes",
                        "(including items from other mods) will be eligible for reforging."
                )
                .define("enable_all_items_reforge", false);

        REFORGEABLE_CATEGORY_LIST = BUILDER
                .comment(
                        "A list of LootCategory IDs to be utilized when 'enable_all_items_reforge' is active.",
                        "You can remove IDs to blacklist them, or add custom IDs from other mods."
                )
                .defineListAllowEmpty(
                        "reforgeable_category_list",
                        List.of("apotheosis:bow", "apotheosis:crossbow", "apotheosis:pickaxe", "apotheosis:shovel", "apotheosis:heavy_weapon", "apotheosis:helmet", "apotheosis:chestplate", "apotheosis:leggings", "apotheosis:boots", "apotheosis:shield", "apotheosis:trident", "apotheosis:sword"),
                        obj -> obj instanceof String
                );
        BUILDER.pop();

        BUILDER.comment("--------------------------------------------------").push("Enchanting");
        MAX_ENCHANTMENT_LEVEL = BUILDER
                .comment("The global maximum level for all enchantments.")
                .defineInRange("max_enchantment_level", 100, 1, 255);

        ENABLE_INFINITE_ENCHANTING = BUILDER
                .comment(
                        "If true, items can be enchanted repeatedly even if they already possess enchantments,",
                        "and applying the same enchantment will stack its level additively."
                )
                .define("enable_infinite_enchanting", true);

        ALLOW_HIGH_LEVEL_CURSES = BUILDER
                .comment(
                        "Determines if Curse enchantments can be upgraded up to 'max_enchantment_level'.",
                        "If false, Curses will be locked to level 1 to minimize their negative impact",
                        "while allowing other enchantments to scale infinitely."
                )
                .define("allow_high_level_curses", false);

        ENABLE_UNLIMITED_ENCHANT_LEVEL = BUILDER
                .comment(
                        "If true, enchantment max levels are expanded up to 'max_enchantment_level'.",
                        "If false, the original max levels configured by Apothic Enchanting / Vanilla are used."
                )
                .define("enable_unlimited_enchant_level", false);

        FORCE_CLAMP_EXISTING_ENCHANTS = BUILDER
                .comment(
                        "If true, existing enchantments on items in players' inventories that exceed",
                        "the current active limit (either base mod limit or 'max_enchantment_level') will be permanently lowered."
                )
                .define("force_clamp_existing_enchants", true);
        BUILDER.pop();

        BUILDER.comment("--------------------------------------------------").push("Misc");
        GIVE_CONFIG_BOOK_ON_JOIN = BUILDER
                .comment("If true, players will receive the 'Infernum libri' guide item when joining a world for the first time.")
                .define("give_config_book_on_join", true);
        BUILDER.pop();

        BUILDER.pop();

        BUILDER.comment(
                "==================================================",
                " DANGER ZONE / JOKES ",
                "=================================================="
        ).push("Jokes");

        ENABLE_WORLD_DESTRUCTION = BUILDER
                .comment(
                        "CRITICAL WARNING:",
                        "If enabled, dying while holding an item with a Curse of Vanishing level",
                        "of 100 or higher will PERMANENTLY CORRUPT THE WORLD.",
                        "",
                        "The developer is not responsible for any loss of data. Use at your own risk."
                )
                .define("enable_world_destruction", false);

        BUILDER.pop();

        SPEC = BUILDER.build();
    }

    public static <T> T getSafe(ModConfigSpec.ConfigValue<T> value) {
        return SPEC.isLoaded() ? value.get() : value.getDefault();
    }
}