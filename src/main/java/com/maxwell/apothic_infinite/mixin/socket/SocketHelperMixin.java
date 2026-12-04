package com.maxwell.apothic_infinite.mixin.socket;

import com.maxwell.apothic_infinite.InfiniteConfig;
import dev.shadowsoffire.apotheosis.socket.SocketHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = SocketHelper.class, remap = false)
public class SocketHelperMixin {
    @ModifyConstant(method = "setSockets", constant = @Constant(intValue = 16))
    private static int apothInf$expandMaxSockets(int original) {
        return InfiniteConfig.getSafe(InfiniteConfig.MAX_SOCKETS);
    }
}