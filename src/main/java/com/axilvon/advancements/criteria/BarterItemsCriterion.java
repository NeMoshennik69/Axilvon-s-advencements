package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class BarterItemsCriterion extends SimpleCriterionTrigger<BarterItemsCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "barter_items");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredItems = json.has("required_items") ? json.get("required_items").getAsInt() : 30;
        return new TriggerInstance(entityPredicate, requiredItems);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredItems;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredItems) {
            super(ID, entityPredicate);
            this.requiredItems = requiredItems;
        }

        public boolean matches() {
            return AdvancementTracker.getBarteredItemsCount() >= requiredItems;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_items", requiredItems);
            return json;
        }
    }
}