package cn.foggyhillside.ends_delight.registry;

import cn.foggyhillside.ends_delight.EndsDelight;
import cn.foggyhillside.ends_delight.worldgen.ChorusSucculentFeature;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;

public final class ModBiomeFeatures {
    private ModBiomeFeatures() {
    }

    public static final Feature<CountConfiguration> CHORUS_SUCCULENT = Registry.register(BuiltInRegistries.FEATURE,
            EndsDelight.id("chorus_succulent"), new ChorusSucculentFeature(CountConfiguration.CODEC));

    public static void touch() {
    }
}
