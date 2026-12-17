package cn.foggyhillside.ends_delight.item;

import cn.foggyhillside.ends_delight.utility.Utils;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

// Đồ uống từ quả chorus: uống xong dịch chuyển ngẫu nhiên. 26.3: FD bỏ DrinkableItem, đồ uống là ConsumableItem
// với component Consumable kiểu uống.
public class DrinkableChorusItem extends ConsumableItem {

    public DrinkableChorusItem(Properties properties) {
        super(properties);
    }

    public DrinkableChorusItem(Properties properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
        super(properties, hasFoodEffectTooltip, hasCustomTooltip);
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        Utils.chorusTeleport(stack, level, consumer);
    }
}
