package com.feliscape.converse.registry;

import com.feliscape.converse.Converse;
import com.feliscape.converse.util.ConverseStreamCodecs;
import net.minecraft.util.Unit;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ConverseDataAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Converse.MOD_ID);

    public static final Supplier<AttachmentType<Unit>> DIALOGUE_LOCK = ATTACHMENT_TYPES.register("dialogue_lock",
            () -> AttachmentType.builder(() -> Unit.INSTANCE).sync(ConverseStreamCodecs.UNIT).build());

    public static void register(IEventBus eventBus){
        ATTACHMENT_TYPES.register(eventBus);
    }
}
