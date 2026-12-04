package com.maxwell.apothic_infinite.adventure.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apothic_enchanting.ApothicEnchanting;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.Holder;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class EnchantLimitHelper {

    
    public static int getEffectiveMaxLevel(Holder<Enchantment> holder) {
        if (!InfiniteConfig.getSafe(InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL)) {

            return ApothicEnchanting.getEnchInfo(holder).getMaxLevel();
        }
        if (holder.is(EnchantmentTags.CURSE) && !InfiniteConfig.getSafe(InfiniteConfig.ALLOW_HIGH_LEVEL_CURSES)) {
            return 1;
        }
        return Math.min(InfiniteConfig.getSafe(InfiniteConfig.MAX_ENCHANTMENT_LEVEL), 255);
    }

    
    public static void clampItemEnchantments(ItemStack stack) {
        if (stack.isEmpty()) return;

        ItemEnchantments current = EnchantmentHelper.getEnchantmentsForCrafting(stack);
        if (current.isEmpty()) return;

        boolean needsUpdate = false;
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : current.entrySet()) {
            int max = getEffectiveMaxLevel(entry.getKey());
            if (entry.getIntValue() > max) {
                needsUpdate = true;
                break;
            }
        }

        if (!needsUpdate) return;

        EnchantmentHelper.updateEnchantments(stack, mutable -> {
            for (Object2IntMap.Entry<Holder<Enchantment>> entry : current.entrySet()) {
                Holder<Enchantment> ench = entry.getKey();
                int max = getEffectiveMaxLevel(ench);
                if (entry.getIntValue() > max) {
                    mutable.set(ench, max);
                }
            }
        });
    }
}