package com.addyberry.quiltedcovers.datagen.providers;

import com.addyberry.quiltedcovers.QuiltedCovers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class QCBlockStateProvider extends BlockStateProvider {
    public QCBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, QuiltedCovers.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        //this.simpleBlockItem(AMETHYST_GEODE.get(), this.models().getExistingFile(this.modLoc(ModelProvider.BLOCK_FOLDER + "/amethyst_geode_north")));
    }

    public void flatBlockItem(Block block) {
        this.flatBlockItem(block, this.modLoc( "item/" + name(block)));
    }

    public void flatBlockItem(Block block, ResourceLocation texture) {
        this.itemModels().getBuilder(key(block).getPath())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", texture);
    }

    private String name(Block block) {
        return key(block).getPath();
    }

    private ResourceLocation key(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }
}
