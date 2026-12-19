package com.example.visuals.mixin;

import com.example.visuals.ModConfig;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public class ClientWorldMixin {
    @Inject(method = "getSkyColor", at = @At("RETURN"), cancellable = true)
    private void visuals$sky(Vec3d pos, float tickDelta, CallbackInfoReturnable<Vec3d> cir) {
        ModConfig c = ModConfig.I;
        if (c.customSky) cir.setReturnValue(new Vec3d(c.skyR, c.skyG, c.skyB));
    }
}
