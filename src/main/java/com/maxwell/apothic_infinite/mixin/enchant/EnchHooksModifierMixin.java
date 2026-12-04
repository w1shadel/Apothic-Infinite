package com.maxwell.apothic_infinite.mixin.enchant;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apothic_enchanting.asm.EnchHooks;
import dev.shadowsoffire.apothic_enchanting.util.MiscUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = EnchHooks.class, remap = false)
public class EnchHooksModifierMixin {
    @ModifyReturnValue(method = {"getMaxLevel", "getMaxLootLevel"}, at = @At("RETURN"))
    private static int apothInf$modifyInfiniteLevels(int original, Enchantment ench) {
        if (ench == null || !InfiniteConfig.getSafe(InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL)) {
            return original; 
        }
        Holder<Enchantment> holder = MiscUtil.findHolder(Registries.ENCHANTMENT, ench);
        if (holder != null && holder.is(EnchantmentTags.CURSE) && !InfiniteConfig.getSafe(InfiniteConfig.ALLOW_HIGH_LEVEL_CURSES)) {
            return 1;
        }
        return Math.min(InfiniteConfig.getSafe(InfiniteConfig.MAX_ENCHANTMENT_LEVEL), 255);
    }
}