package com.maxwell.apothic_infinite.mixin.loot;

import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apotheosis.Apoth.BuiltInRegs;
import dev.shadowsoffire.apotheosis.Apoth.LootCategories;
import dev.shadowsoffire.apotheosis.Apotheosis;
import dev.shadowsoffire.apotheosis.loot.LootCategory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Objects;

@Mixin(value = LootCategory.class, remap = false)
public class LootCategoryMixin {

    @Inject(method = "forItem", at = @At("RETURN"), cancellable = true)
    private static void apothInf$makeEverythingReforgeable(ItemStack stack, CallbackInfoReturnable<LootCategory> cir) {
        if (cir.getReturnValue() != LootCategories.NONE || stack.isEmpty()) return;
        if (!InfiniteConfig.getSafe(InfiniteConfig.ENABLE_ALL_ITEMS_REFORGE)) return;

        List<LootCategory> pool = apothInf$getEnabledCategories();
        if (!pool.isEmpty()) {
            int hash = Math.abs(stack.getItem().getDescriptionId().hashCode());
            cir.setReturnValue(pool.get(hash % pool.size()));
        }
    }

    @Unique
    private static List<LootCategory> apothInf$getEnabledCategories() {
        return InfiniteConfig.getSafe(InfiniteConfig.REFORGEABLE_CATEGORY_LIST).stream()
                .map(id -> {
                    ResourceLocation loc = id.contains(":") ? ResourceLocation.tryParse(id) : Apotheosis.loc(id);
                    return loc != null ? BuiltInRegs.LOOT_CATEGORY.get(loc) : null;
                })
                .filter(Objects::nonNull)
                .filter(c -> !c.isNone())
                .toList();
    }
}