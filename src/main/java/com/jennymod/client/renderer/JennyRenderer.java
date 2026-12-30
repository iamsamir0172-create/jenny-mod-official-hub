package com.jennymod.client.renderer;

import com.jennymod.entity.EntityJenny;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class JennyRenderer extends MobRenderer<EntityJenny, JennyModel<EntityJenny>> {
    
    private static final ResourceLocation TEXTURE = 
        new ResourceLocation("jenny_mod_complete", "textures/entity/jenny.png");

    public JennyRenderer(EntityRendererProvider.Context context) {
        super(context, new JennyModel<>(context.bakeLayer(JennyModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityJenny entity) {
        return TEXTURE;
    }
}
