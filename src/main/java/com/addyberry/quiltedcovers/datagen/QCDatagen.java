package com.addyberry.quiltedcovers.datagen;

import com.addyberry.quiltedcovers.QuiltedCovers;
import com.addyberry.quiltedcovers.datagen.providers.QCBlockStateProvider;
import com.addyberry.quiltedcovers.datagen.providers.QCBlockTagProvider;
import com.addyberry.quiltedcovers.datagen.providers.QCItemModelProvider;
import com.addyberry.quiltedcovers.datagen.providers.QCLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = QuiltedCovers.MODID)
public class QCDatagen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(QCLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
        QCBlockTagProvider blockTags = new QCBlockTagProvider(output, lookupProvider, existingFileHelper);
        generator.addProvider(true, blockTags);

        generator.addProvider(event.includeClient(), new QCBlockStateProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new QCItemModelProvider(output, existingFileHelper));

    }
}
