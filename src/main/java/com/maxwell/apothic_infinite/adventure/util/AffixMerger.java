package com.maxwell.apothic_infinite.adventure.util;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apotheosis.adventure.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.adventure.affix.AffixInstance;
import dev.shadowsoffire.apotheosis.adventure.loot.LootRarity;
import dev.shadowsoffire.apotheosis.adventure.socket.SocketHelper;
import dev.shadowsoffire.placebo.cap.InternalItemHandler;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.HashMap;

public class AffixMerger {

    public static void applyInfiniteReforge(ItemStack input, InternalItemHandler choicesInv, long baseSeed) {
        if (input == null || input.isEmpty()) return;

        int maxSockets = InfiniteConfig.getSafe(InfiniteConfig.MAX_SOCKETS);
        int inputSockets = SocketHelper.getSockets(input);

        for (int i = 0; i < 3; i++) {
            ItemStack output = choicesInv.getStackInSlot(i);
            if (!output.isEmpty() && output.hasTag()) {
                int totalSockets = inputSockets + SocketHelper.getSockets(output);
                SocketHelper.setSockets(output, Math.min(maxSockets, totalSockets));
                mergeAffixes(input, output, baseSeed + i);
            }
        }
    }

    public static void mergeAffixes(ItemStack input, ItemStack output, long rand) {
        if (input == null || output == null || input.isEmpty() || output.isEmpty()) return;
        try {
            if (input.is(Items.SPAWNER) && input.hasTag() && input.getTag().contains("BlockEntityTag")) {
                output.getOrCreateTag().put("BlockEntityTag", input.getTag().getCompound("BlockEntityTag").copy());
            }

            float maxLevel = InfiniteConfig.getSafe(InfiniteConfig.MAX_AFFIX_LEVEL).floatValue();
            var oldMap = AffixHelper.getAffixes(input);
            var newMap = AffixHelper.getAffixes(output);
            var merged = new HashMap<>(oldMap);

            newMap.forEach((holder, newInst) -> {
                if (holder != null && holder.isBound()) {
                    merged.compute(holder, (h, oldInst) -> {
                        if (oldInst == null) return newInst;
                        float combinedLevel = Math.min(oldInst.level() + newInst.level(), maxLevel);
                        return new AffixInstance(h, output, newInst.rarity(), combinedLevel);
                    });
                }
            });

            LootRarity rarity = AffixHelper.getRarity(output).getOptional()
                    .orElse(AffixHelper.getRarity(input).getOptional().orElse(null));
            if (rarity != null) {
                AffixHelper.setRarity(output, rarity);
            }
            AffixHelper.setAffixes(output, merged);
            NameBuilder.buildAndApplyInfiniteName(output, rarity, rand);
        } catch (Exception e) {
            ApothicInfinite.LOGGER.error("Failed to merge affixes for item {}", output.getItem(), e);
        }
    }
}