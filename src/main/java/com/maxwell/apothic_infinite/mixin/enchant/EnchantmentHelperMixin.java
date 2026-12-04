package com.maxwell.apothic_infinite.mixin.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.LinkedHashMap;
import java.util.Map;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {

    @Inject(method = "getEnchantments(Lnet/minecraft/world/item/ItemStack;)Ljava/util/Map;", at = @At("RETURN"), cancellable = true)
    private static void apothInf$capEnchantments(ItemStack stack, CallbackInfoReturnable<Map<Enchantment, Integer>> cir) {
        Map<Enchantment, Integer> original = cir.getReturnValue();
        if (original.isEmpty()) return;

        int maxLevel = Math.min(InfiniteConfig.getSafe(InfiniteConfig.MAX_ENCHANTMENT_LEVEL), 255);
        boolean allowCurses = InfiniteConfig.getSafe(InfiniteConfig.ALLOW_HIGH_LEVEL_CURSES);

        Map<Enchantment, Integer> capped = null;
        for (Map.Entry<Enchantment, Integer> entry : original.entrySet()) {
            Enchantment ench = entry.getKey();
            int level = entry.getValue();
            int cappedLevel = (ench.isCurse() && !allowCurses) ? 1 : Math.min(level, maxLevel);

            if (cappedLevel != level) {
                if (capped == null) {
                    capped = new LinkedHashMap<>(original);
                }
                capped.put(ench, cappedLevel);
            }
        }

        if (capped != null) {
            cir.setReturnValue(capped);
        }
    }

    @Inject(method = "getItemEnchantmentLevel(Lnet/minecraft/world/item/enchantment/Enchantment;Lnet/minecraft/world/item/ItemStack;)I", at = @At("RETURN"), cancellable = true)
    private static void apothInf$capItemEnchantmentLevel(Enchantment enchantment, ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        int original = cir.getReturnValue();
        if (original <= 0) return;

        int maxLevel = Math.min(InfiniteConfig.getSafe(InfiniteConfig.MAX_ENCHANTMENT_LEVEL), 255);
        boolean allowCurses = InfiniteConfig.getSafe(InfiniteConfig.ALLOW_HIGH_LEVEL_CURSES);

        if (enchantment.isCurse() && !allowCurses) {
            cir.setReturnValue(1);
        } else if (original > maxLevel) {
            cir.setReturnValue(maxLevel);
        }
    }
}