package com.bobmowzie.mowziesmobs.server.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class BlockStateUtil {
    private BlockStateUtil() {}

    /** Same rule vanilla used for {@code BlockState#blocksMotion()} before it was removed in 26.3. */
    public static boolean blocksMotion(BlockState state) {
        Block block = state.getBlock();
        return block != Blocks.COBWEB && block != Blocks.BAMBOO_SAPLING && state.isSolid();
    }
}
