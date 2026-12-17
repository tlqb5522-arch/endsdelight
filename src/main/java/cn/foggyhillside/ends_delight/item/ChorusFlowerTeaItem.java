package cn.foggyhillside.ends_delight.item;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// Trà hoa chorus: giải Bay lên, ngồi xuống lúc uống thì dịch chuyển.
public class ChorusFlowerTeaItem extends BubbleTeaItem {

    public ChorusFlowerTeaItem(Properties properties) {
        super(properties, true, true);
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        consumer.removeEffect(MobEffects.LEVITATION);
        super.affectConsumer(stack, level, consumer);
    }
}
