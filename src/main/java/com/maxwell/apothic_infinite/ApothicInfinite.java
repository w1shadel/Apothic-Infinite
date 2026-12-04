package com.maxwell.apothic_infinite;

import com.maxwell.apothic_infinite.init.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ApothicInfinite.MODID)
public class ApothicInfinite {
    public static final String MODID = "apothic_infinite";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    public ApothicInfinite(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.SERVER, InfiniteConfig.SPEC, "apo_inf-server.toml");
    }
}