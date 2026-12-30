package com.jennymod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class ModConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue ENABLE_AI;
    public static final ForgeConfigSpec.IntValue SPAWN_RATE;

    static {
        BUILDER.push("General Settings");
        ENABLE_AI = BUILDER.comment("Enable advanced AI behavior").define("enable_ai", true);
        SPAWN_RATE = BUILDER.comment("NPC spawn rate").defineInRange("spawn_rate", 10, 1, 100);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
