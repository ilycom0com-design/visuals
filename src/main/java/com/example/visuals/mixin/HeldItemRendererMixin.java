package com.example.visuals.mixin;

import com.example.visuals.ModConfig;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void visuals$viewmodel(AbstractClientPlayerEntity player, float tickDelta, float pitch,
                                   Hand hand, float swing, ItemStack item, float equip,
                                   MatrixStack matrices, VertexConsumerProvider vcp, int light,
                                   CallbackInfo ci) {
        ModConfig c = ModConfig.I;
        matrices.translate(c.handX, c.handY, c.handZ);
        matrices.scale(c.handScale, c.handScale, c.handScale);
    }
}
