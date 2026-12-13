package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class EnderChestCraftCriterion extends SimpleCriterionTrigger<EnderChestCraftCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "ender_chest_craft");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredCount = json.has("required_count") ? json.get("required_count").getAsInt() : 64;
        return new TriggerInstance(entityPredicate, requiredCount);
    }

    public void trigger(ServerPlayer player, int count) {
        this.trigger(player, instance -> instance.matches(count));
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredCount;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredCount) {
            super(ID, entityPredicate);
            this.requiredCount = requiredCount;
        }

        public boolean matches(int count) {
            return count >= requiredCount;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_count", requiredCount);
            return json;
        }
    }
}