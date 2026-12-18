package com.jennymod.entity;

import com.jennymod.JennyOfficialHubMain;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, JennyOfficialHubMain.MOD_ID);

    public static final RegistryObject<EntityType<EntityJenny>> JENNY =
        ENTITY_TYPES.register("jenny", () -> EntityType.Builder
            .of(EntityJenny::new, MobCategory.CREATURE)
            .sized(0.6F, 1.8F)
            .build("jenny"));
}
