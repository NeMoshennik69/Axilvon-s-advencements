package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import java.util.Optional;

public class TimeBelowYCriterion extends SimpleCriterionTrigger<TimeBelowYCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "time_below_y");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int targetY = json.has("target_y") ? json.get("target_y").getAsInt() : 15;
        int requiredDays = json.has("required_days") ? json.get("required_days").getAsInt() : 100;
        boolean continuous = json.has("continuous") && json.get("continuous").getAsBoolean();
        return new TriggerInstance(entityPredicate, targetY, requiredDays, continuous);
    }

    public void trigger(ServerPlayer player, int currentY, Level level) {
        if (level.dimension() == Level.OVERWORLD && currentY < 15) {
            this.trigger(player, instance -> instance.matches(currentY));
        }
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int targetY;
        private final int requiredDays;
        private final boolean continuous;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int targetY, int requiredDays, boolean continuous) {
            super(ID, entityPredicate);
            this.targetY = targetY;
            this.requiredDays = requiredDays;
            this.continuous = continuous;
        }

        public boolean matches(int currentY) {
            // Check if player meets the criteria
            long secondsRequired = (long) requiredDays * 24000L / 20L; // Minecraft days to seconds
            return AdvancementTracker.getTimeBelowY15() >= secondsRequired;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("target_y", targetY);
            json.addProperty("required_days", requiredDays);
            json.addProperty("continuous", continuous);
            return json;
        }
    }
}