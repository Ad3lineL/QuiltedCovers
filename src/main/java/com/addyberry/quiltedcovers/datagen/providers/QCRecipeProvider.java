package com.addyberry.quiltedcovers.datagen.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

import static com.addyberry.quiltedcovers.core.registry.QCBlocks.*;


public class QCRecipeProvider extends RecipeProvider {
    public QCRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_WHITE_BED).requires(Blocks.WHITE_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.WHITE_BED), has(Blocks.WHITE_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_LIGHT_GRAY_BED).requires(Blocks.LIGHT_GRAY_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.LIGHT_GRAY_BED), has(Blocks.LIGHT_GRAY_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_GRAY_BED).requires(Blocks.GRAY_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.GRAY_BED), has(Blocks.GRAY_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_BLACK_BED).requires(Blocks.BLACK_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.BLACK_BED), has(Blocks.BLACK_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_BROWN_BED).requires(Blocks.BROWN_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.BROWN_BED), has(Blocks.BROWN_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_RED_BED).requires(Blocks.RED_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.RED_BED), has(Blocks.RED_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_ORANGE_BED).requires(Blocks.ORANGE_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.ORANGE_BED), has(Blocks.ORANGE_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_YELLOW_BED).requires(Blocks.YELLOW_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.YELLOW_BED), has(Blocks.YELLOW_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_LIME_BED).requires(Blocks.LIME_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.LIME_BED), has(Blocks.LIME_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_GREEN_BED).requires(Blocks.GREEN_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.GREEN_BED), has(Blocks.GREEN_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_CYAN_BED).requires(Blocks.CYAN_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.CYAN_BED), has(Blocks.CYAN_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_LIGHT_BLUE_BED).requires(Blocks.LIGHT_BLUE_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.LIGHT_BLUE_BED), has(Blocks.LIGHT_BLUE_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_BLUE_BED).requires(Blocks.BLUE_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.BLUE_BED), has(Blocks.BLUE_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_PURPLE_BED).requires(Blocks.PURPLE_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.PURPLE_BED), has(Blocks.PURPLE_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_MAGENTA_BED).requires(Blocks.MAGENTA_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.MAGENTA_BED), has(Blocks.MAGENTA_BED)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_PINK_BED).requires(Blocks.PINK_BED).requires(Items.STRING).unlockedBy(getHasName(Blocks.PINK_BED), has(Blocks.PINK_BED)).save(output);

        /*
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_LIGHT_GRAY_BED).requires(QUILTED_WHITE_BED).requires(Items.LIGHT_GRAY_DYE).unlockedBy(getHasName(Items.LIGHT_GRAY_DYE), has(Items.LIGHT_GRAY_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_GRAY_BED).requires(QUILTED_WHITE_BED).requires(Items.GRAY_DYE).unlockedBy(getHasName(Items.GRAY_DYE), has(Items.GRAY_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_BLACK_BED).requires(QUILTED_WHITE_BED).requires(Items.BLACK_DYE).unlockedBy(getHasName(Items.BLACK_DYE), has(Items.BLACK_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_BROWN_BED).requires(QUILTED_WHITE_BED).requires(Items.BROWN_DYE).unlockedBy(getHasName(Items.BROWN_DYE), has(Items.BROWN_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_RED_BED).requires(QUILTED_WHITE_BED).requires(Items.RED_DYE).unlockedBy(getHasName(Items.RED_DYE), has(Items.RED_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_ORANGE_BED).requires(QUILTED_WHITE_BED).requires(Items.ORANGE_DYE).unlockedBy(getHasName(Items.ORANGE_DYE), has(Items.ORANGE_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_YELLOW_BED).requires(QUILTED_WHITE_BED).requires(Items.YELLOW_DYE).unlockedBy(getHasName(Items.YELLOW_DYE), has(Items.YELLOW_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_LIME_BED).requires(QUILTED_WHITE_BED).requires(Items.LIME_DYE).unlockedBy(getHasName(Items.LIME_DYE), has(Items.LIME_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_GREEN_BED).requires(QUILTED_WHITE_BED).requires(Items.GREEN_DYE).unlockedBy(getHasName(Items.GREEN_DYE), has(Items.GREEN_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_CYAN_BED).requires(QUILTED_WHITE_BED).requires(Items.CYAN_DYE).unlockedBy(getHasName(Items.CYAN_DYE), has(Items.CYAN_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_LIGHT_BLUE_BED).requires(QUILTED_WHITE_BED).requires(Items.LIGHT_BLUE_DYE).unlockedBy(getHasName(Items.LIGHT_BLUE_DYE), has(Items.LIGHT_BLUE_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_BLUE_BED).requires(QUILTED_WHITE_BED).requires(Items.BLUE_DYE).unlockedBy(getHasName(Items.BLUE_DYE), has(Items.BLUE_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_PURPLE_BED).requires(QUILTED_WHITE_BED).requires(Items.PURPLE_DYE).unlockedBy(getHasName(Items.PURPLE_DYE), has(Items.PURPLE_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_MAGENTA_BED).requires(QUILTED_WHITE_BED).requires(Items.MAGENTA_DYE).unlockedBy(getHasName(Items.MAGENTA_DYE), has(Items.MAGENTA_DYE)).save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, QUILTED_PINK_BED).requires(QUILTED_WHITE_BED).requires(Items.PINK_DYE).unlockedBy(getHasName(Items.PINK_DYE), has(Items.PINK_DYE)).save(output);
        */
    }
}
