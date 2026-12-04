package com.maxwell.apothic_infinite.mixin.socket;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.shadowsoffire.apotheosis.Apoth;
import dev.shadowsoffire.placebo.registry.DeferredHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.util.ExtraCodecs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.UnaryOperator;

@Mixin(value = Apoth.Components.class, remap = false)
public class ApothComponentsMixin {

    @WrapOperation(
            method = "<clinit>",
            at = @At(
                    value = "INVOKE",
                    target = "Ldev/shadowsoffire/placebo/registry/DeferredHelper;component(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/core/component/DataComponentType;"
            )
    )
    private static <T> DataComponentType<T> apothInf$expandSocketCodecRange(
            DeferredHelper helper,
            String name,
            UnaryOperator<DataComponentType.Builder<T>> factory,
            Operation<DataComponentType<T>> original
    ) {
        if ("sockets".equals(name)) {
            UnaryOperator<DataComponentType.Builder<T>> expanded = builder -> {
                factory.apply(builder);
                @SuppressWarnings("unchecked")
                DataComponentType.Builder<Integer> intBuilder = (DataComponentType.Builder<Integer>) builder;
                intBuilder.persistent(ExtraCodecs.NON_NEGATIVE_INT);
                return builder;
            };
            return original.call(helper, name, expanded);
        }
        return original.call(helper, name, factory);
    }
}