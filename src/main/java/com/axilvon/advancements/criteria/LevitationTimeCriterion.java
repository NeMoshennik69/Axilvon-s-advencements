package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class LevitationTimeCriterion extends SimpleCriterionTrigger<LevitationTimeCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "levitation_time");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredMinutes = json.has("required_minutes") ? json.get("required_minutes").getAsInt() : 60;
        return new TriggerInstance(entityPredicate, requiredMinutes);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredMinutes;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredMinutes) {
            super(ID, entityPredicate);
            this.requiredMinutes = requiredMinutes;
        }

        public boolean matches() {
            long secondsRequired = (long) requiredMinutes * 60L;
            return AdvancementTracker.getLevitationTime() >= secondsRequired;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_minutes", requiredMinutes);
            return json;
        }
    }
}