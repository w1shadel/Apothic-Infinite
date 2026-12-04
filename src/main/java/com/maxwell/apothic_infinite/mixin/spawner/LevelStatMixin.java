package com.maxwell.apothic_infinite.mixin.spawner;

import dev.shadowsoffire.apothic_spawners.stats.LevelStat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Optional;

@Mixin(value = LevelStat.class, remap = false)
public abstract class LevelStatMixin {

    @ModifyVariable(method = "applyModifier", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private Optional<Integer> apothInf$overrideMin(Optional<Integer> originalMin) {
        return Optional.of(0);
    }

    @ModifyVariable(method = "applyModifier", at = @At("HEAD"), ordinal = 1, argsOnly = true)
    private Optional<Integer> apothInf$overrideMax(Optional<Integer> originalMax) {
        // ※エコーはモブ1体倒すごとにドロップ処理が回数分ループするため、上げすぎると重くなる点だけご注意ください
        return Optional.of(32767);
    }
}