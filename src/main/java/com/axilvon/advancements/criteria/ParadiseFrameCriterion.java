package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class ParadiseFrameCriterion extends SimpleCriterionTrigger<ParadiseFrameCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "paradise_frame");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        return new TriggerInstance(entityPredicate);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        public TriggerInstance(EntityPredicate.Composite entityPredicate) {
            super(ID, entityPredicate);
        }

        public boolean matches() {
            return AdvancementTracker.isParadiseFrameBuilt();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            return super.serializeToJson(context);
        }
    }
}