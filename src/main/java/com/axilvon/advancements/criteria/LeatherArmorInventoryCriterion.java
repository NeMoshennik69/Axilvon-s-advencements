package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class LeatherArmorInventoryCriterion extends SimpleCriterionTrigger<LeatherArmorInventoryCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "leather_armor_inventory");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredColors = json.has("required_colors") ? json.get("required_colors").getAsInt() : 16;
        return new TriggerInstance(entityPredicate, requiredColors);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredColors;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredColors) {
            super(ID, entityPredicate);
            this.requiredColors = requiredColors;
        }

        public boolean matches() {
            return AdvancementTracker.getUniqueLeatherColors() >= requiredColors;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_colors", requiredColors);
            return json;
        }
    }
}