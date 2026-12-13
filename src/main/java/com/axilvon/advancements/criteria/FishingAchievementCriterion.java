package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class FishingAchievementCriterion extends SimpleCriterionTrigger<FishingAchievementCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "fishing_achievement");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredFish = json.has("required_fish") ? json.get("required_fish").getAsInt() : 4;
        int requiredTreasure = json.has("required_treasure") ? json.get("required_treasure").getAsInt() : 6;
        return new TriggerInstance(entityPredicate, requiredFish, requiredTreasure);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredFish;
        private final int requiredTreasure;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredFish, int requiredTreasure) {
            super(ID, entityPredicate);
            this.requiredFish = requiredFish;
            this.requiredTreasure = requiredTreasure;
        }

        public boolean matches() {
            return AdvancementTracker.hasCaughtAllFishAndTreasure();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_fish", requiredFish);
            json.addProperty("required_treasure", requiredTreasure);
            return json;
        }
    }
}