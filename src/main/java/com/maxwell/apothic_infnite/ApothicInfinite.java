package com.maxwell.apothic_infnite;

import com.maxwell.apothic_infnite.init.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(ApothicInfinite.MODID)
public class ApothicInfinite {
    public static final String MODID = "apothic_infnite";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ApothicInfinite(FMLJavaModLoadingContext context) {
        ModItems.ITEMS.register(context.getModEventBus());
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, InfiniteConfig.SPEC, "apo_inf-server.toml");
    }
}