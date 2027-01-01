package com.addyberry.quiltedcovers.datagen.providers;

import com.addyberry.quiltedcovers.QuiltedCovers;
import com.addyberry.quiltedcovers.core.registry.QCBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class QCBlockTagProvider extends BlockTagsProvider {
    public QCBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, QuiltedCovers.MODID, existingFileHelper);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider) {
        IntrinsicTagAppender<Block> axeMinable = this.tag(BlockTags.MINEABLE_WITH_AXE).replace(false);
        IntrinsicTagAppender<Block> beds = this.tag(BlockTags.BEDS);

        for (DeferredHolder<Block, ? extends Block> block : QCBlocks.BLOCKS.getEntries()) {
            String name = block.getRegisteredName().toLowerCase();
            if (name.contains("bed")) {
                axeMinable.add(block.get());
            }

            if (block.get() instanceof BedBlock) {
                beds.add(block.get());
            }
        }
    }
}
