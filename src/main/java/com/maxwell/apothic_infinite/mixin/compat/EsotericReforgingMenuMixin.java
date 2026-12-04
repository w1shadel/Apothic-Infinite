package com.maxwell.apothic_infinite.mixin.compat;

import com.maxwell.apothic_infinite.adventure.util.AffixMerger;
import dev.shadowsoffire.placebo.cap.InternalItemHandler;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.mira.esotericreforging.screen.EsotericReforgingMenu", remap = false)
public abstract class EsotericReforgingMenuMixin {
    @Shadow
    protected InternalItemHandler itemInv;
    @Shadow
    protected InternalItemHandler choicesInv;
    @Shadow
    @Final
    protected RandomSource random;

    @Dynamic
    @Inject(method = {"m_6199_", "slotsChanged"}, at = @At("TAIL"), remap = false)
    private void apothInf$onEsotericSlotsChanged(Container container, CallbackInfo ci) {
        AffixMerger.applyInfiniteReforge(this.itemInv.getStackInSlot(0), this.choicesInv, this.random.nextLong());
    }
}