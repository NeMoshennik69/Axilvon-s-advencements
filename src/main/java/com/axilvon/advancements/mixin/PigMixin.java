package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Pig.class)
public class PigMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void onPigTick(CallbackInfo ci) {
        Pig pig = (Pig) (Object) this;
        Level level = pig.level();
        
        // Check if pig is at max build height (320) without lead or boat
        if (pig.getY() >= 320) {
            // Check if not on lead or in boat
            if (pig.getLeashHolder() == null && pig.getVehicle() == null) {
                AdvancementTracker.checkPigHeight(pig);
            }
        }
    }
}