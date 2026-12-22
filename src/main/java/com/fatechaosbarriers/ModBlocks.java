package com.fatechaosbarriers;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, FateChaosBarriersMod.MODID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FateChaosBarriersMod.MODID);

    public static final RegistryObject<Block> CZERWONA_BARIERA =
            registerBarrier("czerwona_bariera", ModAttributes.CZERWONA_BARIERA, MapColor.COLOR_RED);
    public static final RegistryObject<Block> ZIELONA_BARIERA =
            registerBarrier("zielona_bariera", ModAttributes.ZIELONA_BARIERA, MapColor.COLOR_GREEN);
    public static final RegistryObject<Block> ZOLTA_BARIERA =
            registerBarrier("zolta_bariera", ModAttributes.ZOLTA_BARIERA, MapColor.COLOR_YELLOW);
    public static final RegistryObject<Block> NIEBIESKA_BARIERA =
            registerBarrier("niebieska_bariera", ModAttributes.NIEBIESKA_BARIERA, MapColor.COLOR_BLUE);
    public static final RegistryObject<Block> FIOLETOWA_BARIERA =
            registerBarrier("fioletowa_bariera", ModAttributes.FIOLETOWA_BARIERA, MapColor.COLOR_PURPLE);
    public static final RegistryObject<Block> BIALA_BARIERA =
            registerBarrier("biala_bariera", ModAttributes.BIALA_BARIERA, MapColor.SNOW);
    public static final RegistryObject<Block> CZARNA_BARIERA =
            registerBarrier("czarna_bariera", ModAttributes.CZARNA_BARIERA, MapColor.COLOR_BLACK);

    private static RegistryObject<Block> registerBarrier(String name,
                                                         RegistryObject<? extends net.minecraft.world.entity.ai.attributes.Attribute> attribute,
                                                         MapColor mapColor) {
        RegistryObject<Block> block = BLOCKS.register(name,
                () -> new BarrierBlock(BlockBehaviour.Properties.of()
                        .mapColor(mapColor)
                        .strength(-1.0F, 3600000.0F) // niezniszczalny jak bedrock
                        .noOcclusion()
                        .isViewBlocking((state, level, pos) -> false)
                        .isSuffocating((state, level, pos) -> false) // brak obrażeń od uduszenia
                , attribute));
        ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
}
