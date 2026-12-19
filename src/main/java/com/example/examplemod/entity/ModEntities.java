package com.example.examplemod.entity;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.entity.custom.FirstEntity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES=
            DeferredRegister.create(
                    ForgeRegistries.ENTITY_TYPES,
                    ExampleMod.MODID
            );

    public static final RegistryObject<EntityType<FirstEntity>> FIRST_ENTITY=
            ENTITY_TYPES.register("entity1",
                    () -> EntityType.Builder
                            .<FirstEntity> of (
                                    FirstEntity::new,
                                    MobCategory.CREATURE
                            )
                            .sized(1.5f,4.81f)
                            .build(ExampleMod.MODID+ ":entity1")
            );
}
