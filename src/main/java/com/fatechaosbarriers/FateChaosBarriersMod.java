package com.fatechaosbarriers;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FateChaosBarriersMod.MODID)
public class FateChaosBarriersMod {
    public static final String MODID = "fatechaosbarriers";

    public FateChaosBarriersMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modBus);
        ModBlocks.ITEMS.register(modBus);
        ModAttributes.ATTRIBUTES.register(modBus);
    }
}
