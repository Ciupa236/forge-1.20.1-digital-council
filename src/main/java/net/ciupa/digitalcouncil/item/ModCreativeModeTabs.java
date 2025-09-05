package net.ciupa.digitalcouncil.item;

import net.ciupa.digitalcouncil.DigitalCouncil;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DigitalCouncil.MOD_ID);

    public static final RegistryObject<CreativeModeTab> DIGITAL_COUNCIL_TAB = CREATIVE_MODE_TABS.register("digital_council_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.OBSIDIAN_GEM.get()))
                    .title(Component.translatable("creativetab.digital_council_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.OBSIDIAN_GEM.get());
                        pOutput.accept(ModItems.MOLTEN_SILVER.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
