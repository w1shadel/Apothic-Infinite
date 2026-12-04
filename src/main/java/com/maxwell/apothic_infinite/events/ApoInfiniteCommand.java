package com.maxwell.apothic_infinite.events;

import com.maxwell.apothic_infinite.ApothicInfinite;
import com.maxwell.apothic_infinite.InfiniteConfig;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ApothicInfinite.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ApoInfiniteCommand {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        dispatcher.register(Commands.literal("apoinf")
                .requires(source -> source.hasPermission(2))
                .then(intOption("max_sockets", InfiniteConfig.MAX_SOCKETS, 1, Integer.MAX_VALUE))
                .then(doubleOption("max_affix_level", InfiniteConfig.MAX_AFFIX_LEVEL, 1.0))
                .then(boolOption("enable_all_items_reforge", InfiniteConfig.ENABLE_ALL_ITEMS_REFORGE))
                .then(intOption("max_enchantment_level", InfiniteConfig.MAX_ENCHANTMENT_LEVEL, 1, 255))
                .then(boolOption("enable_infinite_enchanting", InfiniteConfig.ENABLE_INFINITE_ENCHANTING))
                .then(boolOption("allow_high_level_curses", InfiniteConfig.ALLOW_HIGH_LEVEL_CURSES))
                .then(boolOption("give_config_book_on_join", InfiniteConfig.GIVE_CONFIG_BOOK_ON_JOIN))
                .then(boolOption("enable_world_destruction", InfiniteConfig.ENABLE_WORLD_DESTRUCTION))
                .then(boolOption("enable_unlimited_enchant_level", InfiniteConfig.ENABLE_UNLIMITED_ENCHANT_LEVEL))
                .then(boolOption("force_clamp_existing_enchants", InfiniteConfig.FORCE_CLAMP_EXISTING_ENCHANTS))
        );
    }

    private static LiteralArgumentBuilder<CommandSourceStack> intOption(String name, ForgeConfigSpec.IntValue config, int min, int max) {
        return Commands.literal(name)
                .then(Commands.argument("value", IntegerArgumentType.integer(min, max))
                        .executes(ctx -> {
                            int val = IntegerArgumentType.getInteger(ctx, "value");
                            config.set(val);
                            InfiniteConfig.SPEC.save();
                            ctx.getSource().sendSuccess(() -> Component.translatable("message.apothic_infinite.config_changed", name, val), true);
                            return 1;
                        }));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> doubleOption(String name, ForgeConfigSpec.DoubleValue config, double min) {
        return Commands.literal(name)
                .then(Commands.argument("value", DoubleArgumentType.doubleArg(min))
                        .executes(ctx -> {
                            double val = DoubleArgumentType.getDouble(ctx, "value");
                            config.set(val);
                            InfiniteConfig.SPEC.save();
                            ctx.getSource().sendSuccess(() -> Component.translatable("message.apothic_infinite.config_changed", name, val), true);
                            return 1;
                        }));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> boolOption(String name, ForgeConfigSpec.BooleanValue config) {
        return Commands.literal(name)
                .then(Commands.argument("value", BoolArgumentType.bool())
                        .executes(ctx -> {
                            boolean val = BoolArgumentType.getBool(ctx, "value");
                            config.set(val);
                            InfiniteConfig.SPEC.save();
                            ctx.getSource().sendSuccess(() -> Component.translatable("message.apothic_infinite.config_changed", name, val), true);
                            return 1;
                        }));
    }
}