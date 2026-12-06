package com.addyberry.quiltedcovers;

import com.addyberry.quiltedcovers.common.Integration;
import com.addyberry.quiltedcovers.core.registry.QCBlocks;
import com.addyberry.quiltedcovers.core.registry.QCCreativeModeTabs;
import com.addyberry.quiltedcovers.core.registry.QCItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;


@Mod("quiltedcovers")
public class QuiltedCovers {
    public static final String MODID = "quiltedcovers";
    public static final Logger LOGGER = LogUtils.getLogger();


    public QuiltedCovers(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        QCBlocks.register(modEventBus);
        QCItems.register(modEventBus);
        QCCreativeModeTabs.register(modEventBus);
        Integration.register();
        modEventBus.addListener(Integration::addBlockEntities);
        modEventBus.addListener(Integration::addPoiTypes);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }


    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    public static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath("quiltedcovers", path);
    }
}
