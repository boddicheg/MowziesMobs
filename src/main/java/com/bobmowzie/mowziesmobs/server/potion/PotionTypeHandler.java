package com.bobmowzie.mowziesmobs.server.potion;

import com.bobmowzie.mowziesmobs.MMCommon;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

/**
 * Created by BobMowzie on 1/10/2019.
 */
public final class PotionTypeHandler {
    private PotionTypeHandler() {}

    public static final Holder<Potion> POISON_RESIST = register("poison_resist", new Potion("poison_resist", new MobEffectInstance(EffectHandler.POISON_RESIST, 3600)));
    public static final Holder<Potion> LONG_POISON_RESIST = register("long_poison_resist", new Potion("long_poison_resist", new MobEffectInstance(EffectHandler.POISON_RESIST, 9600)));

    private static Holder<Potion> register(String name, Potion potion) {
        return Registry.registerForHolder(BuiltInRegistries.POTION, MMCommon.resource(name), potion);
    }

    /** Brewing mixes are datapack recipes since 26.3 (see MMRecipes); this only forces class initialisation. */
    public static void register() {
    }
}
