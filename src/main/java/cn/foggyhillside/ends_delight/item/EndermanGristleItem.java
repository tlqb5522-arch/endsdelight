package cn.foggyhillside.ends_delight.item;

import cn.foggyhillside.ends_delight.EDCommonConfigs;
import cn.foggyhillside.ends_delight.utility.Utils;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

// Sụn Enderman: ăn xong dịch chuyển xa (theo cấu hình) và mất một phần máu (shift = chỉ khi đang ngồi xuống).
public class EndermanGristleItem extends ConsumableItem {
    private final float damage;
    private final boolean shift;

    public EndermanGristleItem(Properties properties, float damage, boolean shift, boolean hasFoodEffectTooltip) {
        super(properties, hasFoodEffectTooltip);
        this.damage = damage;
        this.shift = shift;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        if (EDCommonConfigs.GRISTLE_TELEPORT.get() && (!shift || consumer.isShiftKeyDown())) {
            Utils.gristleTeleport(stack, level, consumer, damage);
        }
    }
}
