package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(net.minecraft.server.level.ServerPlayer.class)
public class CraftingMixin {
    @Inject(method = "awardRecipesUsed", at = @At("HEAD"))
    private void onCraft(ItemStack stack, CallbackInfo ci) {
        // This is server-side, we need client-side tracking
    }

    @Inject(method = "onCrafting", at = @At("HEAD"))
    private void onCrafting(ItemStack stack, int amount, CallbackInfo ci) {
        // Check for 64 ender chests crafted at once
        if (stack.getItem() == Items.ENDER_CHEST && amount >= 64) {
            AdvancementTracker.checkEnderChestCraft(amount);
        }
    }
}