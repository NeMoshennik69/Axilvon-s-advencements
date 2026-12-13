package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public class PlayerMixin {
    private boolean wasInVoid = false;

    @Inject(method = "tick", at = @At("HEAD"))
    private void onPlayerTick(CallbackInfo ci) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        Level level = player.level();
        
        // Track Y position for Crazy advancements
        if (level.dimension() == Level.OVERWORLD) {
            double y = player.getY();
            
            // Check if player went above Y=15 (for Вечный крот)
            if (y > 15) {
                AdvancementTracker.setHasGoneAboveY15(true);
            }
            
            // Check void damage (for Бессмертный)
            if (y < -64 && !wasInVoid) {
                wasInVoid = true;
            } else if (y > -64 && wasInVoid) {
                // Player returned from void
                AdvancementTracker.checkVoidDamageSurvival(player);
                wasInVoid = false;
            }
        }

        // Check leather armor inventory (Радужный психопат)
        AdvancementTracker.checkLeatherArmorInventory(player);

        // Check guardian encounter (Страшный сон)
        AdvancementTracker.checkGuardianEncounter(player);

        // Check potion effects (Алхимик)
        AdvancementTracker.checkPotionEffects(player);

        // Check music discs (Музыкальный архивариус)
        AdvancementTracker.checkMusicDiscs(player);

        // Check netherite armor on horse (Всадник апокалипсиса)
        AdvancementTracker.checkNetheriteArmorOnHorse(player);

        // Check paradise frame (А где рай?)
        AdvancementTracker.checkParadiseFrame(player);

        // Check fishing (Рыбак-легенда)
        AdvancementTracker.checkFishingAchievements(player);
    }

    @Inject(method = "hurt", at = @At("HEAD"))
    private void onHurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        
        // Check for void damage
        if (source.is(DamageSource.Type.VOID)) {
            wasInVoid = true;
        }
    }

    @Inject(method = "die", at = @At("HEAD"))
    private void onDeath(DamageSource source, CallbackInfo ci) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        
        // Reset eternal mole if died
        if (AdvancementTracker.hasGoneAboveY15()) {
            // Already tracked
        }
    }
}