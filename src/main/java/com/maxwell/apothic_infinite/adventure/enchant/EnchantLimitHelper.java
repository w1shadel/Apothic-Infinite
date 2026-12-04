package com.maxwell.apothic_infinite.adventure.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apotheosis.ench.asm.EnchHooks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import java.util.LinkedHashMap;
import java.util.Map;

public class EnchantLimitHelper {

    
    public static int getEffectiveMaxLevel(Enchantment ench) {
        if (!InfiniteConfig.getSafe(InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL)) {

            return EnchHooks.getMaxLevel(ench);
        }
        if (ench.isCurse() && !InfiniteConfig.getSafe(InfiniteConfig.ALLOW_HIGH_LEVEL_CURSES)) {
            return 1;
        }
        return Math.min(InfiniteConfig.getSafe(InfiniteConfig.MAX_ENCHANTMENT_LEVEL), 255);
    }

    
    public static void clampItemEnchantments(ItemStack stack) {
        if (stack.isEmpty()) return;

        Map<Enchantment, Integer> current = EnchantmentHelper.getEnchantments(stack);
        if (current.isEmpty()) return;

        Map<Enchantment, Integer> updated = null;
        for (Map.Entry<Enchantment, Integer> entry : current.entrySet()) {
            Enchantment ench = entry.getKey();
            int level = entry.getValue();
            int max = getEffectiveMaxLevel(ench);

            if (level > max) {
                if (updated == null) {
                    updated = new LinkedHashMap<>(current);
                }
                updated.put(ench, max);
            }
        }

        if (updated != null) {

            if (stack.is(Items.ENCHANTED_BOOK)) {
                stack.removeTagKey("StoredEnchantments");
            }
            EnchantmentHelper.setEnchantments(updated, stack);
        }
    }
}