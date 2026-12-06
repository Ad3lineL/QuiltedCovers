package com.addyberry.quiltedcovers.core.registry;

import com.addyberry.quiltedcovers.QuiltedCovers;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = QuiltedCovers.MODID)
public class QCCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, QuiltedCovers.MODID);
    @SubscribeEvent
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_PINK_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_MAGENTA_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_PURPLE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_BLUE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_LIGHT_BLUE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_CYAN_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_GREEN_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_LIME_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_YELLOW_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_ORANGE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_RED_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_BROWN_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_BLACK_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_GRAY_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_LIGHT_GRAY_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_WHITE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

        } else if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_PINK_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_MAGENTA_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_PURPLE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_BLUE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_LIGHT_BLUE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_CYAN_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_GREEN_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_LIME_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_YELLOW_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_ORANGE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_RED_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_BROWN_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_BLACK_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_GRAY_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_LIGHT_GRAY_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PINK_BED.getDefaultInstance(), QCBlocks.QUILTED_WHITE_BED.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
