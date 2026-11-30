package com.bobmowzie.mowziesmobs.server.block.entity;

import com.bobmowzie.mowziesmobs.MMCommon;
import com.bobmowzie.mowziesmobs.server.block.BlockHandler;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class BlockEntityHandler {
    public static final BlockEntityType<GongBlockEntity> GONG_BLOCK_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, MMCommon.resource("gong_entity"), FabricBlockEntityTypeBuilder.create(GongBlockEntity::new, BlockHandler.GONG).build());

    public static void register() {
    }
}
