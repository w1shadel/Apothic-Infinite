package com.maxwell.apothic_infinite.mixin.client;

import com.maxwell.apothic_infinite.adventure.client.GemGroupEntry;
import com.maxwell.apothic_infinite.adventure.client.GemTooltipRenderer;
import com.maxwell.apothic_infinite.adventure.client.GemTypeKey;
import dev.shadowsoffire.apotheosis.adventure.client.SocketTooltipRenderer;
import dev.shadowsoffire.apotheosis.adventure.socket.gem.GemInstance;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.*;

@Mixin(value = SocketTooltipRenderer.class, priority = Integer.MAX_VALUE)
public abstract class SocketTooltipGroupingMixin {
    @Shadow(remap = false)
    @Final
    private int spacing;

    @Unique
    private List<GemGroupEntry> apothInf$entries;
    @Unique
    private boolean apothInf$isGrouped = false;

    @Inject(method = "<init>", at = @At("RETURN"), remap = false)
    private void apothInf$onInit(SocketTooltipRenderer.SocketComponent comp, CallbackInfo ci) {
        try {
            if (comp == null || comp.gems() == null || comp.gems().gems() == null || comp.gems().size() < 4) {
                return;
            }
            this.apothInf$entries = new ArrayList<>();
            Map<GemTypeKey, Integer> counts = new LinkedHashMap<>();
            Map<GemTypeKey, GemInstance> examples = new HashMap<>();

            for (GemInstance inst : comp.gems().gems()) {
                GemTypeKey key;
                if (!inst.isValid() || inst.gem() == null || !inst.gem().isBound() || inst.rarity() == null || !inst.rarity().isBound()) {
                    key = new GemTypeKey(null, null);
                } else {
                    key = new GemTypeKey(inst.gem().get(), inst.rarity().get());
                }
                counts.put(key, counts.getOrDefault(key, 0) + 1);
                examples.putIfAbsent(key, inst);
            }

            counts.forEach((k, v) -> this.apothInf$entries.add(new GemGroupEntry(examples.get(k), v)));
            this.apothInf$isGrouped = true;
        } catch (Throwable t) {
            this.apothInf$isGrouped = false;
        }
    }

    @Inject(method = "getHeight", at = @At("RETURN"), cancellable = true, require = 0)
    private void apothInf$modifyHeight(CallbackInfoReturnable<Integer> cir) {
        if (this.apothInf$isGrouped && this.apothInf$entries != null) {
            cir.setReturnValue(this.spacing * this.apothInf$entries.size());
        }
    }

    @Inject(method = "renderImage", at = @At("HEAD"), cancellable = true, require = 0)
    private void apothInf$renderImage(Font font, int x, int y, GuiGraphics gfx, CallbackInfo ci) {
        if (this.apothInf$isGrouped && this.apothInf$entries != null) {
            ci.cancel();
            GemTooltipRenderer.render(this.apothInf$entries, this.spacing, x, y, gfx);
        }
    }

    @Inject(method = "renderText", at = @At("HEAD"), cancellable = true, require = 0)
    private void apothInf$renderText(Font font, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource buffer, CallbackInfo ci) {
        if (this.apothInf$isGrouped && this.apothInf$entries != null) {
            ci.cancel();
            GemTooltipRenderer.renderText(this.apothInf$entries, this.spacing, x, y, matrix, buffer, font);
        }
    }
}