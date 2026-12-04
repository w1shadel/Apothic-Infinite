package com.maxwell.apothic_infinite.mixin.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import com.maxwell.apothic_infinite.adventure.enchant.EnchantLimitHelper;
import dev.shadowsoffire.apothic_enchanting.table.ApothEnchantmentHelper;
import dev.shadowsoffire.apothic_enchanting.table.EnchantmentTableStats;
import net.minecraft.core.HolderLookup;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(value = ApothEnchantmentHelper.class, remap = false)
public class ApothEnchantmentHelperMixin {

    @ModifyVariable(method = "getPossibleEnchantments", at = @At(value = "STORE", ordinal = 0))
    private static ItemEnchantments apothInf$bypassExistingEnchantFilter(ItemEnchantments original) {
        if (InfiniteConfig.getSafe(InfiniteConfig.ENABLE_INFINITE_ENCHANTING)) {
            return ItemEnchantments.EMPTY;
        }
        return original;
    }

    @Inject(method = "selectEnchantment", at = @At("RETURN"), cancellable = true)
    private static void apothInf$applyAdditiveLevels(RandomSource rand, ItemStack stack, int level, EnchantmentTableStats stats, HolderLookup.RegistryLookup<Enchantment> reg, CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
        if (!InfiniteConfig.getSafe(InfiniteConfig.ENABLE_INFINITE_ENCHANTING)) {
            return;
        }
        List<EnchantmentInstance> original = cir.getReturnValue();
        if (original == null || original.isEmpty()) return;

        ItemEnchantments existing = EnchantmentHelper.getEnchantmentsForCrafting(stack);
        List<EnchantmentInstance> modified = new ArrayList<>(original.size());

        for (EnchantmentInstance inst : original) {
            int max = EnchantLimitHelper.getEffectiveMaxLevel(inst.enchantment);
            int current = existing.getLevel(inst.enchantment);
            int newLevel = Math.min(current + inst.level, max);
            modified.add(new EnchantmentInstance(inst.enchantment, newLevel));
        }
        cir.setReturnValue(modified);
    }
}