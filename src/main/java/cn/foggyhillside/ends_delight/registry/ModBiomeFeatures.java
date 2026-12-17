package cn.foggyhillside.ends_delight.registry;

import cn.foggyhillside.ends_delight.EndsDelight;
import cn.foggyhillside.ends_delight.worldgen.ChorusSucculentFeature;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

// 26.3: đăng ký kiểu feature (MapCodec) vào FEATURE_TYPE; file worldgen/feature/*.json chỉ ghi "type".
public final class ModBiomeFeatures {
    private ModBiomeFeatures() {
    }

    public static final MapCodec<ChorusSucculentFeature> CHORUS_SUCCULENT = Registry.register(BuiltInRegistries.FEATURE_TYPE,
            EndsDelight.id("chorus_succulent"), ChorusSucculentFeature.CODEC);

    public static void touch() {
    }
}
