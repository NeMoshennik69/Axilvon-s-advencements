package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class PotionEffectsCriterion extends SimpleCriterionTrigger<PotionEffectsCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "potion_effects");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredEffects = json.has("required_effects") ? json.get("required_effects").getAsInt() : 10;
        return new TriggerInstance(entityPredicate, requiredEffects);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredEffects;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredEffects) {
            super(ID, entityPredicate);
            this.requiredEffects = requiredEffects;
        }

        public boolean matches() {
            return AdvancementTracker.hasPotionWithMaxEffects();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_effects", requiredEffects);
            return json;
        }
    }
}