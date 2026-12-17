package cn.foggyhillside.ends_delight.mixin;

import cn.foggyhillside.ends_delight.event.DragonToothKnifeEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// 26.3: sửa sát thương ngay đầu hurtServer (cùng cách FD làm cho Đâm lén), thay ba chỗ trong actuallyHurt của bản cũ.
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true)
    private float ends_delight$dragonToothKnife(float amount, ServerLevel level, DamageSource source) {
        if (amount <= 0) {
            return amount;
        }
        return DragonToothKnifeEvent.onAttackEndMobs((LivingEntity) (Object) this, source, amount);
    }
}
