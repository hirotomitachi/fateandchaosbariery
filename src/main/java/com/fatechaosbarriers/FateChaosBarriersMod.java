package com.fatechaosbarriers;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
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
    public static void onAttributeCreation(EntityAttributeCreationEvent event) {
        event.put(EntityType.PLAYER, Player.createAttributes()
                .add(ModAttributes.CZERWONA_BARIERA.get(), 0.0D)
                .add(ModAttributes.ZIELONA_BARIERA.get(), 0.0D)
                .add(ModAttributes.ZOLTA_BARIERA.get(), 0.0D)
                .add(ModAttributes.NIEBIESKA_BARIERA.get(), 0.0D)
                .add(ModAttributes.FIOLETOWA_BARIERA.get(), 0.0D)
                .add(ModAttributes.BIALA_BARIERA.get(), 0.0D)
                .add(ModAttributes.CZARNA_BARIERA.get(), 0.0D)
                .build());
    }
}
