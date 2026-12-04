package com.maxwell.apothic_infinite.mixin.enchant;

import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apothic_enchanting.table.ApothEnchantmentMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ApothEnchantmentMenu.class, remap = false)
public class ApothEnchantmentMenuMixin {
    @Inject(method = "isEnchantableEnough", at = @At("RETURN"), cancellable = true)
    private static void apothInf$allowEnchantingEvenIfEnchanted(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (InfiniteConfig.getSafe(InfiniteConfig.ENABLE_INFINITE_ENCHANTING)) {
            cir.setReturnValue(true);
        }
    }
}