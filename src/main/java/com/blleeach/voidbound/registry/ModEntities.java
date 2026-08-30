package com.blleeach.voidbound.registry;

import com.blleeach.voidbound.VoidBound;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
// import net.minecraftforge.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.blleeach.voidbound.entity.GuardEntity;
public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(
                    ForgeRegistries.ENTITY_TYPES,
                    VoidBound.MODID
            );


    public static final RegistryObject<EntityType<GuardEntity>> GUARD =
            ENTITY_TYPES.register(
                    "guard",
                    () -> EntityType.Builder
                            .of(GuardEntity::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .build("guard")
            );

        
        }