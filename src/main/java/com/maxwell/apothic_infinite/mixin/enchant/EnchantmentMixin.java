package com.maxwell.apothic_infinite.mixin.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apothic_enchanting.util.MiscUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public class EnchantmentMixin {
    @Inject(method = "getMaxLevel", at = @At("RETURN"), cancellable = true)
    private void apothInf$liftVanillaMaxLevel(CallbackInfoReturnable<Integer> cir) {
        if (!InfiniteConfig.getSafe(InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL)) {
            return; 
        }
        Enchantment self = (Enchantment) (Object) this;
        Holder<Enchantment> holder = MiscUtil.findHolder(Registries.ENCHANTMENT, self);
        if (holder != null && holder.is(EnchantmentTags.CURSE) && !InfiniteConfig.getSafe(InfiniteConfig.ALLOW_HIGH_LEVEL_CURSES)) {
            cir.setReturnValue(1);
            return;
        }
        cir.setReturnValue(Math.min(InfiniteConfig.getSafe(InfiniteConfig.MAX_ENCHANTMENT_LEVEL), 255));
    }
}