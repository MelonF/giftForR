package com.example.client;

import net.minecraft.client.renderer.entity.CatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.resources.Identifier;

public class CustomMobRenderer extends CatRenderer {

    public CustomMobRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public Identifier getTextureLocation(CatRenderState state) {
        return Identifier.fromNamespaceAndPath(
                "rmod", "textures/entity/custom_mob.png"
        );
    }
}