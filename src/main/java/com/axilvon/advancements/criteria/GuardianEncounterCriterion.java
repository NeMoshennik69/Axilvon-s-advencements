package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class GuardianEncounterCriterion extends SimpleCriterionTrigger<GuardianEncounterCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "guardian_encounter");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredGuardians = json.has("required_guardians") ? json.get("required_guardians").getAsInt() : 5;
        int requiredSeconds = json.has("required_seconds") ? json.get("required_seconds").getAsInt() : 10;
        double maxDistance = json.has("max_distance") ? json.get("max_distance").getAsDouble() : 8.0;
        return new TriggerInstance(entityPredicate, requiredGuardians, requiredSeconds, maxDistance);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredGuardians;
        private final int requiredSeconds;
        private final double maxDistance;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredGuardians, int requiredSeconds, double maxDistance) {
            super(ID, entityPredicate);
            this.requiredGuardians = requiredGuardians;
            this.requiredSeconds = requiredSeconds;
            this.maxDistance = maxDistance;
        }

        public boolean matches() {
            return AdvancementTracker.isGuardianEncounterComplete();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_guardians", requiredGuardians);
            json.addProperty("required_seconds", requiredSeconds);
            json.addProperty("max_distance", maxDistance);
            return json;
        }
    }
}