package com.kng.create_ebp.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ClientConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue CATALYST_SOUNDS = BUILDER
            .comment("Catalyst sounds enabled: ")
            .define("catalystSoundsEnable", true);

    public static final ModConfigSpec.DoubleValue SOUND_VOLUME = BUILDER
            .comment("Catalyst sound volume: ")
            .defineInRange("catalystSoundVolume", 1.0, 0.0, 2.0);

    public static final ModConfigSpec.BooleanValue CATALYST_PARTICLES = BUILDER
            .comment("Catalyst particles: ")
            .define("catalystParticles", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
