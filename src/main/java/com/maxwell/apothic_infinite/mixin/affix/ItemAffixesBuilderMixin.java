package com.maxwell.apothic_infinite.mixin.affix;

import dev.shadowsoffire.apotheosis.affix.ItemAffixes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = ItemAffixes.Builder.class, remap = false)
public class ItemAffixesBuilderMixin {
    @ModifyConstant(method = {"put", "upgrade"}, constant = @Constant(floatValue = 2.0F))
    private float apothInf$liftBuilderCap(float original) {
        return Float.MAX_VALUE;
    }
}