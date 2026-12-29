package com.example.client;

import com.example.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class RModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		EntityRenderers.register(
				BuiltInClientRegistries.ENTITY_RENDERER,
				ModEntities.CUSTOM_MOB,
				CustomMobRenderer::new
		);


	}
}