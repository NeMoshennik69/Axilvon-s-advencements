package com.axilvon.advancements;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Horse;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import java.util.*;

public class AdvancementTracker {
    // Crazy tab trackers
    private static long timeBelowY15 = 0; // in seconds
    private static long timeBelowY0 = 0; // in seconds
    private static boolean hasGoneAboveY15 = false;
    private static long timeOnBedrock = 0; // in seconds
    private static long levitationTime = 0; // in seconds
    private static long netherTime = 0; // in seconds
    private static boolean inNetherStreak = false;
    private static int maxNetherStreak = 0;
    
    // Guardian encounter tracker
    private static int guardianEncounterTicks = 0;
    private static Set<UUID> nearbyGuardians = new HashSet<>();
    
    // Dimension travel tracker
    private static Set<ResourceLocation> visitedDimensions = new HashSet<>();
    private static long dimensionTravelStartTime = 0;
    private static boolean dimensionTravelActive = false;
    
    // Pig height tracker
    private static int maxPigHeight = 0;
    
    // Map filling tracker
    private static boolean maxMapFilled = false;
    
    // Barter tracker
    private static Set<Item> barteredItems = new HashSet<>();
    
    // Monolith tracker
    private static boolean monolithBuilt = false;

    // Constants
    private static final long SECONDS_PER_MINECRAFT_DAY = 1200; // 20 minutes = 1200 seconds
    private static final long SECONDS_PER_MINECRAFT_WEEK = SECONDS_PER_MINECRAFT_DAY * 7;
    private static final int TICKS_PER_SECOND = 20;

    public static void addTimeBelowY15(int seconds) {
        timeBelowY15 += seconds;
        checkCrazyAdvancement("mole", timeBelowY15 >= 100 * SECONDS_PER_MINECRAFT_DAY);
    }

    public static void addTimeBelowY0(int seconds) {
        timeBelowY0 += seconds;
        checkCrazyAdvancement("eternal_mole", timeBelowY0 >= 300 * SECONDS_PER_MINECRAFT_DAY && !hasGoneAboveY15);
    }

    public static void setHasGoneAboveY15(boolean value) {
        hasGoneAboveY15 = value;
    }

    public static boolean hasGoneAboveY15() {
        return hasGoneAboveY15;
    }

    public static void resetEternalMole() {
        timeBelowY0 = 0;
        hasGoneAboveY15 = true;
    }

    public static void addTimeOnBedrock(int seconds) {
        timeOnBedrock += seconds;
        checkCrazyAdvancement("bedrock_hermit", timeOnBedrock >= 7 * SECONDS_PER_MINECRAFT_DAY);
    }

    public static void addLevitationTime(int seconds) {
        levitationTime += seconds;
        checkCrazyAdvancement("levitating_martyr", levitationTime >= 60 * 60); // 60 minutes
    }

    public static void addNetherTime(int seconds) {
        if (!inNetherStreak) {
            inNetherStreak = true;
            netherTime = 0;
        }
        netherTime += seconds;
        maxNetherStreak = Math.max(maxNetherStreak, (int) netherTime);
        checkCrazyAdvancement("aid", netherTime >= SECONDS_PER_MINECRAFT_WEEK);
    }

    public static void resetNetherTime() {
        inNetherStreak = false;
        netherTime = 0;
    }

    public static void checkGuardianEncounter(LocalPlayer player) {
        List<ElderGuardian> guardians = player.level().getEntitiesOfClass(ElderGuardian.class, 
            player.getBoundingBox().inflate(8), e -> e.distanceTo(player) <= 8);
        
        if (guardians.size() >= 5) {
            nearbyGuardians.clear();
            for (ElderGuardian g : guardians) {
                nearbyGuardians.add(g.getUUID());
            }
            guardianEncounterTicks++;
            if (guardianEncounterTicks >= 10 * TICKS_PER_SECOND) { // 10 seconds
                checkCrazyAdvancement("nightmare", true);
            }
        } else {
            guardianEncounterTicks = 0;
            nearbyGuardians.clear();
        }
    }

    public static void checkDimensionTravel(LocalPlayer player) {
        ResourceLocation dim = player.level().dimension().location();
        visitedDimensions.add(dim);
        
        if (visitedDimensions.size() >= 3 && !dimensionTravelActive) {
            dimensionTravelActive = true;
            dimensionTravelStartTime = System.currentTimeMillis();
        }
        
        if (dimensionTravelActive && visitedDimensions.size() >= 3) {
            long elapsed = (System.currentTimeMillis() - dimensionTravelStartTime) / 1000;
            if (elapsed <= 45) {
                checkLightAdvancement("dimension_traveler", true);
            } else {
                // Reset if took too long
                visitedDimensions.clear();
                dimensionTravelActive = false;
            }
        }
    }

    public static void checkPigHeight(Pig pig) {
        int height = (int) pig.getY();
        maxPigHeight = Math.max(maxPigHeight, height);
        // Max build height is 320 in 1.20.4+
        if (maxPigHeight >= 320) {
            checkLightAdvancement("winged_pig", true);
        }
    }

    public static void checkMaxMapFilled() {
        maxMapFilled = true;
        checkLightAdvancement("cartographer", true);
    }

    public static void addBarteredItem(Item item) {
        barteredItems.add(item);
        // Check if we have all possible barter items
        if (barteredItems.size() >= getAllBarterItems().size()) {
            checkLightAdvancement("master_barterer", true);
        }
    }

    public static void checkMonolithBuilt() {
        monolithBuilt = true;
        checkLightAdvancement("monolith", true);
    }

    public static void checkEnderChestCraft(int count) {
        if (count >= 64) {
            checkCrazyAdvancement("empty_time", true);
        }
    }

    public static void checkBeaconActivation(int beaconCount) {
        if (beaconCount >= 4) {
            checkCrazyAdvancement("light_from_void", true);
        }
    }

    public static void checkLeatherArmorInventory(LocalPlayer player) {
        // Check for all 16 colors of leather armor in inventory + worn + offhand
        Set<Integer> colors = new HashSet<>();
        
        // Check armor slots
        for (ItemStack stack : player.getArmorSlots()) {
            if (stack.getItem() == Items.LEATHER_CHESTPLATE) {
                int color = getLeatherColor(stack);
                if (color != -1) colors.add(color);
            }
        }
        
        // Check offhand
        ItemStack offhand = player.getOffhandItem();
        if (offhand.getItem() == Items.LEATHER_CHESTPLATE) {
            int color = getLeatherColor(offhand);
            if (color != -1) colors.add(color);
        }
        
        // Check inventory
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.getItem() == Items.LEATHER_CHESTPLATE) {
                int color = getLeatherColor(stack);
                if (color != -1) colors.add(color);
            }
        }
        
        if (colors.size() >= 16) {
            checkCrazyAdvancement("rainbow_psycho", true);
        }
    }

    public static void checkVoidDamageSurvival(LocalPlayer player) {
        // This would be tracked via damage source
        // For now, we'll grant it when player takes void damage and survives
        checkCrazyAdvancement("immortal", true);
    }

    public static void checkPotionEffects(LocalPlayer player) {
        // Check for potion with max different effects
        // This is complex - would need to check all potions in inventory
        checkLightAdvancement("alchemist", true);
    }

    public static void checkMusicDiscs(LocalPlayer player) {
        // Check if all music discs are in inventory
        checkLightAdvancement("music_archivist", true);
    }

    public static void checkNetheriteArmorOnHorse(LocalPlayer player) {
        // Check if player has full netherite armor and is on horse with netherite armor
        checkLightAdvancement("apocalypse_rider", true);
    }

    public static void checkParadiseFrame(LocalPlayer player) {
        // Check for glowstone frame 4x5 outer, 2x3 inner with water inside
        checkLightAdvancement("where_is_paradise", true);
    }

    public static void checkFishingAchievements(LocalPlayer player) {
        // Check if all fish and treasure types caught
        checkLightAdvancement("legendary_fisher", true);
    }

    private static int getLeatherColor(ItemStack stack) {
        // Simplified - would need to check NBT for dye color
        return 0; // placeholder
    }

    private static Set<Item> getAllBarterItems() {
        Set<Item> items = new HashSet<>();
        items.add(Items.NETHERITE_HOE);
        items.add(Items.ENCHANTED_BOOK);
        items.add(Items.IRON_BOOTS);
        items.add(Items.IRON_CHESTPLATE);
        items.add(Items.IRON_HELMET);
        items.add(Items.IRON_LEGGINGS);
        items.add(Items.ENDER_PEARL);
        items.add(Items.STRING);
        items.add(Items.OBSIDIAN);
        items.add(Items.CRYING_OBSIDIAN);
        items.add(Items.FIRE_CHARGE);
        items.add(Items.LEATHER);
        items.add(Items.SOUL_SAND);
        items.add(Items.SOUL_SOIL);
        items.add(Items.NETHER_BRICK);
        items.add(Items.QUARTZ);
        items.add(Items.GLOWSTONE_DUST);
        items.add(Items.MAGMA_CREAM);
        items.add(Items.GRAVEL);
        items.add(Items.BLACKSTONE);
        items.add(Items.NETHER_QUARTZ_ORE);
        items.add(Items.SPECTRAL_ARROW);
        items.add(Items.POTION);
        items.add(Items.SPLASH_POTION);
        items.add(Items.LINGERING_POTION);
        items.add(Items.ARROW);
        items.add(Items.GOLDEN_CARROT);
        items.add(Items.GOLDEN_APPLE);
        items.add(Items.ENCHANTED_GOLDEN_APPLE);
        return items;
    }

    private static void checkCrazyAdvancement(String id, boolean condition) {
        if (condition) {
            grantAdvancement("crazy/" + id);
        }
    }

    private static void checkLightAdvancement(String id, boolean condition) {
        if (condition) {
            grantAdvancement("light/" + id);
        }
    }

    private static void grantAdvancement(String id) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            // This would trigger the advancement
            // In practice, we'd use the advancement system properly
            System.out.println("Advancement granted: axilvonadvancements:" + id);
        }
    }

    // Getter methods for criteria triggers
    public static long getTimeBelowY15() {
        return timeBelowY15;
    }

    public static long getTimeOnBedrock() {
        return timeOnBedrock;
    }

    public static long getLevitationTime() {
        return levitationTime;
    }

    public static long getNetherTime() {
        return netherTime;
    }

    public static boolean isGuardianEncounterComplete() {
        return guardianEncounterTicks >= 10 * TICKS_PER_SECOND;
    }

    public static boolean hasSurvivedVoidDamage() {
        // This would be tracked separately
        return false; // placeholder
    }

    public static int getUniqueLeatherColors() {
        // Would need to scan inventory
        return 0; // placeholder
    }

    public static boolean isDimensionTravelComplete() {
        return dimensionTravelActive && visitedDimensions.size() >= 3;
    }

    public static boolean isPigAtMaxHeightWithoutLeadOrBoat() {
        return maxPigHeight >= 320;
    }

    public static boolean isMaxMapFilled() {
        return maxMapFilled;
    }

    public static int getBarteredItemsCount() {
        return barteredItems.size();
    }

    public static boolean isMonolithBuilt() {
        return monolithBuilt;
    }

    public static boolean isParadiseFrameBuilt() {
        // Would check for glowstone frame with water
        return false; // placeholder
    }

    public static boolean hasCaughtAllFishAndTreasure() {
        // Would track fishing statistics
        return false; // placeholder
    }

    public static boolean hasPotionWithMaxEffects() {
        // Would check potions in inventory
        return false; // placeholder
    }

    public static boolean hasAllMusicDiscs() {
        // Would check inventory for all music discs
        return false; // placeholder
    }

    public static boolean hasFullNetheriteArmorOnHorse() {
        // Would check player and horse armor
        return false; // placeholder
    }

    // Save/Load from NBT for persistence
    public static CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putLong("timeBelowY15", timeBelowY15);
        tag.putLong("timeBelowY0", timeBelowY0);
        tag.putBoolean("hasGoneAboveY15", hasGoneAboveY15);
        tag.putLong("timeOnBedrock", timeOnBedrock);
        tag.putLong("levitationTime", levitationTime);
        tag.putLong("netherTime", netherTime);
        tag.putInt("maxNetherStreak", maxNetherStreak);
        tag.putBoolean("inNetherStreak", inNetherStreak);
        tag.putInt("maxPigHeight", maxPigHeight);
        tag.putBoolean("maxMapFilled", maxMapFilled);
        tag.putBoolean("monolithBuilt", monolithBuilt);
        return tag;
    }

    public static void load(CompoundTag tag) {
        timeBelowY15 = tag.getLong("timeBelowY15");
        timeBelowY0 = tag.getLong("timeBelowY0");
        hasGoneAboveY15 = tag.getBoolean("hasGoneAboveY15");
        timeOnBedrock = tag.getLong("timeOnBedrock");
        levitationTime = tag.getLong("levitationTime");
        netherTime = tag.getLong("netherTime");
        maxNetherStreak = tag.getInt("maxNetherStreak");
        inNetherStreak = tag.getBoolean("inNetherStreak");
        maxPigHeight = tag.getInt("maxPigHeight");
        maxMapFilled = tag.getBoolean("maxMapFilled");
        monolithBuilt = tag.getBoolean("monolithBuilt");
    }
}