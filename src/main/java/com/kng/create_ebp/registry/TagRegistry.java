package com.kng.create_ebp.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public final class TagRegistry {
    public static final TagKey<Fluid> HAUNTING_MEDIUM = TagKey.create(Registries.FLUID,
            ResourceLocation.fromNamespaceAndPath("create_ebp", "catalyst_media/haunting"));
}
