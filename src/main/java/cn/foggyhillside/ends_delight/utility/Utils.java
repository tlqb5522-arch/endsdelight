package cn.foggyhillside.ends_delight.utility;

import cn.foggyhillside.ends_delight.EDCommonConfigs;
import cn.foggyhillside.ends_delight.registry.EDModDamageTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.consume_effects.TeleportRandomlyConsumeEffect;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.registry.ModDamageTypes;

// 26.3: dịch chuyển dùng chung hiệu ứng ăn Quả chorus của vanilla (tìm chỗ đứng, tiếng, hạt, thời gian chờ).
public final class Utils {
    private Utils() {
    }

    public static boolean chorusTeleport(ItemStack stack, Level level, LivingEntity consumer) {
        if (level.isClientSide()) {
            return false;
        }
        return new TeleportRandomlyConsumeEffect().apply(level, stack, consumer);
    }

    // Ăn một miếng bánh chorus đặt trên bàn (không có vật phẩm trong tay).
    public static void blockChorusTeleport(Level level, LivingEntity consumer) {
        if (level.isClientSide()) {
            return;
        }
        new TeleportRandomlyConsumeEffect().apply(level, ItemStack.EMPTY, consumer);
    }

    // Sụn Enderman: dịch chuyển xa hơn (theo cấu hình), rồi mất máu theo tỉ lệ; máu dưới 30% thì mất nặng hơn.
    public static void gristleTeleport(ItemStack stack, Level level, LivingEntity consumer, float damage) {
        if (!(level instanceof ServerLevel server)) {
            return;
        }
        float range = EDCommonConfigs.TELEPORT_RANGE_SIZE.get();
        if (!new TeleportRandomlyConsumeEffect(range, true).apply(level, stack, consumer)) {
            return;
        }
        if (consumer instanceof Player player && !player.isCreative()) {
            float health = player.getHealth();
            float amount = health < player.getMaxHealth() * 0.3F ? health * 1.5F : health * damage;
            player.hurtServer(server, ModDamageTypes.getSimpleDamageSource(level, EDModDamageTypes.ENDERMAN_GRISTLE_TELEPORT), amount);
        }
    }
}
