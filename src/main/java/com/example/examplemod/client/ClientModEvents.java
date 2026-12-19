package com.example.examplemod.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.renderer.FirstEntityRenderer;
import com.example.examplemod.entity.ModEntities;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = ExampleMod.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerRenderers(
            EntityRenderersEvent.RegisterRenderers event) {

        event.registerEntityRenderer(
                ModEntities.FIRST_ENTITY.get(),
                FirstEntityRenderer::new
        );
    }
}