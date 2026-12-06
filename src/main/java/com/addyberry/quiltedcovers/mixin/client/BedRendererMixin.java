package com.addyberry.quiltedcovers.mixin.client;

import com.addyberry.quiltedcovers.QuiltedCovers;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BedRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.HashMap;
import java.util.Map;

@Mixin(BedRenderer.class)
public abstract class BedRendererMixin {
    @Unique
    private static final Map<Block, Material> quiltedcovers$textures = new HashMap<>();

    @ModifyVariable(method = "render(Lnet/minecraft/world/level/block/entity/BedBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At("STORE"))
    private Material quiltedcovers$texture(Material material, @Local(argsOnly = true) BedBlockEntity blockEntity) {
        Block block = blockEntity.getBlockState().getBlock();
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
        if (!id.getNamespace().equals(QuiltedCovers.MODID)) return material;

        return quiltedcovers$textures.computeIfAbsent(block, key -> new Material(Sheets.BED_SHEET, id.withPrefix("entity/bed/")));
    }
}
