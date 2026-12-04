package com.maxwell.apothic_infinite.mixin.spawner;

import dev.shadowsoffire.apothic_spawners.stats.SpawnerStat;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Optional;

@Mixin(targets = "dev.shadowsoffire.apothic_spawners.stats.VanillaStat", remap = false)
public abstract class VanillaStatMixin {

    @ModifyVariable(method = "applyModifier", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private Optional<Integer> apothInf$overrideMin(Optional<Integer> originalMin) {
        ResourceLocation id = ((SpawnerStat<?>) this).getId();
        boolean isDelay = id != null && id.getPath().contains("delay");
        return Optional.of(isDelay ? 1 : 0);
    }

    @ModifyVariable(method = "applyModifier", at = @At("HEAD"), ordinal = 1, argsOnly = true)
    private Optional<Integer> apothInf$overrideMax(Optional<Integer> originalMax) {
        return Optional.of(32767);
    }
}