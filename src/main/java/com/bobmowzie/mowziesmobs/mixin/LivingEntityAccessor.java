package com.bobmowzie.mowziesmobs.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
    @Accessor("swingState")
    LivingEntity.SwingState mowziesmobs$getSwingState();
}
