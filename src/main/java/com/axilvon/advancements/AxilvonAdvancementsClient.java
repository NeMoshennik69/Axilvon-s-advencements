package com.axilvon.advancements;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;

public class AxilvonAdvancementsClient implements ClientModInitializer {
    public static final String MOD_ID = "axilvonadvancements";
    private static final Logger LOGGER = LogUtils.getLogger();
    private static int tickCounter = 0;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Axilvon's Advancements initialized!");

        // Register tick handler for tracking time-based advancements
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            tickCounter++;
            if (tickCounter % 20 == 0) { // Every second (20 ticks)
                checkTimeBasedAdvancements(client);
            }
        });

        // Register advancement tabs
        AdvancementTabs.register();
        LOGGER.info("Advancement tabs registered: crazy, light");
    }

    private void checkTimeBasedAdvancements(Minecraft client) {
        LocalPlayer player = client.player;
        if (player == null) return;

        Level level = player.level();
        
        // Track time below Y=15 (Crazy tab - Крот)
        if (player.getY() < 15 && level.dimension() == Level.OVERWORLD) {
            AdvancementTracker.addTimeBelowY15(1); // 1 second
        }

        // Track time below Y=0 without going above Y=15 (Crazy tab - Вечный крот)
        if (player.getY() < 0 && level.dimension() == Level.OVERWORLD) {
            AdvancementTracker.addTimeBelowY0(1);
            if (AdvancementTracker.hasGoneAboveY15()) {
                AdvancementTracker.resetEternalMole();
            }
        }

        // Track time standing on bedrock (Crazy tab - Бедрок-отшельник)
        if (isStandingOnBedrock(player)) {
            AdvancementTracker.addTimeOnBedrock(1);
        }

        // Track levitation time (Crazy tab - Левитирующий мученик)
        if (player.hasEffect(net.minecraft.world.effect.MobEffects.LEVITATION)) {
            AdvancementTracker.addLevitationTime(1);
        }

        // Track time in Nether without leaving (Crazy tab - Аид)
        if (level.dimension() == Level.NETHER) {
            AdvancementTracker.addNetherTime(1);
        } else {
            AdvancementTracker.resetNetherTime();
        }

        // Track dimension travel (Light tab - Путешественник по измерениям)
        AdvancementTracker.checkDimensionTravel(player);
    }

    private boolean isStandingOnBedrock(LocalPlayer player) {
        var pos = player.blockPosition().below();
        return player.level().getBlockState(pos).is(net.minecraft.world.level.block.Blocks.BEDROCK);
    }
}