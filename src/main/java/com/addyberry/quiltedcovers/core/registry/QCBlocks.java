package com.addyberry.quiltedcovers.core.registry;

import com.addyberry.quiltedcovers.QuiltedCovers;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class QCBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(QuiltedCovers.MODID);
    public static final DeferredRegister.Items BLOCK_ITEMS = DeferredRegister.createItems(QuiltedCovers.MODID);

    public static final DeferredBlock<Block> QUILTED_RED_BED = registerBlock("quilted_red_bed", () -> new BedBlock(DyeColor.BLACK, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_BED)));


    public static <T extends Block> DeferredBlock<T> registerBlock(String name, final Supplier<T> supplier) {
        DeferredBlock<T> block = BLOCKS.register(name, supplier);
        QCBlocks.BLOCK_ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }

    public static <T extends Block> DeferredBlock<T> registerBlockNoItem(String name, final Supplier<T> supplier) {
        return BLOCKS.register(name, supplier);
    }

    public static void register(IEventBus eventBus) {

        BLOCKS.register(eventBus);
        BLOCK_ITEMS.register(eventBus);
    }
}
