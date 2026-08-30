package com.blleeach.voidbound.client;

import com.blleeach.voidbound.VoidBound;

import com.blleeach.voidbound.client.model.GuardEntityModel;

import com.blleeach.voidbound.registry.ModEntities;

import com.blleeach.voidbound.renderer.GuardEntityRenderer;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = VoidBound.MODID,
    bus = Mod.EventBusSubscriber.Bus.MOD,
    value = Dist.CLIENT
)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {

        event.registerEntityRenderer(
            ModEntities.GUARD.get(),
            GuardEntityRenderer::new
        );
    }





    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {

        event.registerLayerDefinition(
            GuardEntityModel.LAYER_LOCATION,
            GuardEntityModel::createBodyLayer
        );
    }
}