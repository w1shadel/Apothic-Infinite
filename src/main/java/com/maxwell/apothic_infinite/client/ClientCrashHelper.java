package com.maxwell.apothic_infinite.client;

import net.minecraft.CrashReport;
import net.minecraft.client.Minecraft;

public class ClientCrashHelper {
    public static void crashWorldDestroyed() {
        Minecraft.getInstance().delayCrash(new CrashReport(
                "The world was destroyed by the Vanishing Curse.",
                new RuntimeException("World Corrupted")
        ));
    }
}