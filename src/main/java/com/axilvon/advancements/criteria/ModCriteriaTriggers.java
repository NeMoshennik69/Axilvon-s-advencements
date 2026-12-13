package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AxilvonAdvancementsClient;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(modid = AxilvonAdvancementsClient.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModCriteriaTriggers {
    public static final SimpleCriterionTrigger<TimeBelowYCriterion.TriggerInstance> TIME_BELOW_Y15 = 
        register("time_below_y15", new TimeBelowYCriterion());
    
    public static final SimpleCriterionTrigger<TimeBelowYCriterion.TriggerInstance> TIME_BELOW_Y0 = 
        register("time_below_y0", new TimeBelowYCriterion());
    
    public static final SimpleCriterionTrigger<TimeOnBedrockCriterion.TriggerInstance> TIME_ON_BEDROCK = 
        register("time_on_bedrock", new TimeOnBedrockCriterion());
    
    public static final SimpleCriterionTrigger<LevitationTimeCriterion.TriggerInstance> LEVITATION_TIME = 
        register("levitation_time", new LevitationTimeCriterion());
    
    public static final SimpleCriterionTrigger<NetherTimeCriterion.TriggerInstance> NETHER_TIME = 
        register("nether_time", new NetherTimeCriterion());
    
    public static final SimpleCriterionTrigger<GuardianEncounterCriterion.TriggerInstance> GUARDIAN_ENCOUNTER = 
        register("guardian_encounter", new GuardianEncounterCriterion());
    
    public static final SimpleCriterionTrigger<VoidDamageSurvivalCriterion.TriggerInstance> VOID_DAMAGE_SURVIVAL = 
        register("void_damage_survival", new VoidDamageSurvivalCriterion());
    
    public static final SimpleCriterionTrigger<EnderChestCraftCriterion.TriggerInstance> ENDER_CHEST_CRAFT = 
        register("ender_chest_craft", new EnderChestCraftCriterion());
    
    public static final SimpleCriterionTrigger<BeaconActivationCriterion.TriggerInstance> BEACON_ACTIVATION = 
        register("beacon_activation", new BeaconActivationCriterion());
    
    public static final SimpleCriterionTrigger<LeatherArmorInventoryCriterion.TriggerInstance> LEATHER_ARMOR_INVENTORY = 
        register("leather_armor_inventory", new LeatherArmorInventoryCriterion());
    
    public static final SimpleCriterionTrigger<DimensionTravelCriterion.TriggerInstance> DIMENSION_TRAVEL = 
        register("dimension_travel", new DimensionTravelCriterion());
    
    public static final SimpleCriterionTrigger<PigHeightCriterion.TriggerInstance> PIG_HEIGHT = 
        register("pig_height", new PigHeightCriterion());
    
    public static final SimpleCriterionTrigger<MapFilledCriterion.TriggerInstance> MAP_FILLED = 
        register("map_filled", new MapFilledCriterion());
    
    public static final SimpleCriterionTrigger<BarterItemsCriterion.TriggerInstance> BARTER_ITEMS = 
        register("barter_items", new BarterItemsCriterion());
    
    public static final SimpleCriterionTrigger<MonolithBuiltCriterion.TriggerInstance> MONOLITH_BUILT = 
        register("monolith_built", new MonolithBuiltCriterion());
    
    public static final SimpleCriterionTrigger<ParadiseFrameCriterion.TriggerInstance> PARADISE_FRAME = 
        register("paradise_frame", new ParadiseFrameCriterion());
    
    public static final SimpleCriterionTrigger<FishingAchievementCriterion.TriggerInstance> FISHING_ACHIEVEMENT = 
        register("fishing_achievement", new FishingAchievementCriterion());
    
    public static final SimpleCriterionTrigger<PotionEffectsCriterion.TriggerInstance> POTION_EFFECTS = 
        register("potion_effects", new PotionEffectsCriterion());
    
    public static final SimpleCriterionTrigger<MusicDiscsCriterion.TriggerInstance> MUSIC_DISCS = 
        register("music_discs", new MusicDiscsCriterion());
    
    public static final SimpleCriterionTrigger<NetheriteArmorHorseCriterion.TriggerInstance> NETHERITE_ARMOR_HORSE = 
        register("netherite_armor_horse", new NetheriteArmorHorseCriterion());

    private static <T extends SimpleCriterionTrigger<?>> T register(String name, T trigger) {
        return trigger;
    }

    @SubscribeEvent
    public static void registerTriggers(RegisterEvent event) {
        if (event.getRegistryKey().equals(net.minecraft.core.registries.Registries.TRIGGER_TYPES)) {
            // Register all custom triggers
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "time_below_y15"), TIME_BELOW_Y15);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "time_below_y0"), TIME_BELOW_Y0);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "time_on_bedrock"), TIME_ON_BEDROCK);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "levitation_time"), LEVITATION_TIME);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "nether_time"), NETHER_TIME);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "guardian_encounter"), GUARDIAN_ENCOUNTER);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "void_damage_survival"), VOID_DAMAGE_SURVIVAL);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "ender_chest_craft"), ENDER_CHEST_CRAFT);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "beacon_activation"), BEACON_ACTIVATION);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "leather_armor_inventory"), LEATHER_ARMOR_INVENTORY);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "dimension_travel"), DIMENSION_TRAVEL);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "pig_height"), PIG_HEIGHT);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "map_filled"), MAP_FILLED);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "barter_items"), BARTER_ITEMS);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "monolith_built"), MONOLITH_BUILT);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "paradise_frame"), PARADISE_FRAME);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "fishing_achievement"), FISHING_ACHIEVEMENT);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "potion_effects"), POTION_EFFECTS);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "music_discs"), MUSIC_DISCS);
            event.register(new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "netherite_armor_horse"), NETHERITE_ARMOR_HORSE);
        }
    }
}