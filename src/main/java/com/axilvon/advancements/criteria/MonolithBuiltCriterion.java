package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class MonolithBuiltCriterion extends SimpleCriterionTrigger<MonolithBuiltCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "monolith_built");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int minY = json.has("min_y") ? json.get("min_y").getAsInt() : -64;
        int maxY = json.has("max_y") ? json.get("max_y").getAsInt() : 320;
        int width = json.has("width") ? json.get("width").getAsInt() : 2;
        return new TriggerInstance(entityPredicate, minY, maxY, width);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int minY;
        private final int maxY;
        private final int width;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int minY, int maxY, int width) {
            super(ID, entityPredicate);
            this.minY = minY;
            this.maxY = maxY;
            this.width = width;
        }

        public boolean matches() {
            return AdvancementTracker.isMonolithBuilt();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("min_y", minY);
            json.addProperty("max_y", maxY);
            json.addProperty("width", width);
            return json;
        }
    }
}