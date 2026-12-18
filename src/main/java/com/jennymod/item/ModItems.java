package com.jennymod.item;

import com.jennymod.JennyOfficialHubMain;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, JennyOfficialHubMain.MOD_ID);

    public static final RegistryObject<Item> GIFT_BOX = ITEMS.register("gift_box",
        () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> JENNY_SPAWN_EGG = ITEMS.register("jenny_spawn_egg",
        () -> new Item(new Item.Properties()));
}
