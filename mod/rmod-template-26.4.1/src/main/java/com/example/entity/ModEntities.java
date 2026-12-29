package com.example.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class ModEntities {

    public static final ResourceKey<EntityType<?>> KEY =
            ResourceKey.create(
                    Registries.ENTITY_TYPE,
                    Identifier.fromNamespaceAndPath("rmod", "custom_mob")
            );

    public static final EntityType<GrimalkinMob> CUSTOM_MOB =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    KEY,
                    EntityType.Builder.of(
                            GrimalkinMob::new, MobCategory.CREATURE
                    ).sized(0.9f, 1.4f).build(KEY)
            );

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
                CUSTOM_MOB, GrimalkinMob.createAttributes()
        );
    }
}