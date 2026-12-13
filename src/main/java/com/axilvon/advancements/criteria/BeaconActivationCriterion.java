package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class BeaconActivationCriterion extends SimpleCriterionTrigger<BeaconActivationCriterion.TriggerInstance> {
    public static final ResourceLocation ID = new ResourceLocation("axilvonadvancements", "beacon_activation");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, EntityPredicate.Composite entityPredicate, DeserializationContext context) {
        int requiredBeacons = json.has("required_beacons") ? json.get("required_beacons").getAsInt() : 4;
        int requiredY = json.has("required_y") ? json.get("required_y").getAsInt() : -64;
        return new TriggerInstance(entityPredicate, requiredBeacons, requiredY);
    }

    public void trigger(ServerPlayer player, int beaconCount, int yLevel) {
        this.trigger(player, instance -> instance.matches(beaconCount, yLevel));
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final int requiredBeacons;
        private final int requiredY;

        public TriggerInstance(EntityPredicate.Composite entityPredicate, int requiredBeacons, int requiredY) {
            super(ID, entityPredicate);
            this.requiredBeacons = requiredBeacons;
            this.requiredY = requiredY;
        }

        public boolean matches(int beaconCount, int yLevel) {
            return beaconCount >= requiredBeacons && yLevel <= requiredY;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.addProperty("required_beacons", requiredBeacons);
            json.addProperty("required_y", requiredY);
            return json;
        }
    }
}