package com.blleeach.voidbound;

import net.minecraftforge.fml.common.Mod;

import com.blleeach.voidbound.registry.ModEntities;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(VoidBound.MODID)
public class VoidBound
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "voidbound";

public VoidBound() {
    
    IEventBus modEventBus = FMLJavaModLoadingContext
    .get()
    .getModEventBus();

    ModEntities.ENTITY_TYPES.register(modEventBus);
}

}