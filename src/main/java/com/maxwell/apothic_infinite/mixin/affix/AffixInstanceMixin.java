package com.maxwell.apothic_infinite.mixin.affix;

import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apotheosis.adventure.affix.AffixInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = AffixInstance.class, remap = false)
public class AffixInstanceMixin {
    @ModifyConstant(method = "withNewLevel", constant = @Constant(floatValue = 1.0F))
    private float apothInf$liftInternalLevelClamp(float original) {
        return InfiniteConfig.getSafe(InfiniteConfig.MAX_AFFIX_LEVEL).floatValue();
    }
}