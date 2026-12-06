package com.addyberry.quiltedcovers.common;

import com.addyberry.quiltedcovers.core.registry.QCBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

public class Integration {

    public static void addBlockEntities(final BlockEntityTypeAddBlocksEvent event) {
        event.modify(
                BlockEntityType.BED,
                QCBlocks.QUILTED_RED_BED.get()
        );
    }

    public static void register() {
    }
}
