package com.maxwell.apothic_infinite.adventure.util;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apotheosis.Apoth.Components;
import dev.shadowsoffire.apotheosis.affix.Affix;
import dev.shadowsoffire.apotheosis.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.affix.ItemAffixes;
import dev.shadowsoffire.apotheosis.loot.LootRarity;
import dev.shadowsoffire.apotheosis.socket.SocketHelper;
import dev.shadowsoffire.placebo.cap.InternalItemHandler;
import dev.shadowsoffire.placebo.reload.DynamicHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AffixMerger {

    public static void applyInfiniteReforge(ItemStack input, InternalItemHandler choicesInv, long baseSeed) {
        if (input == null || input.isEmpty()) return;

        int maxSockets = InfiniteConfig.getSafe(InfiniteConfig.MAX_SOCKETS);
        int inputSockets = SocketHelper.getSockets(input);

        for (int i = 0; i < 3; i++) {
            ItemStack output = choicesInv.getStackInSlot(i);
            if (!output.isEmpty() && (output.has(Components.AFFIXES) || output.has(Components.RARITY) || output.has(Components.SOCKETS))) {
                int totalSockets = inputSockets + SocketHelper.getSockets(output);
                SocketHelper.setSockets(output, Math.min(maxSockets, totalSockets));
                mergeAffixes(input, output, baseSeed + i);
            }
        }
    }

    public static void mergeAffixes(ItemStack input, ItemStack output, long rand) {
        if (input == null || output == null || input.isEmpty() || output.isEmpty()) return;
        try {
            if (input.is(Items.SPAWNER) && input.has(DataComponents.BLOCK_ENTITY_DATA)) {
                output.set(DataComponents.BLOCK_ENTITY_DATA, input.get(DataComponents.BLOCK_ENTITY_DATA));
            }

            float maxLevel = InfiniteConfig.getSafe(InfiniteConfig.MAX_AFFIX_LEVEL).floatValue();
            ItemAffixes oldAffixes = input.getOrDefault(Components.AFFIXES, ItemAffixes.EMPTY);
            ItemAffixes newAffixes = output.getOrDefault(Components.AFFIXES, ItemAffixes.EMPTY);

            ItemAffixes.Builder builder = oldAffixes.toBuilder();
            for (DynamicHolder<Affix> holder : newAffixes.keySet()) {
                if (holder != null && holder.isBound()) {
                    float oldLevel = oldAffixes.keySet().contains(holder) ? oldAffixes.getLevel(holder) : 0.0F;
                    float combinedLevel = Math.min(oldLevel + newAffixes.getLevel(holder), maxLevel);
                    builder.put(holder, combinedLevel);
                }
            }

            DynamicHolder<LootRarity> rarityHolder = AffixHelper.getRarity(output);
            if (!rarityHolder.isBound()) {
                rarityHolder = AffixHelper.getRarity(input);
            }
            LootRarity rarity = rarityHolder.isBound() ? rarityHolder.get() : null;

            if (rarity != null) {
                AffixHelper.setRarity(output, rarity);
            }
            AffixHelper.setAffixes(output, builder.build());
            NameBuilder.buildAndApplyInfiniteName(output, rarity, rand);
        } catch (Exception e) {
            ApothicInfinite.LOGGER.error("Failed to merge affixes for item {}", output.getItem(), e);
        }
    }
}