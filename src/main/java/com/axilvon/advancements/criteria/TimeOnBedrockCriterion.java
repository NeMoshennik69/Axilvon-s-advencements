package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

public class TimeOnBedrockCriterion extends SimpleCriterionTrigger<TimeOnBedrockCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "time_on_bedrock");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredDays = json.has("required_days") ? json.get("required_days").getAsInt() : 7;
        return new TriggerInstance(entityPredicate, requiredDays);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredDays;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredDays) {
            super(ID, entityPredicate);
            this.requiredDays = requiredDays;
        }

        public boolean matches() {
            long secondsRequired = (long) requiredDays * 24000L / 20L;
            return AdvancementTracker.getTimeOnBedrock() >= secondsRequired;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_days", requiredDays);
            return json;
        }
    }
}