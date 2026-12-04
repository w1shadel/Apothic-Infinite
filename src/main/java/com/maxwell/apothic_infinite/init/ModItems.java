package com.maxwell.apothic_infinite.init;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.item.ConfigCheckerItem;
import com.maxwell.apothic_infinite.item.CurseBreakerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ApothicInfinite.MODID);

    public static final DeferredItem<Item> CURSE_BREAKER = ITEMS.register("curse_breaker",
            () -> new CurseBreakerItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
    public static final DeferredItem<Item> CONFIG_CHECKER = ITEMS.register("config_checker",
            () -> new ConfigCheckerItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));
}