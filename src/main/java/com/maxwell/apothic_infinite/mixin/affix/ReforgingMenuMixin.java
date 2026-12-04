package com.maxwell.apothic_infinite.mixin.affix;

import com.maxwell.apothic_infinite.adventure.util.AffixMerger;
import dev.shadowsoffire.apotheosis.adventure.affix.reforging.ReforgingMenu;
import dev.shadowsoffire.placebo.cap.InternalItemHandler;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ReforgingMenu.class)
public abstract class ReforgingMenuMixin {
    @Shadow(remap = false)
    protected InternalItemHandler itemInv;
    @Shadow(remap = false)
    protected InternalItemHandler choicesInv;
    @Shadow(remap = false)
    @Final
    protected RandomSource random;

    @Inject(method = "slotsChanged", at = @At("TAIL"))
    private void apothInf$onSlotsChanged(Container container, CallbackInfo ci) {
        AffixMerger.applyInfiniteReforge(this.itemInv.getStackInSlot(0), this.choicesInv, this.random.nextLong());
    }
}