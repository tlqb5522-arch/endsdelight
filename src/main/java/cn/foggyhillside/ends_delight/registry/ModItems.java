package cn.foggyhillside.ends_delight.registry;

import cn.foggyhillside.ends_delight.EDFoodValues;
import cn.foggyhillside.ends_delight.EndsDelight;
import cn.foggyhillside.ends_delight.item.BubbleTeaItem;
import cn.foggyhillside.ends_delight.item.ChorusFlowerTeaItem;
import cn.foggyhillside.ends_delight.item.ConsumableChorusItem;
import cn.foggyhillside.ends_delight.item.DrinkableChorusItem;
import cn.foggyhillside.ends_delight.item.EndermanGristleItem;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.KnifeItem;

import static vectorwing.farmersdelight.common.registry.ModItems.basicItem;
import static vectorwing.farmersdelight.common.registry.ModItems.bowlFoodItem;
import static vectorwing.farmersdelight.common.registry.ModItems.drinkItem;
import static vectorwing.farmersdelight.common.registry.ModItems.foodItem;
import static vectorwing.farmersdelight.common.registry.ModItems.knifeItem;

// 26.3: đăng ký vật phẩm cần ResourceKey trong Item.Properties; hiệu ứng ăn uống qua component Consumable.
public final class ModItems {
    private ModItems() {
    }

    // BlockItem
    public static final Item CHORUS_FRUIT_CRATE = registerBlock("chorus_fruit_crate", ModBlocks.CHORUS_FRUIT_CRATE, basicItem());
    public static final Item END_STOVE = registerBlock("end_stove", ModBlocks.END_STOVE, basicItem());
    // Dao
    public static final Item DRAGON_EGG_SHELL_KNIFE = register("dragon_egg_shell_knife", KnifeItem::new, knifeItem(ModMaterials.DRAGON_EGG_SHELL));
    public static final Item PURPUR_KNIFE = register("purpur_knife", KnifeItem::new, knifeItem(ModMaterials.PURPUR));
    public static final Item END_STONE_KNIFE = register("end_stone_knife", KnifeItem::new, knifeItem(ModMaterials.END_STONE));
    public static final Item DRAGON_TOOTH_KNIFE = register("dragon_tooth_knife", KnifeItem::new, knifeItem(ModMaterials.DRAGON_TOOTH));
    // Nguyên liệu và món khác
    public static final Item ENDER_PEARL_GRAIN = register("ender_pearl_grain", Item::new, basicItem());
    public static final Item CHORUS_FRUIT_GRAIN = register("chorus_fruit_grain", Item::new, foodItem(EDFoodValues.CHORUS_FRUIT_GRAIN, EDFoodValues.FAST));
    public static final Item CHORUS_SUCCULENT = registerBlock("chorus_succulent", ModBlocks.CHORUS_SUCCULENT, foodItem(EDFoodValues.CHORUS_SUCCULENT, EDFoodValues.FAST));
    public static final Item DRIED_CHORUS_FLOWER = register("dried_chorus_flower", Item::new, basicItem());
    public static final Item DRAGON_TOOTH = register("dragon_tooth", Item::new, basicItem());
    public static final Item NON_HATCHABLE_DRAGON_EGG = register("non_hatchable_dragon_egg", Item::new, basicItem().rarity(Rarity.RARE));
    public static final Item HALF_DRAGON_EGG_SHELL = register("half_dragon_egg_shell", Item::new, basicItem().rarity(Rarity.UNCOMMON));
    public static final Item LIQUID_DRAGON_EGG = register("liquid_dragon_egg", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.LIQUID_DRAGON_EGG, EDFoodValues.LIQUID_DRAGON_EGG_FX));
    public static final Item FRIED_DRAGON_EGG = register("fried_dragon_egg", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.FRIED_DRAGON_EGG, EDFoodValues.FRIED_DRAGON_EGG_FX));
    public static final Item SHULKER_MEAT = register("shulker_meat", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.SHULKER_MEAT, EDFoodValues.SHULKER_MEAT_FX));
    public static final Item SHULKER_MEAT_SLICE = register("shulker_meat_slice", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.SHULKER_MEAT_SLICE, EDFoodValues.SHULKER_MEAT_SLICE_FX));
    public static final Item ROASTED_SHULKER_MEAT = register("roasted_shulker_meat", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.ROASTED_SHULKER_MEAT, EDFoodValues.ROASTED_SHULKER_MEAT_FX));
    public static final Item ROASTED_SHULKER_MEAT_SLICE = register("roasted_shulker_meat_slice", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.ROASTED_SHULKER_MEAT_SLICE, EDFoodValues.ROASTED_SHULKER_MEAT_SLICE_FX));
    public static final Item DRAGON_LEG = register("dragon_leg", Item::new, foodItem(EDFoodValues.DRAGON_LEG));
    public static final Item SMOKED_DRAGON_LEG = register("smoked_dragon_leg", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.SMOKED_DRAGON_LEG, EDFoodValues.SMOKED_DRAGON_LEG_FX));
    public static final Item RAW_DRAGON_MEAT = register("raw_dragon_meat", Item::new, foodItem(EDFoodValues.RAW_DRAGON_MEAT));
    public static final Item ROASTED_DRAGON_MEAT = register("roasted_dragon_meat", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.ROASTED_DRAGON_MEAT, EDFoodValues.ROASTED_DRAGON_MEAT_FX));
    public static final Item RAW_DRAGON_MEAT_CUTS = register("raw_dragon_meat_cuts", Item::new, foodItem(EDFoodValues.RAW_DRAGON_MEAT_CUTS, EDFoodValues.FAST));
    public static final Item ROASTED_DRAGON_MEAT_CUTS = register("roasted_dragon_meat_cuts", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.ROASTED_DRAGON_MEAT_CUTS, EDFoodValues.ROASTED_DRAGON_MEAT_CUTS_FX));
    public static final Item RAW_ENDERMITE_MEAT = register("raw_ender_mite_meat", Item::new, foodItem(EDFoodValues.RAW_ENDERMITE_MEAT));
    public static final Item DRIED_ENDERMITE_MEAT = register("dried_endermite_meat", Item::new, foodItem(EDFoodValues.DRIED_ENDERMITE_MEAT));
    public static final Item ENDERMAN_GRISTLE = register("enderman_gristle", p -> new EndermanGristleItem(p, 0.3F, false, false), foodItem(EDFoodValues.ENDERMAN_GRISTLE, EDFoodValues.FAST));
    public static final Item CHORUS_SAUCE = register("chorus_sauce", ConsumableItem::new, foodItem(EDFoodValues.CHORUS_SAUCE).craftRemainder(Items.BOWL));
    public static final Item SHULKER_OMELETTE_MIXTURE = register("shulker_omelette_mixture", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.SHULKER_OMELETTE_MIXTURE, EDFoodValues.SHULKER_OMELETTE_MIXTURE_FX));
    public static final Item SHULKER_OMELETTE = register("shulker_omelette", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.SHULKER_OMELETTE, EDFoodValues.SHULKER_OMELETTE_FX));
    public static final Item RAW_ENDER_SAUSAGE = register("raw_ender_sausage", p -> new EndermanGristleItem(p, 0.3F, false, false), foodItem(EDFoodValues.RAW_ENDER_SAUSAGE));
    public static final Item ENDER_SAUSAGE = register("ender_sausage", p -> new EndermanGristleItem(p, 0.2F, true, true), foodItem(EDFoodValues.ENDER_SAUSAGE, EDFoodValues.ENDER_SAUSAGE_FX));
    public static final Item ENDER_BAMBOO_RICE = register("ender_bamboo_rice", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.ENDER_BAMBOO_RICE, EDFoodValues.ENDER_BAMBOO_RICE_FX));
    public static final Item STUFFED_RICE_CAKE = register("stuffed_rice_cake", p -> new ConsumableChorusItem(p, true, true), foodItem(EDFoodValues.STUFFED_RICE_CAKE));
    public static final Item CHORUS_FLOWER_PIE = register("chorus_flower_pie", p -> new ConsumableChorusItem(p, true, true), foodItem(EDFoodValues.CHORUS_FLOWER_PIE, EDFoodValues.CHORUS_FLOWER_PIE_FX));
    public static final Item CHORUS_COOKIE = register("chorus_cookie", p -> new ConsumableChorusItem(p, true, true), foodItem(EDFoodValues.CHORUS_COOKIE));
    public static final Item CHORUS_FRUIT_POPSICLE = register("chorus_fruit_popsicle", p -> new ConsumableChorusItem(p, true, false), foodItem(EDFoodValues.CHORUS_FRUIT_POPSICLE, EDFoodValues.POPSICLE).stacksTo(16));
    // Đồ uống
    public static final Item CHORUS_FRUIT_WINE = register("chorus_fruit_wine", p -> new DrinkableChorusItem(p, false, true), drinkItem(EDFoodValues.CHORUS_FRUIT_WINE).food(EDFoodValues.DRINK));
    public static final Item CHORUS_FRUIT_MILK_TEA = register("chorus_fruit_milk_tea", BubbleTeaItem::new, drinkItem(EDFoodValues.DRINK_PLAIN).food(EDFoodValues.CHORUS_FRUIT_MILK_TEA));
    public static final Item BUBBLE_TEA = register("bubble_tea", BubbleTeaItem::new, drinkItem(EDFoodValues.DRINK_PLAIN).food(EDFoodValues.BUBBLE_TEA));
    public static final Item DRAGON_BREATH_SODA = register("dragon_breath_soda", p -> new ConsumableItem(p, true), drinkItem(EDFoodValues.DRAGON_BREATH_SODA).food(EDFoodValues.DRINK));
    public static final Item CHORUS_FLOWER_TEA = register("chorus_flower_tea", ChorusFlowerTeaItem::new, drinkItem(EDFoodValues.CHORUS_FLOWER_TEA).food(EDFoodValues.DRINK));
    // Bánh
    public static final Item CHORUS_FRUIT_PIE = registerBlock("chorus_fruit_pie", ModBlocks.CHORUS_FRUIT_PIE, basicItem());
    public static final Item CHORUS_FRUIT_PIE_SLICE = register("chorus_fruit_pie_slice", p -> new ConsumableChorusItem(p, true, true), foodItem(FoodValues.PIE_SLICE, EDFoodValues.PIE_SLICE));
    // Cháo
    public static final Item ENDER_CONGEE = register("ender_congee", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.ENDER_CONGEE, EDFoodValues.ENDER_CONGEE_FX));
    // Súp
    public static final Item DRAGON_BREATH_AND_CHORUS_SOUP = register("dragon_breath_and_chorus_soup", p -> new DrinkableChorusItem(p, true, true), bowlFoodItem(EDFoodValues.DRAGON_BREATH_AND_CHORUS_SOUP, EDFoodValues.DRAGON_BREATH_AND_CHORUS_SOUP_FX));
    public static final Item SHULKER_SOUP = register("shulker_soup", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.SHULKER_SOUP, EDFoodValues.SHULKER_SOUP_FX));
    // Món bát
    public static final Item ENDER_NOODLE = register("ender_noodle", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.ENDER_NOODLE, EDFoodValues.ENDER_NOODLE_FX));
    public static final Item ENDERMAN_GRISTLE_STEW = register("enderman_gristle_stew", p -> new EndermanGristleItem(p, 0.2F, true, true), bowlFoodItem(EDFoodValues.ENDERMAN_GRISTLE_STEW, EDFoodValues.ENDERMAN_GRISTLE_STEW_FX));
    public static final Item STIR_FRIED_SHULKER_MEAT = register("stir_fried_shulker_meat", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.STIR_FRIED_SHULKER_MEAT, EDFoodValues.STIR_FRIED_SHULKER_MEAT_FX));
    public static final Item ROASTED_DRAGON_STEAK = register("roasted_dragon_steak", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.ROASTED_DRAGON_STEAK, EDFoodValues.ROASTED_DRAGON_STEAK_FX));
    public static final Item END_MIXED_SALAD = register("end_mixed_salad", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.END_MIXED_SALAD, EDFoodValues.END_MIXED_SALAD_FX));
    public static final Item ASSORTED_SALAD = register("assorted_salad", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.ASSORTED_SALAD, EDFoodValues.ASSORTED_SALAD_FX).craftRemainder(Items.SHULKER_SHELL).stacksTo(16));
    // Xiên nướng
    public static final Item END_BARBECUE_STICK = register("end_barbecue_stick", p -> new ConsumableItem(p, true), foodItem(EDFoodValues.END_BARBECUE_STICK, EDFoodValues.END_BARBECUE_STICK_FX));
    // Món tiệc
    public static final Item DRAGON_LEG_BLOCK = registerBlock("dragon_leg_with_sauce_block", ModBlocks.DRAGON_LEG_BLOCK, basicItem().stacksTo(1));
    public static final Item DRAGON_LEG_WITH_SAUCE = register("dragon_leg_with_sauce", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.DRAGON_LEG_WITH_SAUCE, EDFoodValues.DRAGON_LEG_WITH_SAUCE_FX));
    public static final Item STEAMED_DRAGON_EGG_BLOCK = registerBlock("steamed_dragon_egg_block", ModBlocks.STEAMED_DRAGON_EGG_BLOCK, basicItem().stacksTo(1));
    public static final Item STEAMED_DRAGON_EGG = register("steamed_dragon_egg", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.STEAMED_DRAGON_EGG, EDFoodValues.STEAMED_DRAGON_EGG_FX));
    public static final Item DRAGON_MEAT_STEW_BLOCK = registerBlock("dragon_meat_stew_block", ModBlocks.DRAGON_MEAT_STEW_BLOCK, basicItem().stacksTo(1));
    public static final Item DRAGON_MEAT_STEW = register("dragon_meat_stew", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.DRAGON_MEAT_STEW, EDFoodValues.DRAGON_MEAT_STEW_FX));
    public static final Item GRILLED_SHULKER_BLOCK = registerBlock("grilled_shulker_block", ModBlocks.GRILLED_SHULKER_BLOCK, basicItem().stacksTo(1));
    public static final Item GRILLED_SHULKER = register("grilled_shulker", p -> new ConsumableItem(p, true), bowlFoodItem(EDFoodValues.GRILLED_SHULKER, EDFoodValues.GRILLED_SHULKER_FX));

    private static ResourceKey<Item> key(String path) {
        return ResourceKey.create(Registries.ITEM, EndsDelight.id(path));
    }

    public static Item register(String path, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = key(path);
        properties.setId(key);
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties));
    }

    public static Item registerBlock(String path, Block block, Item.Properties properties) {
        return registerBlock(path, block, BlockItem::new, properties);
    }

    public static Item registerBlock(String path, Block block, BiFunction<Block, Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = key(path);
        properties.setId(key).useBlockDescriptionPrefix();
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(block, properties));
    }

    public static void touch() {
    }
}
