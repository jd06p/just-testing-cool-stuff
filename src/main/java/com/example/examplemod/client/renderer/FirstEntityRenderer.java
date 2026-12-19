package com.example.examplemod.client.renderer;

import com.example.examplemod.client.model.FirstEntityModel;
import com.example.examplemod.entity.custom.FirstEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FirstEntityRenderer
        extends GeoEntityRenderer<FirstEntity> {

    public FirstEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new FirstEntityModel());

        this.shadowRadius = 0.75f;
    }
}