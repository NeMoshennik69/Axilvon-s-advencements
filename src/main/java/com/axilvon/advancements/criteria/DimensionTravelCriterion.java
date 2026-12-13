package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class DimensionTravelCriterion extends SimpleCriterionTrigger<DimensionTravelCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "dimension_travel");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredSeconds = json.has("required_seconds") ? json.get("required_seconds").getAsInt() : 45;
        return new TriggerInstance(entityPredicate, requiredSeconds);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredSeconds;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredSeconds) {
            super(ID, entityPredicate);
            this.requiredSeconds = requiredSeconds;
        }

        public boolean matches() {
            return AdvancementTracker.isDimensionTravelComplete();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_seconds", requiredSeconds);
            return json;
        }
    }
}