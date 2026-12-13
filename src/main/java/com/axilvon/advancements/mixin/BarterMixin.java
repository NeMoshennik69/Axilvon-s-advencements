package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.entity.monster.Piglin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Piglin.class)
public class BarterMixin {
    @Inject(method = "barter", at = @At("HEAD"))
    private void onBarter(Player player, CallbackInfo ci) {
        // Barter logic happens in PiglinAI, we'd need to mixin that
    }

    @Inject(method = "dropBarterItem", at = @At("HEAD"))
    private void onDropBarterItem(ItemStack stack, CallbackInfo ci) {
        if (stack != null && !stack.isEmpty()) {
            AdvancementTracker.addBarteredItem(stack.getItem());
        }
    }
}