package com.maxwell.apothic_infinite.events;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.InfiniteConfig;
import com.maxwell.apothic_infinite.adventure.enchant.EnchantLimitHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ApothicInfinite.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EnchantClampHandler {

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        clampPlayerInventory(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Player player = event.player;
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