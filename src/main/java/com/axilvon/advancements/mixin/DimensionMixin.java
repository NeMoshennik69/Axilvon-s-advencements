package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class DimensionMixin {
    private static ResourceLocation lastDimension = null;
    private static long dimensionChangeTime = 0;

    @Inject(method = "teleportTo", at = @At("HEAD"))
    private void onTeleport(double x, double y, double z, float yaw, float pitch, CallbackInfo ci) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        ResourceLocation currentDim = player.level().dimension().location();
        
        if (lastDimension != null && !lastDimension.equals(currentDim)) {
            // Dimension changed
            AdvancementTracker.checkDimensionTravel(player);
        }
        lastDimension = currentDim;
    }
}