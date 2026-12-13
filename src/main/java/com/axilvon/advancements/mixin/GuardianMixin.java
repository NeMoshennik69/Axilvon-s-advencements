package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ElderGuardian.class)
public class GuardianMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void onGuardianTick(CallbackInfo ci) {
        ElderGuardian guardian = (ElderGuardian) (Object) this;
        Level level = guardian.level();
        
        // Check for players nearby
        List<Player> players = level.getEntitiesOfClass(Player.class, 
            guardian.getBoundingBox().inflate(8), p -> p.distanceTo(guardian) <= 8);
        
        if (players.size() > 0) {
            // This will be checked from player side in PlayerMixin
        }
    }
}