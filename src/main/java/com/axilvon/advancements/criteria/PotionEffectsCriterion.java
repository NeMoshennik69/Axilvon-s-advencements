package com.axilvon.advancements.criteria;

import com.axilvon.advancements.AdvancementTracker;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.criterion.ContextAwarePredicate;
import net.minecraft.advancements.criterion.EntityPredicate;
import net.minecraft.advancements.criterion.SimpleCriterionTrigger;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class PotionEffectsCriterion extends SimpleCriterionTrigger<PotionEffectsCriterion.TriggerInstance> {
    public static final Identifier ID = Identifier.fromNamespaceAndPath("axilvonadvancements", "potion_effects");

    @Override
    public Codec<TriggerInstance> codec() {
        return TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, TriggerInstance::matches);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, int requiredEffects) implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(TriggerInstance::player),
                Codec.INT.optionalFieldOf("required_effects", 10).forGetter(TriggerInstance::requiredEffects)
        ).apply(instance, TriggerInstance::new));

        public boolean matches() {
            return AdvancementTracker.hasPotionWithMaxEffects();
        }
    }
}
