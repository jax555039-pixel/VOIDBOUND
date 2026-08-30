package com.blleeach.voidbound.registry;

import com.blleeach.voidbound.VoidBound;
import com.blleeach.voidbound.entity.GuardEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = VoidBound.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModAttributes {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {

        event.put(
                ModEntities.GUARD.get(),
                GuardEntity.createAttributes().build()
        );
    }
}