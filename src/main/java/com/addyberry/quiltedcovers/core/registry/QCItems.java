package com.addyberry.quiltedcovers.core.registry;

import com.addyberry.quiltedcovers.QuiltedCovers;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

@EventBusSubscriber(modid = QuiltedCovers.MODID, value = Dist.CLIENT)
public class QCItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(QuiltedCovers.MODID);

    public static <T extends Item> DeferredItem<T> registerItem(String name, final Supplier<T> supplier) {
        DeferredItem<T> item = ITEMS.register(name, supplier);
        return item;
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    @SubscribeEvent
    public static void registerClientItemExtensions(RegisterClientExtensionsEvent event) {
    }
}
