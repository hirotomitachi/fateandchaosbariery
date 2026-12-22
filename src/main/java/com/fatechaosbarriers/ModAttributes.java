package com.fatechaosbarriers;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, FateChaosBarriersMod.MODID);

    public static final RegistryObject<Attribute> CZERWONA_BARIERA =
            registerBarrierAttribute("czerwona_bariera");
    public static final RegistryObject<Attribute> ZIELONA_BARIERA =
            registerBarrierAttribute("zielona_bariera");
    public static final RegistryObject<Attribute> ZOLTA_BARIERA =
            registerBarrierAttribute("zolta_bariera");
    public static final RegistryObject<Attribute> NIEBIESKA_BARIERA =
            registerBarrierAttribute("niebieska_bariera");
    public static final RegistryObject<Attribute> FIOLETOWA_BARIERA =
            registerBarrierAttribute("fioletowa_bariera");
    public static final RegistryObject<Attribute> BIALA_BARIERA =
            registerBarrierAttribute("biala_bariera");
    public static final RegistryObject<Attribute> CZARNA_BARIERA =
            registerBarrierAttribute("czarna_bariera");

    private static RegistryObject<Attribute> registerBarrierAttribute(String name) {
        return ATTRIBUTES.register(name,
                () -> new RangedAttribute(
                        "attribute.fatechaosbarriers." + name,
                        0.0D, 0.0D, 1.0D
                ).setSyncable(true));
    }
}
