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

    public static final DeferredBlock<Block> QUILTED_WHITE_BED = registerBlock("quilted_white_bed", () -> new BedBlock(DyeColor.WHITE, BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<Block> QUILTED_LIGHT_GRAY_BED = registerBlock("quilted_light_gray_bed", () -> new BedBlock(DyeColor.LIGHT_GRAY, BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_GRAY_BED)));
    public static final DeferredBlock<Block> QUILTED_GRAY_BED = registerBlock("quilted_gray_bed", () -> new BedBlock(DyeColor.GRAY, BlockBehaviour.Properties.ofFullCopy(Blocks.GRAY_BED)));
    public static final DeferredBlock<Block> QUILTED_BLACK_BED = registerBlock("quilted_black_bed", () -> new BedBlock(DyeColor.BLACK, BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_BED)));
    public static final DeferredBlock<Block> QUILTED_BROWN_BED = registerBlock("quilted_brown_bed", () -> new BedBlock(DyeColor.BROWN, BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_BED)));
    public static final DeferredBlock<Block> QUILTED_RED_BED = registerBlock("quilted_red_bed", () -> new BedBlock(DyeColor.RED, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_BED)));
    public static final DeferredBlock<Block> QUILTED_ORANGE_BED = registerBlock("quilted_orange_bed", () -> new BedBlock(DyeColor.ORANGE, BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_BED)));
    public static final DeferredBlock<Block> QUILTED_YELLOW_BED = registerBlock("quilted_yellow_bed", () -> new BedBlock(DyeColor.YELLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_BED)));
    public static final DeferredBlock<Block> QUILTED_LIME_BED = registerBlock("quilted_lime_bed", () -> new BedBlock(DyeColor.LIME, BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_BED)));
    public static final DeferredBlock<Block> QUILTED_GREEN_BED = registerBlock("quilted_green_bed", () -> new BedBlock(DyeColor.GREEN, BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_BED)));
    public static final DeferredBlock<Block> QUILTED_CYAN_BED = registerBlock("quilted_cyan_bed", () -> new BedBlock(DyeColor.CYAN, BlockBehaviour.Properties.ofFullCopy(Blocks.CYAN_BED)));
    public static final DeferredBlock<Block> QUILTED_LIGHT_BLUE_BED = registerBlock("quilted_light_blue_bed", () -> new BedBlock(DyeColor.LIGHT_BLUE, BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_BLUE_BED)));
    public static final DeferredBlock<Block> QUILTED_BLUE_BED = registerBlock("quilted_blue_bed", () -> new BedBlock(DyeColor.BLUE, BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_BED)));
    public static final DeferredBlock<Block> QUILTED_PURPLE_BED = registerBlock("quilted_purple_bed", () -> new BedBlock(DyeColor.PURPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_BED)));
    public static final DeferredBlock<Block> QUILTED_MAGENTA_BED = registerBlock("quilted_magenta_bed", () -> new BedBlock(DyeColor.MAGENTA, BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_BED)));
    public static final DeferredBlock<Block> QUILTED_PINK_BED = registerBlock("quilted_pink_bed", () -> new BedBlock(DyeColor.PINK, BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_BED)));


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
