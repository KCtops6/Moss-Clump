package me.kctops6.mossclump;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, "mossclump");

    public static final RegistryObject<Item> MOSS_CLUMP = ITEMS.register("moss_clump",
            () -> new Item(new Item.Properties()));
}