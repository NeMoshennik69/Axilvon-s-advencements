package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.entity.animal.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Horse.class)
public class HorseMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void onHorseTick(CallbackInfo ci) {
        Horse horse = (Horse) (Object) this;
        
        // Check if player is riding and both have full netherite armor
        if (horse.getControllingPassenger() instanceof Player player) {
            boolean playerFullNetherite = true;
            for (ItemStack stack : player.getArmorSlots()) {
                if (!stack.is(Items.NETHERITE_HELMET) && !stack.is(Items.NETHERITE_CHESTPLATE) && 
                    !stack.is(Items.NETHERITE_LEGGINGS) && !stack.is(Items.NETHERITE_BOOTS)) {
                    playerFullNetherite = false;
                    break;
                }
            }
            
            boolean horseFullNetherite = true;
            // Horse armor check
            ItemStack horseArmor = horse.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.BODY);
            if (!horseArmor.is(Items.NETHERITE_HORSE_ARMOR)) {
                horseFullNetherite = false;
            }
            
            if (playerFullNetherite && horseFullNetherite) {
                AdvancementTracker.checkNetheriteArmorOnHorse(player);
            }
        }
    }
}