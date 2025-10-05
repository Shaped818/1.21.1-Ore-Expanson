package net.shaped818.oreexpanson.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.shaped818.oreexpanson.OreExpanson;
import net.shaped818.oreexpanson.item.custom.ChiselItem;
import net.shaped818.oreexpanson.item.custom.FuelItem;
import net.shaped818.oreexpanson.item.custom.SledgeItem;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, OreExpanson.MOD_ID);

    public static final RegistryObject<Item> TITANIUM_INGOT = ITEMS.register("titanium_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_TITANIUM = ITEMS.register("raw_titanium",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CHISEL = ITEMS.register("chisel",
            () -> new ChiselItem(new Item.Properties().durability(150)));
    public static final RegistryObject<Item> SLEDGE = ITEMS.register("sledge",
            () -> new SledgeItem(new Item.Properties().durability(260)));

    public static final RegistryObject<Item> CANNED_TITANIUMAPPLE = ITEMS.register("canned_titaniumapple",
            ()-> new Item(new Item.Properties().food(ModFoodProperties.CANNED_TITANIUMAPPLE)));

    public static final RegistryObject<Item> COMPRESSED_COAL = ITEMS.register("compressed_coal",
            ()-> new FuelItem(new Item.Properties(),32000));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
