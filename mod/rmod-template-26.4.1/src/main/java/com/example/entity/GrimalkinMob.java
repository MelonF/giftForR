package com.example.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.level.Level;


public class GrimalkinMob extends Cat {
    public GrimalkinMob(EntityType<? extends Cat> type, Level level) {
        super(type, level);
    }
}
