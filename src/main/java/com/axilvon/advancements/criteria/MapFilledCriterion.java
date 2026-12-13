package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class MapFilledCriterion extends SimpleCriterionTrigger<MapFilledCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "map_filled");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredScale = json.has("required_scale") ? json.get("required_scale").getAsInt() : 4;
        return new TriggerInstance(entityPredicate, requiredScale);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredScale;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredScale) {
            super(ID, entityPredicate);
            this.requiredScale = requiredScale;
        }

        public boolean matches() {
            return AdvancementTracker.isMaxMapFilled();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_scale", requiredScale);
            return json;
        }
    }
}