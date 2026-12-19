package com.example.visuals.mixin;

import com.example.visuals.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    private boolean visuals$shouldHighlight() {
        if (!ModConfig.I.esp) return false;
        Entity self = (Entity) (Object) this;
        if (!self.world.isClient) return false;
        ClientPlayerEntity p = MinecraftClient.getInstance().player;
        // canSee делает проверку луча: за стеной подсветки нет
        return p != null && self instanceof LivingEntity && self != p && p.canSee(self);
    }

    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void visuals$glow(CallbackInfoReturnable<Boolean> cir) {
        if (visuals$shouldHighlight()) cir.setReturnValue(true);
    }

    @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
    private void visuals$color(CallbackInfoReturnable<Integer> cir) {
        if (visuals$shouldHighlight()) cir.setReturnValue(ModConfig.I.espColor());
    }
}
