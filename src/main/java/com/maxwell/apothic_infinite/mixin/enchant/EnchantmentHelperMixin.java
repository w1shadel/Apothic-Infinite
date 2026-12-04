package com.maxwell.apothic_infinite.mixin.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import com.maxwell.apothic_infinite.adventure.enchant.EnchantLimitHelper;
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

        boolean unlimited = InfiniteConfig.getSafe(InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL);
        boolean forceClamp = InfiniteConfig.getSafe(InfiniteConfig.FORCE_CLAMP_EXISTING_ENCHANTS);
        if (!unlimited && !forceClamp) return;

        Map<Enchantment, Integer> capped = null;
        for (Map.Entry<Enchantment, Integer> entry : original.entrySet()) {
            Enchantment ench = entry.getKey();
            int level = entry.getValue();
            int max = EnchantLimitHelper.getEffectiveMaxLevel(ench);

            if (level > max) {
                if (capped == null) {
                    capped = new LinkedHashMap<>(original);
                }
                capped.put(ench, max);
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

        boolean unlimited = InfiniteConfig.getSafe(InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL);
        boolean forceClamp = InfiniteConfig.getSafe(InfiniteConfig.FORCE_CLAMP_EXISTING_ENCHANTS);
        if (!unlimited && !forceClamp) return;

        int max = EnchantLimitHelper.getEffectiveMaxLevel(enchantment);
        if (original > max) {
            cir.setReturnValue(max);
        }
    }
}