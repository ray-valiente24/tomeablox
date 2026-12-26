package com.tomea.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class TomeabloxCommands {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext registryAccess, Commands.CommandSelection environment) {
        dispatcher.register(Commands.literal("tomeablox")
                // Runs when typing just "/tomeablox"
                .executes(TomeabloxCommands::executeBase)
                // Runs when typing "/tomeablox info"
                .then(Commands.literal("info")
                        .executes(TomeabloxCommands::executeInfo)
                )
        );
    }

    private static int executeBase(CommandContext<CommandSourceStack> context) {
        // The boolean at the end (false) prevents broadcasting this message to other server ops
        context.getSource().sendSuccess(() -> Component.literal("Tomeablox is active! Try /tomeablox info"), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int executeInfo(CommandContext<CommandSourceStack> context) {
        context.getSource().sendSuccess(() -> Component.literal("Tomeablox Mod v1.0 - Custom items & mechanics loaded."), false);
        return Command.SINGLE_SUCCESS;
    }
}
