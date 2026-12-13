package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class PigHeightCriterion extends SimpleCriterionTrigger<PigHeightCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "pig_height");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredHeight = json.has("required_height") ? json.get("required_height").getAsInt() : 320;
        return new TriggerInstance(entityPredicate, requiredHeight);
    }

    public void trigger(ServerPlayer player, int height) {
        this.trigger(player, instance -> instance.matches(height));
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredHeight;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredHeight) {
            super(ID, entityPredicate);
            this.requiredHeight = requiredHeight;
        }

        public boolean matches(int height) {
            return height >= requiredHeight && AdvancementTracker.isPigAtMaxHeightWithoutLeadOrBoat();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_height", requiredHeight);
            return json;
        }
    }
}