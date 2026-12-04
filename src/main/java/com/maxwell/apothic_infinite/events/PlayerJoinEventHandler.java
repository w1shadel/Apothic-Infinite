package com.maxwell.apothic_infinite.events;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.InfiniteConfig;
import com.maxwell.apothic_infinite.init.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = ApothicInfinite.MODID)
public class PlayerJoinEventHandler {

    private static final String GIVEN_CHECKER_KEY = "apothic_infinite.given_config_checker";

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!InfiniteConfig.getSafe(InfiniteConfig.GIVE_CONFIG_BOOK_ON_JOIN)) {
            return;
        }
        Player player = event.getEntity();
        if (player.level().isClientSide) {
            return;
        }

        CompoundTag persistentData = player.getPersistentData();
        CompoundTag neoForgeData = persistentData.getCompound(Player.PERSISTED_NBT_TAG);
        if (!neoForgeData.getBoolean(GIVEN_CHECKER_KEY)) {
            ItemStack stack = new ItemStack(ModItems.CONFIG_CHECKER.get());
            if (!player.getInventory().add(stack)) {
                player.drop(stack, false);
            }
            neoForgeData.putBoolean(GIVEN_CHECKER_KEY, true);
            persistentData.put(Player.PERSISTED_NBT_TAG, neoForgeData);
        }
    }
}