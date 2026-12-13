package com.axilvon.advancements.mixin;

import com.axilvon.advancements.AdvancementTracker;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BeaconBlockEntity.class)
public class BeaconMixin {
    @Inject(method = "updateBeacon", at = @At("HEAD"))
    private void onBeaconUpdate(CallbackInfo ci) {
        BeaconBlockEntity beacon = (BeaconBlockEntity) (Object) this;
        Level level = beacon.getLevel();
        BlockPos pos = beacon.getBlockPos();
        
        if (level == null || level.dimension() != Level.OVERWORLD) return;
        
        // Check if at bedrock level (Y=-64)
        if (pos.getY() != -64) return;
        
        // Count nearby active beacons within small radius
        int activeBeacons = 0;
        for (BlockPos checkPos : BlockPos.betweenClosed(pos.offset(-10, 0, -10), pos.offset(10, 0, 10))) {
            BlockState state = level.getBlockState(checkPos);
            if (state.is(Blocks.BEACON)) {
                BeaconBlockEntity otherBeacon = (BeaconBlockEntity) level.getBlockEntity(checkPos);
                if (otherBeacon != null && otherBeacon.hasEffect()) {
                    activeBeacons++;
                }
            }
        }
        
        if (activeBeacons >= 4) {
            AdvancementTracker.checkBeaconActivation(activeBeacons);
        }
    }
}