package com.maxwell.apothic_infinite.mixin.loot;

import com.maxwell.apothic_infinite.adventure.util.NameBuilder;
import dev.shadowsoffire.apotheosis.loot.LootCategory;
import dev.shadowsoffire.apotheosis.loot.LootController;
import dev.shadowsoffire.apotheosis.loot.LootRarity;
import dev.shadowsoffire.apotheosis.tiers.GenContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LootController.class, remap = false)
public class LootControllerMixin {
    @Inject(
            method = "createLootItem(Lnet/minecraft/world/item/ItemStack;Ldev/shadowsoffire/apotheosis/loot/LootCategory;Ldev/shadowsoffire/apotheosis/loot/LootRarity;Ldev/shadowsoffire/apotheosis/tiers/GenContext;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("RETURN")
    )
    private static void apothInf$injectInfinitePrefixes(ItemStack stack, LootCategory cat, LootRarity rarity, GenContext ctx, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack resultStack = cir.getReturnValue();
        if (resultStack != null && !resultStack.isEmpty()) {
            long seed = ctx.rand().nextLong();
            NameBuilder.buildAndApplyInfiniteName(resultStack, rarity, seed != 0 ? seed : System.currentTimeMillis());
        }
    }
}