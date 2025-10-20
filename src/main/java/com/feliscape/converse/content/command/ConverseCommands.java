package com.feliscape.converse.content.command;

import com.feliscape.converse.Converse;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = Converse.MOD_ID)
public class ConverseCommands {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event){
        DialogueCommand.register(event.getDispatcher());
    }
}
