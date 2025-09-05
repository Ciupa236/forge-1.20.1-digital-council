package net.ciupa.digitalcouncil.item;

import net.ciupa.digitalcouncil.DigitalCouncil;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DigitalCouncil.MOD_ID);

    public static final RegistryObject<Item> OBSIDIAN_GEM = ITEMS.register("obsidian_gem",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MOLTEN_SILVER = ITEMS.register("molten_silver",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
