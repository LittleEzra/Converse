package com.feliscape.converse.registry;

import com.feliscape.converse.Converse;
import com.feliscape.converse.client.screen.DialogueScreen;
import com.feliscape.converse.content.menu.DialogueMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ConverseMenuTypes {

    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, Converse.MOD_ID);

    public static final Supplier<MenuType<DialogueMenu>> DIALOGUE = MENU_TYPES.register("dialogue",
            () -> IMenuTypeExtension.create(DialogueMenu::new));

    public static void register(IEventBus eventBus){
        MENU_TYPES.register(eventBus);
    }

    @EventBusSubscriber(modid = Converse.MOD_ID, value = Dist.CLIENT)
    public static class Screens{
        @SubscribeEvent
        public static void registerMenuScreens(RegisterMenuScreensEvent event)
        {
            event.register(DIALOGUE.get(), DialogueScreen::new);
        }
    }
}
