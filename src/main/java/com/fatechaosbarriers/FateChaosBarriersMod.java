package com.fatechaosbarriers;

import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FateChaosBarriersMod.MODID)
@Mod.EventBusSubscriber(modid = FateChaosBarriersMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FateChaosBarriersMod {
    public static final String MODID = "fatechaosbarriers";

    public FateChaosBarriersMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modBus);
        ModBlocks.ITEMS.register(modBus);
        ModAttributes.ATTRIBUTES.register(modBus);
    }

    @SubscribeEvent
    public static void onAttributeModification(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, ModAttributes.CZERWONA_BARIERA.get());
        event.add(EntityType.PLAYER, ModAttributes.ZIELONA_BARIERA.get());
        event.add(EntityType.PLAYER, ModAttributes.ZOLTA_BARIERA.get());
        event.add(EntityType.PLAYER, ModAttributes.NIEBIESKA_BARIERA.get());
        event.add(EntityType.PLAYER, ModAttributes.FIOLETOWA_BARIERA.get());
        event.add(EntityType.PLAYER, ModAttributes.BIALA_BARIERA.get());
        event.add(EntityType.PLAYER, ModAttributes.CZARNA_BARIERA.get());
    }
}
