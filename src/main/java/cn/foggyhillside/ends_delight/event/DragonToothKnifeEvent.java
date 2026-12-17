package cn.foggyhillside.ends_delight.event;

import cn.foggyhillside.ends_delight.EDCommonConfigs;
import cn.foggyhillside.ends_delight.registry.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

// Dao răng rồng: gây gấp 3,5 lần sát thương lên sinh vật vùng End (danh sách trong cấu hình).
public final class DragonToothKnifeEvent {
    private DragonToothKnifeEvent() {
    }

    public static float onAttackEndMobs(LivingEntity target, DamageSource source, float amount) {
        if (!(source.getEntity() instanceof LivingEntity attacker) || !attacker.getMainHandItem().is(ModItems.DRAGON_TOOTH_KNIFE)) {
            return amount;
        }
        Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(target.getType());
        for (String endMob : EDCommonConfigs.END_MOBS.get()) {
            if (id.equals(Identifier.tryParse(endMob))) {
                return amount * 3.5F;
            }
        }
        return amount;
    }
}
