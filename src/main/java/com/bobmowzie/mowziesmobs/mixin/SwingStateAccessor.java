package com.bobmowzie.mowziesmobs.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.SwingState.class)
public interface SwingStateAccessor {
    @Accessor("animation")
    void mowziesmobs$setAnimation(float animation);

    @Accessor("oldAnimation")
    void mowziesmobs$setOldAnimation(float oldAnimation);
}
