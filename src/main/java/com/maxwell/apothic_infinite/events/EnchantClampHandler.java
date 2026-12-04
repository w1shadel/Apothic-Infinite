package com.maxwell.apothic_infinite.events;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.InfiniteConfig;
import com.maxwell.apothic_infinite.adventure.enchant.EnchantLimitHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = ApothicInfinite.MODID)
public class EnchantClampHandler {

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        clampPlayerInventory(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (!player.level().isClientSide && player.tickCount % 20 == 0) {
            clampPlayerInventory(player);
        }
    }

    private static void clampPlayerInventory(Player player) {
        if (!InfiniteConfig.getSafe(InfiniteConfig.FORCE_CLAMP_EXISTING_ENCHANTS)) {
            return;
        }
        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            EnchantLimitHelper.clampItemEnchantments(inv.getItem(i));
        }
    }
}