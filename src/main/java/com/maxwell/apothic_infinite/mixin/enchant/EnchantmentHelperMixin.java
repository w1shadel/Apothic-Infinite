package com.maxwell.apothic_infinite.mixin.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import com.maxwell.apothic_infinite.adventure.enchant.EnchantLimitHelper;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.Holder;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {

    @Inject(method = "getEnchantmentsForCrafting", at = @At("RETURN"), cancellable = true)
    private static void apothInf$capEnchantments(ItemStack stack, CallbackInfoReturnable<ItemEnchantments> cir) {
        ItemEnchantments original = cir.getReturnValue();
        if (original.isEmpty()) return;

        boolean unlimited = InfiniteConfig.getSafe(InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL);
        boolean forceClamp = InfiniteConfig.getSafe(InfiniteConfig.FORCE_CLAMP_EXISTING_ENCHANTS);
        if (!unlimited && !forceClamp) return;

        ItemEnchantments.Mutable mutable = null;
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : original.entrySet()) {
            Holder<Enchantment> ench = entry.getKey();
            int level = entry.getIntValue();
            int max = EnchantLimitHelper.getEffectiveMaxLevel(ench);

            if (level > max) {
                if (mutable == null) {
                    mutable = new ItemEnchantments.Mutable(original);
                }
                mutable.set(ench, max);
            }
        }

        if (mutable != null) {
            cir.setReturnValue(mutable.toImmutable());
        }
    }

    @Inject(method = "getItemEnchantmentLevel(Lnet/minecraft/core/Holder;Lnet/minecraft/world/item/ItemStack;)I", at = @At("RETURN"), cancellable = true)
    private static void apothInf$capItemEnchantmentLevel(Holder<Enchantment> enchantment, ItemStack stack, CallbackInfoReturnable<Integer> cir) {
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