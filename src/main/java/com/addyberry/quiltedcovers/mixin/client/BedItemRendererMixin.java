package com.addyberry.quiltedcovers.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityWithoutLevelRenderer.class)
public abstract class BedItemRendererMixin {
    @Shadow @Final private BedBlockEntity bed;

    @Inject(method = "renderByItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/BedBlockEntity;setColor(Lnet/minecraft/world/item/DyeColor;)V"))
    private void quiltedcovers$setBed(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay, CallbackInfo ci) {
        this.bed.setBlockState(((BlockItem) stack.getItem()).getBlock().defaultBlockState());
    }
}
