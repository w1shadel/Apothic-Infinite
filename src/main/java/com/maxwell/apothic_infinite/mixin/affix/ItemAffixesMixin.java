package com.maxwell.apothic_infinite.mixin.affix;

import dev.shadowsoffire.apotheosis.affix.ItemAffixes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = ItemAffixes.class, remap = false)
public class ItemAffixesMixin {
    @ModifyConstant(method = {"<init>", "<clinit>"}, constant = @Constant(floatValue = 2.0F))
    private static float apothInf$liftAffixLevelCap(float original) {
        return Float.MAX_VALUE;
    }
}