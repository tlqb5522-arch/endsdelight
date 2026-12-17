package cn.foggyhillside.ends_delight;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ExtinguishConsumeEffect;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.registry.ModEffects;

// 26.3: hiệu ứng khi ăn/uống nằm trong component Consumable, không còn trong FoodProperties.
// "fast()" của bản cũ = ăn trong 0,8 giây.
public final class EDFoodValues {
    private EDFoodValues() {
    }

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }

    private static FoodProperties always(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).alwaysEdible().build();
    }

    private static MobEffectInstance fx(net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect, int seconds, int amplifier) {
        return new MobEffectInstance(effect, seconds * 20, amplifier);
    }

    private static Consumable eat(boolean fast, MobEffectInstance... effects) {
        Consumable.Builder builder = Consumables.defaultFood();
        if (fast) {
            builder.consumeSeconds(0.8F);
        }
        for (MobEffectInstance effect : effects) {
            builder.onConsume(new ApplyStatusEffectsConsumeEffect(effect, 1.0F));
        }
        return builder.build();
    }

    private static Consumable drink(MobEffectInstance... effects) {
        Consumable.Builder builder = Consumables.defaultDrink();
        for (MobEffectInstance effect : effects) {
            builder.onConsume(new ApplyStatusEffectsConsumeEffect(effect, 1.0F));
        }
        return builder.build();
    }

    // ---------- Thức ăn (độ no, độ bão hòa) ----------
    public static final FoodProperties CHORUS_FRUIT_GRAIN = food(1, 0.6F);
    public static final FoodProperties CHORUS_FRUIT_MILK_TEA = always(6, 0.5F);
    public static final FoodProperties BUBBLE_TEA = always(8, 0.5F);
    public static final FoodProperties DRINK = new FoodProperties.Builder().alwaysEdible().build();
    public static final FoodProperties SHULKER_MEAT = always(4, 0.5F);
    public static final FoodProperties SHULKER_MEAT_SLICE = always(2, 0.6F);
    public static final FoodProperties STIR_FRIED_SHULKER_MEAT = always(10, 0.8F);
    public static final FoodProperties FRIED_DRAGON_EGG = always(20, 0.5F);
    public static final FoodProperties DRAGON_LEG = food(8, 0.6F);
    public static final FoodProperties SMOKED_DRAGON_LEG = food(15, 0.6F);
    public static final FoodProperties CHORUS_FRUIT_POPSICLE = always(3, 0.2F);
    public static final FoodProperties DRAGON_BREATH_AND_CHORUS_SOUP = always(16, 0.6F);
    public static final FoodProperties LIQUID_DRAGON_EGG = always(14, 0.5F);
    public static final FoodProperties STUFFED_RICE_CAKE = always(6, 0.7F);
    public static final FoodProperties RAW_ENDERMITE_MEAT = food(3, 0.6F);
    public static final FoodProperties DRIED_ENDERMITE_MEAT = food(5, 0.6F);
    public static final FoodProperties RAW_DRAGON_MEAT = food(8, 0.6F);
    public static final FoodProperties END_BARBECUE_STICK = always(10, 0.7F);
    public static final FoodProperties ROASTED_DRAGON_MEAT = food(15, 0.6F);
    public static final FoodProperties ROASTED_SHULKER_MEAT = always(6, 0.5F);
    public static final FoodProperties ROASTED_SHULKER_MEAT_SLICE = always(3, 0.8F);
    public static final FoodProperties RAW_DRAGON_MEAT_CUTS = food(3, 0.6F);
    public static final FoodProperties ROASTED_DRAGON_MEAT_CUTS = food(6, 0.6F);
    public static final FoodProperties DRAGON_MEAT_STEW = food(10, 0.6F);
    public static final FoodProperties CHORUS_SUCCULENT = food(2, 0.8F);
    public static final FoodProperties END_MIXED_SALAD = food(10, 0.6F);
    public static final FoodProperties ASSORTED_SALAD = food(14, 0.5F);
    public static final FoodProperties CHORUS_FLOWER_PIE = food(4, 0.6F);
    public static final FoodProperties STEAMED_DRAGON_EGG = food(12, 0.6F);
    public static final FoodProperties GRILLED_SHULKER = food(8, 0.6F);
    public static final FoodProperties ROASTED_DRAGON_STEAK = always(18, 0.5F);
    public static final FoodProperties CHORUS_SAUCE = food(3, 0.5F);
    public static final FoodProperties CHORUS_COOKIE = food(2, 0.6F);
    public static final FoodProperties ENDER_CONGEE = always(10, 0.6F);
    public static final FoodProperties DRAGON_LEG_WITH_SAUCE = food(10, 0.7F);
    public static final FoodProperties ENDERMAN_GRISTLE = always(2, 0.8F);
    public static final FoodProperties RAW_ENDER_SAUSAGE = always(6, 0.6F);
    public static final FoodProperties ENDER_SAUSAGE = always(9, 0.6F);
    public static final FoodProperties ENDERMAN_GRISTLE_STEW = always(7, 0.7F);
    public static final FoodProperties SHULKER_SOUP = always(8, 0.6F);
    public static final FoodProperties ENDER_NOODLE = always(8, 0.6F);
    public static final FoodProperties SHULKER_OMELETTE_MIXTURE = always(5, 0.5F);
    public static final FoodProperties SHULKER_OMELETTE = always(11, 0.6F);
    public static final FoodProperties ENDER_BAMBOO_RICE = food(15, 0.6F);

    // ---------- Cách ăn / uống và hiệu ứng ----------
    public static final Consumable FAST = eat(true);
    public static final Consumable SHULKER_MEAT_FX = eat(false, fx(MobEffects.LEVITATION, 4, 1));
    public static final Consumable SHULKER_MEAT_SLICE_FX = eat(true, fx(MobEffects.LEVITATION, 2, 1));
    public static final Consumable STIR_FRIED_SHULKER_MEAT_FX = eat(false, fx(MobEffects.LEVITATION, 5, 1), fx(ModEffects.NOURISHMENT, 180, 0));
    public static final Consumable FRIED_DRAGON_EGG_FX = eat(false, fx(MobEffects.REGENERATION, 240, 2), fx(MobEffects.STRENGTH, 240, 2), fx(MobEffects.RESISTANCE, 240, 2));
    public static final Consumable SMOKED_DRAGON_LEG_FX = eat(false, fx(MobEffects.REGENERATION, 15, 1));
    public static final Consumable DRAGON_BREATH_AND_CHORUS_SOUP_FX = eat(false, fx(MobEffects.REGENERATION, 20, 1), fx(MobEffects.STRENGTH, 60, 1), fx(MobEffects.RESISTANCE, 60, 0), fx(ModEffects.COMFORT, 180, 0));
    public static final Consumable LIQUID_DRAGON_EGG_FX = eat(false, fx(MobEffects.REGENERATION, 60, 0), fx(MobEffects.STRENGTH, 60, 0), fx(MobEffects.RESISTANCE, 60, 0), fx(MobEffects.BLINDNESS, 20, 0));
    public static final Consumable END_BARBECUE_STICK_FX = eat(false, fx(MobEffects.REGENERATION, 5, 1));
    public static final Consumable ROASTED_DRAGON_MEAT_FX = eat(false, fx(MobEffects.REGENERATION, 15, 1));
    public static final Consumable ROASTED_SHULKER_MEAT_FX = eat(false, fx(MobEffects.LEVITATION, 4, 1));
    public static final Consumable ROASTED_SHULKER_MEAT_SLICE_FX = eat(true, fx(MobEffects.LEVITATION, 2, 1));
    public static final Consumable ROASTED_DRAGON_MEAT_CUTS_FX = eat(true, fx(MobEffects.REGENERATION, 5, 1));
    public static final Consumable DRAGON_MEAT_STEW_FX = eat(false, fx(MobEffects.ABSORPTION, 75, 2), fx(MobEffects.REGENERATION, 15, 1), fx(MobEffects.STRENGTH, 30, 1), fx(ModEffects.NOURISHMENT, 300, 0));
    public static final Consumable END_MIXED_SALAD_FX = eat(false, fx(MobEffects.REGENERATION, 6, 0), fx(MobEffects.SPEED, 10, 0));
    public static final Consumable ASSORTED_SALAD_FX = eat(false, fx(MobEffects.REGENERATION, 10, 0), fx(MobEffects.SPEED, 25, 0), fx(MobEffects.STRENGTH, 25, 0));
    public static final Consumable CHORUS_FLOWER_PIE_FX = eat(false, fx(MobEffects.REGENERATION, 5, 0));
    public static final Consumable STEAMED_DRAGON_EGG_FX = eat(false, fx(MobEffects.ABSORPTION, 60, 2), fx(ModEffects.NOURISHMENT, 300, 0), fx(MobEffects.REGENERATION, 60, 2), fx(MobEffects.STRENGTH, 60, 2), fx(MobEffects.RESISTANCE, 60, 2));
    public static final Consumable GRILLED_SHULKER_FX = eat(false, fx(MobEffects.REGENERATION, 5, 0), fx(MobEffects.LEVITATION, 2, 1), fx(ModEffects.NOURISHMENT, 300, 0));
    public static final Consumable ROASTED_DRAGON_STEAK_FX = eat(false, fx(MobEffects.REGENERATION, 25, 1), fx(ModEffects.NOURISHMENT, 300, 0));
    public static final Consumable ENDER_CONGEE_FX = eat(false, fx(MobEffects.REGENERATION, 15, 1), fx(MobEffects.RESISTANCE, 45, 1), fx(MobEffects.HEALTH_BOOST, 45, 2), fx(ModEffects.COMFORT, 180, 0));
    public static final Consumable DRAGON_LEG_WITH_SAUCE_FX = eat(false, fx(MobEffects.ABSORPTION, 75, 2), fx(MobEffects.REGENERATION, 15, 1), fx(ModEffects.NOURISHMENT, 300, 0));
    public static final Consumable ENDER_SAUSAGE_FX = eat(false, fx(MobEffects.REGENERATION, 8, 1));
    public static final Consumable ENDERMAN_GRISTLE_STEW_FX = eat(false, fx(ModEffects.NOURISHMENT, 180, 0));
    public static final Consumable SHULKER_SOUP_FX = eat(false, fx(MobEffects.LEVITATION, 5, 1), fx(ModEffects.COMFORT, 180, 0));
    public static final Consumable ENDER_NOODLE_FX = eat(false, new MobEffectInstance(MobEffects.LEVITATION, 50, 1), fx(ModEffects.COMFORT, 180, 0));
    public static final Consumable SHULKER_OMELETTE_MIXTURE_FX = eat(false, fx(MobEffects.LEVITATION, 5, 1));
    public static final Consumable SHULKER_OMELETTE_FX = eat(false, fx(MobEffects.LEVITATION, 5, 1), fx(MobEffects.REGENERATION, 5, 0));
    public static final Consumable ENDER_BAMBOO_RICE_FX = eat(false, fx(MobEffects.REGENERATION, 15, 1), fx(ModEffects.NOURISHMENT, 180, 0));
    // Kem que: ăn nhanh và dập lửa như Kem que dưa hấu của FD
    public static final Consumable POPSICLE = Consumables.defaultFood().consumeSeconds(0.8F).onConsume(new ExtinguishConsumeEffect()).build();
    public static final Consumable PIE_SLICE = FoodValues.ConsumableValues.PIE_SLICE;

    // Đồ uống
    public static final Consumable DRINK_PLAIN = Consumables.defaultDrink().build();
    public static final Consumable DRAGON_BREATH_SODA = drink(fx(MobEffects.STRENGTH, 60, 1), fx(MobEffects.RESISTANCE, 60, 0));
    public static final Consumable CHORUS_FLOWER_TEA = drink(fx(MobEffects.REGENERATION, 5, 1), fx(MobEffects.RESISTANCE, 20, 0));
    // Rượu quả chorus: giải một hiệu ứng như Ca cao nóng của FD
    public static final Consumable CHORUS_FRUIT_WINE = FoodValues.ConsumableValues.HOT_COCOA;
}
