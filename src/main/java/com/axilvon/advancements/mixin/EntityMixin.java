package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class EntityMixin {
    @Inject(method = "addEffect", at = @At("HEAD"))
    private void onEffectAdded(net.minecraft.world.effect.MobEffectInstance instance, Entity source, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        
        // Track levitation from shulkers
        if (instance.getEffect().is(net.minecraft.world.effect.MobEffects.LEVITATION) && source instanceof net.minecraft.world.entity.monster.Shulker) {
            if (entity instanceof Player player && player.level().dimension() == Level.END) {
                // Levitation time tracked in client tick handler
            }
        }
    }
}