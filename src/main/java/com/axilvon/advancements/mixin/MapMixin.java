package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MapItem.class)
public class MapMixin {
    @Inject(method = "update", at = @At("HEAD"))
    private void onMapUpdate(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slot, boolean inHand, CallbackInfo ci) {
        // Check if map is max scale (level 4) and fully explored
        MapItemSavedData mapData = MapItem.getSavedData(stack, level);
        if (mapData != null && mapData.scale == 4) {
            // Check if fully explored - this is complex
            // For now, we'll track when map reaches max scale
            AdvancementTracker.checkMaxMapFilled();
        }
    }
}