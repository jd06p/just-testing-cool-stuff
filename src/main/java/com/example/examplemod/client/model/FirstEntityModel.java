package com.example.examplemod.client.model;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.entity.custom.FirstEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FirstEntityModel extends GeoModel<FirstEntity> {

    @Override
    public ResourceLocation getModelResource(FirstEntity animatable) {
        return new ResourceLocation(
                ExampleMod.MODID,
                "geo/entity1.geo.json"
        );
    }

    @Override
    public ResourceLocation getTextureResource(FirstEntity animatable) {
        return new ResourceLocation(
                ExampleMod.MODID,
                "textures/entity/entity1.png"
        );
    }

    @Override
    public ResourceLocation getAnimationResource(FirstEntity animatable) {
        return new ResourceLocation(
                ExampleMod.MODID,
                "animations/entity1.animation.json"
        );
    }
}