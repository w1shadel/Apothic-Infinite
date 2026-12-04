package com.maxwell.apothic_infinite.item;

import net.minecraft.ChatFormatting;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.network.chat.Component;

import java.util.List;

public class CurseBreakerItem extends Item {

    public CurseBreakerItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack scroll, Slot slot, ClickAction action, Player player) {
        if (action != ClickAction.SECONDARY || slot.getItem().isEmpty()) {
            return false;
        }

        ItemStack target = slot.getItem();
        ItemEnchantments enchants = EnchantmentHelper.getEnchantmentsForCrafting(target);
        boolean hasCurse = enchants.entrySet().stream()
                .anyMatch(entry -> entry.getKey().is(EnchantmentTags.CURSE));

        if (!hasCurse) {
            return false;
        }

        EnchantmentHelper.updateEnchantments(target, mutable ->
                mutable.removeIf(holder -> holder.is(EnchantmentTags.CURSE))
        );

        if (!player.getAbilities().instabuild) {
            scroll.shrink(1);
        }

        if (!player.level().isClientSide) {
            player.level().playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 0.5F, 1.5F);
        }
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.apothic_infinite.curse_breaker.desc").withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.translatable("tooltip.apothic_infinite.curse_breaker.usage").withStyle(ChatFormatting.GRAY));
    }
}