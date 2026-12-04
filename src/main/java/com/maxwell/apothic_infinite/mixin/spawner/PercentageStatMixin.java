package com.maxwell.apothic_infinite.mixin.spawner;

import dev.shadowsoffire.apothic_spawners.stats.PercentageStat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Optional;

@Mixin(value = PercentageStat.class, remap = false)
public abstract class PercentageStatMixin {

    @ModifyConstant(method = "getValueCodec", constant = @Constant(floatValue = -1.0F))
    private float apothInf$liftCodecMin(float original) {
        return -10000.0F;
    }

    @ModifyConstant(method = "getValueCodec", constant = @Constant(floatValue = 1.0F))
    private float apothInf$liftCodecMax(float original) {
        return 10000.0F;
    }

    @ModifyVariable(method = "applyModifier", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private Optional<Float> apothInf$overrideMin(Optional<Float> originalMin) {
        // ※0.0F にするとスポーンした瞬間 HP0 で即死するようになります（生存させたい場合は 0.01F 推奨）
        return Optional.of(0.0F);
    }

    @ModifyVariable(method = "applyModifier", at = @At("HEAD"), ordinal = 1, argsOnly = true)
    private Optional<Float> apothInf$overrideMax(Optional<Float> originalMax) {
        return Optional.of(10000.0F);
    }
}