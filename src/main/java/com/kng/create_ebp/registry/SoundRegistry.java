package com.kng.create_ebp.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SoundRegistry {

    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, "create_ebp");

    public static final DeferredHolder<SoundEvent, SoundEvent> CATALYST_WHISPERS =
            SOUNDS.register("catalyst_whispers",
                    () -> SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath("create_ebp", "catalyst_whispers")));

    public static void register(IEventBus modBus) {
        SOUNDS.register(modBus);
    }
}
