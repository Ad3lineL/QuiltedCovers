package com.addyberry.quiltedcovers.datagen.providers;

import com.addyberry.quiltedcovers.QuiltedCovers;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class QCItemModelProvider extends ItemModelProvider {
    public QCItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, QuiltedCovers.MODID, existingFileHelper);
    }
    @Override
    protected void registerModels() {

        //this.basicItem(QCItems.FOSSILIZED_EGG);

    }


    public ItemModelBuilder basicItem(DeferredItem<? extends Item> item) {
        return super.basicItem(item.get());
    }
}
