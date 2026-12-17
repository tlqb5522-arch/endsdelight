package cn.foggyhillside.ends_delight.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// Trà sữa: chỉ dịch chuyển khi đang ngồi xuống lúc uống.
public class BubbleTeaItem extends DrinkableChorusItem {

    public BubbleTeaItem(Properties properties) {
        super(properties);
    }

    public BubbleTeaItem(Properties properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
        super(properties, hasFoodEffectTooltip, hasCustomTooltip);
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        if (consumer.isShiftKeyDown()) {
            super.affectConsumer(stack, level, consumer);
        }
    }
}
