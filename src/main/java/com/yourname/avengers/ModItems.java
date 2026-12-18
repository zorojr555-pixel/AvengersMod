package com.yourname.avengers;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, "avengers");

    public static final RegistryObject<Item> MARK85 =
        ITEMS.register("mark85", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MJOLNIR =
        ITEMS.register("mjolnir", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CAP_SHIELD =
        ITEMS.register("cap_shield", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> STORMBREAKER =
        ITEMS.register("stormbreaker", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> INFINITY_GAUNTLET =
        ITEMS.register("infinity_gauntlet", () -> new Item(new Item.Properties().stacksTo(1)));
}