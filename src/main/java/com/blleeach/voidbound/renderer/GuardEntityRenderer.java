package com.blleeach.voidbound.renderer;

import java.security.Guard;

import com.blleeach.voidbound.VoidBound;
import com.blleeach.voidbound.client.model.GuardEntityModel;
import com.blleeach.voidbound.entity.GuardEntity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GuardEntityRenderer extends MobRenderer<GuardEntity, GuardEntityModel<GuardEntity>> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(VoidBound.MODID, "textures/entity/guard_entity.png");

    public GuardEntityRenderer(EntityRendererProvider.Context context) {
        super(context,
                new GuardEntityModel<>(context.bakeLayer(GuardEntityModel.LAYER_LOCATION)),
                0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(GuardEntity entity) {
        return TEXTURE;
    }
}