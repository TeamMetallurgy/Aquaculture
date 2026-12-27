package com.teammetallurgy.aquaculture.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nonnull;
import java.util.Optional;
import java.util.Set;

public record BiomeTagCheck(Optional<BiomeTagPredicate> predicate) implements LootItemCondition.ContextUser {
    public static final MapCodec<BiomeTagCheck> CODEC = RecordCodecBuilder.mapCodec(rb -> rb.group(
            BiomeTagPredicate.CODEC.optionalFieldOf("predicate").forGetter(BiomeTagCheck::predicate)
    ).apply(rb, BiomeTagCheck::new));

    @Override
    public boolean test(LootContext context) {
        Vec3 pos = context.getOptional(LootContextParams.ORIGIN);
        return pos != null && this.predicate.isPresent() && this.predicate.get().matches(context.getLevel(), pos.x(), pos.y(), pos.z());
    }

    @Override
    @Nonnull
    public MapCodec<BiomeTagCheck> codec() {
        return CODEC;
    }

    @Override
    @Nonnull
    public Set<ContextKey<?>> requiredContextParams() {
        return Set.of(LootContextParams.ORIGIN);
    }

    @Override
    public void validate(@Nonnull ValidationContext context) {
    }
}