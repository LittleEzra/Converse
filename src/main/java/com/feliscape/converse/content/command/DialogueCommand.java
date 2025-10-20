package com.feliscape.converse.content.command;

import com.feliscape.converse.content.menu.DialogueMenu;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

public class DialogueCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher){
        LiteralCommandNode<CommandSourceStack> literalcommandnode = dispatcher
                .register(
                        literal("dialogue")
                                .then(argument("targets", EntityArgument.players())
                                        .then(literal("empty")
                                                .executes(context ->
                                                        showEmptyDialogue(context.getSource(), EntityArgument.getPlayers(context, "targets"))
                                                )
                                        )
                                )
                );
    }

    private static int showEmptyDialogue(CommandSourceStack source, Collection<ServerPlayer> targets){
        for (ServerPlayer serverplayer : targets) {
            serverplayer.openMenu(EmptyDialogueProvider.INSTANCE, b -> b.writeInt(-1));
        }
        if (targets.size() == 1) {
            source.sendSuccess(
                    () -> Component.translatable(
                            "commands.converse.dialogue.empty.success.single", targets.iterator().next().getDisplayName()
                    ),
                    true
            );
        } else {
            source.sendSuccess(
                    () -> Component.translatable("commands.converse.dialogue.empty.success.multiple", targets.size()), true
            );
        }

        return targets.size();
    }

    private static class EmptyDialogueProvider implements MenuProvider {
        public static final EmptyDialogueProvider INSTANCE = new EmptyDialogueProvider();

        @Override
        public Component getDisplayName() {
            return Component.empty();
        }

        @Override
        public @Nullable AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
            return new DialogueMenu(id, inventory, (Entity) null);
        }
    }
}
