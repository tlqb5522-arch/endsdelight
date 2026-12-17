package cn.foggyhillside.ends_delight.item;

import cn.foggyhillside.ends_delight.utility.Utils;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

// Món làm từ quả chorus: ăn xong dịch chuyển ngẫu nhiên như Quả chorus (shift = chỉ khi đang ngồi xuống).
public class ConsumableChorusItem extends ConsumableItem {
    private final boolean shift;

    public ConsumableChorusItem(Properties properties, boolean hasFoodEffectTooltip, boolean shift) {
        super(properties, hasFoodEffectTooltip);
        this.shift = shift;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        if (!shift || consumer.isShiftKeyDown()) {
            Utils.chorusTeleport(stack, level, consumer);
        }
    }
}
