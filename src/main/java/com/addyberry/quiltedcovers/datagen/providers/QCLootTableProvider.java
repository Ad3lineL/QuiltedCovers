package com.addyberry.quiltedcovers.datagen.providers;

import com.addyberry.quiltedcovers.core.registry.QCBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.Set;

public class QCLootTableProvider extends BlockLootSubProvider {
    public QCLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return QCBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

    @Override
    protected void generate() {
        for (Block block : this.getKnownBlocks()) {
            if (block instanceof BedBlock) {
                add(block, createBedTable(block));
            } else {
                dropSelf(block);
            }

        }
    }

    protected LootTable.Builder createBedTable(Block bedBlock) {
        return this.createSinglePropConditionTable(bedBlock, BedBlock.PART, BedPart.HEAD);
    }
}
