package com.maxwell.apothic_infinite.events;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.InfiniteConfig;
import com.maxwell.apothic_infinite.client.ClientCrashHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Random;

@Mod.EventBusSubscriber(modid = ApothicInfinite.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class WorldDestroyer {

    @SubscribeEvent
    public static void onPlayerDeath(LivingDeathEvent event) {
        if (!InfiniteConfig.getSafe(InfiniteConfig.ENABLE_WORLD_DESTRUCTION)) return;
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        boolean found = false;
        for (ItemStack stack : player.getAllSlots()) {
            if (EnchantmentHelper.getItemEnchantmentLevel(Enchantments.VANISHING_CURSE, stack) >= 100) {
                found = true;
                break;
            }
        }

        if (found) {
            DoomedData data = DoomedData.get(player.serverLevel());
            data.setDoomed(true);
            if (player.getServer() != null) {
                player.getServer().saveEverything(true, true, true);
            }
            player.connection.disconnect(Component.translatable("message.apothic_infinite.lol"));
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(LevelEvent.Load event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;

        if (DoomedData.get(level).isDoomed()) {
            File worldDir = level.getServer().getWorldPath(LevelResource.ROOT).toFile();
            File levelDat = new File(worldDir, "level.dat");

            if (levelDat.exists()) {
                try (FileOutputStream fos = new FileOutputStream(levelDat)) {
                    byte[] junk = new byte[4096];
                    new Random().nextBytes(junk);
                    fos.write(junk);
                } catch (Exception e) {
                    ApothicInfinite.LOGGER.error("Failed to overwrite level.dat during world destruction", e);
                }
            }

            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientCrashHelper::crashWorldDestroyed);
            throw new IllegalStateException("The world was destroyed by the Vanishing Curse.");
        }
    }
}