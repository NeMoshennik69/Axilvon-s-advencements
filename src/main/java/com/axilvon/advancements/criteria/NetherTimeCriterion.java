package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class NetherTimeCriterion extends SimpleCriterionTrigger<NetherTimeCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "nether_time");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredDays = json.has("required_days") ? json.get("required_days").getAsInt() : 7;
        boolean continuous = json.has("continuous") && json.get("continuous").getAsBoolean();
        return new TriggerInstance(entityPredicate, requiredDays, continuous);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredDays;
        private final boolean continuous;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredDays, boolean continuous) {
            super(ID, entityPredicate);
            this.requiredDays = requiredDays;
            this.continuous = continuous;
        }

        public boolean matches() {
            long secondsRequired = (long) requiredDays * 24000L / 20L;
            return AdvancementTracker.getNetherTime() >= secondsRequired;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_days", requiredDays);
            json.addProperty("continuous", continuous);
            return json;
        }
    }
}