package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class MusicDiscsCriterion extends SimpleCriterionTrigger<MusicDiscsCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "music_discs");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredDiscs = json.has("required_discs") ? json.get("required_discs").getAsInt() : 15;
        return new TriggerInstance(entityPredicate, requiredDiscs);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredDiscs;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredDiscs) {
            super(ID, entityPredicate);
            this.requiredDiscs = requiredDiscs;
        }

        public boolean matches() {
            return AdvancementTracker.hasAllMusicDiscs();
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_discs", requiredDiscs);
            return json;
        }
    }
}