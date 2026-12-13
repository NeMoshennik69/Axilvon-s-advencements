package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(net.minecraft.server.level.ServerPlayer.class)
public class FishingMixin {
    private static final Set<Item> caughtFish = new java.util.HashSet<>();
    private static final Set<Item> caughtTreasure = new java.util.HashSet<>();

    @Inject(method = "onFishingRodCast", at = @At("HEAD"))
    private void onFishingCast(CallbackInfo ci) {
        // Fishing cast
    }

    @Inject(method = "awardStat", at = @At("HEAD"))
    private void onStatAwarded(net.minecraft.stats.Stat<?> stat, int value, CallbackInfo ci) {
        // Could track fishing stats here
    }
}