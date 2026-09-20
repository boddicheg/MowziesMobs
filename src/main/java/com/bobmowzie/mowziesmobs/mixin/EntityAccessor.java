package com.bobmowzie.mowziesmobs.mixin;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Entity.class)
public interface EntityAccessor {
    @Accessor("permanentlyInvulnerable")
    void mowziesmobs$setPermanentlyInvulnerable(boolean invulnerable);
}
