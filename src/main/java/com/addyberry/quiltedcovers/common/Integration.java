package com.addyberry.quiltedcovers.common;

import com.addyberry.quiltedcovers.core.registry.QCBlocks;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.world.poi.ExtendPoiTypesEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Set;
import java.util.stream.Collectors;

public class Integration {

    public static void addBlockEntities(final BlockEntityTypeAddBlocksEvent event) {
        event.modify(
                BlockEntityType.BED,
                QCBlocks.QUILTED_WHITE_BED.get(),
                QCBlocks.QUILTED_LIGHT_GRAY_BED.get(),
                QCBlocks.QUILTED_GRAY_BED.get(),
                QCBlocks.QUILTED_BLACK_BED.get(),
                QCBlocks.QUILTED_BROWN_BED.get(),
                QCBlocks.QUILTED_RED_BED.get(),
                QCBlocks.QUILTED_ORANGE_BED.get(),
                QCBlocks.QUILTED_YELLOW_BED.get(),
                QCBlocks.QUILTED_LIME_BED.get(),
                QCBlocks.QUILTED_GREEN_BED.get(),
                QCBlocks.QUILTED_CYAN_BED.get(),
                QCBlocks.QUILTED_LIGHT_BLUE_BED.get(),
                QCBlocks.QUILTED_BLUE_BED.get(),
                QCBlocks.QUILTED_PURPLE_BED.get(),
                QCBlocks.QUILTED_MAGENTA_BED.get(),
                QCBlocks.QUILTED_PINK_BED.get()

        );
    }

    public static void addPoiTypes(final ExtendPoiTypesEvent event) {
        for (DeferredHolder<Block, ? extends Block> block : QCBlocks.BLOCKS.getEntries()) {
            if (block.get() instanceof BedBlock bed) {
                Set<BlockState> heads = bed.getStateDefinition().getPossibleStates().stream()
                        .filter(state -> state.getValue(BedBlock.PART) == BedPart.HEAD)
                        .collect(Collectors.toSet());
                event.addStatesToPoi(PoiTypes.HOME, heads);
            }
        }
    }

    public static void register() {
    }
}
