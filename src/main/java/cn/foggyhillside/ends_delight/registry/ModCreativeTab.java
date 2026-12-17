package cn.foggyhillside.ends_delight.registry;

import cn.foggyhillside.ends_delight.EndsDelight;
import java.util.List;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTab {
    private ModCreativeTab() {
    }

    public static final ResourceKey<CreativeModeTab> ENDS_DELIGHT_TAB = ResourceKey.create(Registries.CREATIVE_MODE_TAB, EndsDelight.id("ends_delight_tab"));

    private static final List<Item> ITEMS = List.of(
            ModItems.END_STOVE,
            ModItems.CHORUS_FRUIT_CRATE,
            ModItems.END_STONE_KNIFE,
            ModItems.PURPUR_KNIFE,
            ModItems.DRAGON_EGG_SHELL_KNIFE,
            ModItems.DRAGON_TOOTH_KNIFE,
            ModItems.ENDER_PEARL_GRAIN,
            ModItems.CHORUS_FRUIT_GRAIN,
            ModItems.CHORUS_SUCCULENT,
            ModItems.DRIED_CHORUS_FLOWER,
            ModItems.DRAGON_TOOTH,
            ModItems.NON_HATCHABLE_DRAGON_EGG,
            ModItems.HALF_DRAGON_EGG_SHELL,
            ModItems.LIQUID_DRAGON_EGG,
            ModItems.FRIED_DRAGON_EGG,
            ModItems.SHULKER_MEAT,
            ModItems.SHULKER_MEAT_SLICE,
            ModItems.ROASTED_SHULKER_MEAT,
            ModItems.ROASTED_SHULKER_MEAT_SLICE,
            ModItems.DRAGON_LEG,
            ModItems.SMOKED_DRAGON_LEG,
            ModItems.RAW_DRAGON_MEAT,
            ModItems.ROASTED_DRAGON_MEAT,
            ModItems.RAW_DRAGON_MEAT_CUTS,
            ModItems.ROASTED_DRAGON_MEAT_CUTS,
            ModItems.RAW_ENDERMITE_MEAT,
            ModItems.DRIED_ENDERMITE_MEAT,
            ModItems.ENDERMAN_GRISTLE,
            ModItems.CHORUS_SAUCE,
            ModItems.SHULKER_OMELETTE_MIXTURE,
            ModItems.SHULKER_OMELETTE,
            ModItems.RAW_ENDER_SAUSAGE,
            ModItems.ENDER_SAUSAGE,
            ModItems.ENDER_BAMBOO_RICE,
            ModItems.STUFFED_RICE_CAKE,
            ModItems.CHORUS_FLOWER_PIE,
            ModItems.CHORUS_COOKIE,
            ModItems.CHORUS_FRUIT_POPSICLE,
            ModItems.CHORUS_FRUIT_MILK_TEA,
            ModItems.BUBBLE_TEA,
            ModItems.CHORUS_FRUIT_WINE,
            ModItems.DRAGON_BREATH_SODA,
            ModItems.CHORUS_FLOWER_TEA,
            ModItems.CHORUS_FRUIT_PIE,
            ModItems.CHORUS_FRUIT_PIE_SLICE,
            ModItems.ENDER_CONGEE,
            ModItems.DRAGON_BREATH_AND_CHORUS_SOUP,
            ModItems.SHULKER_SOUP,
            ModItems.ENDER_NOODLE,
            ModItems.ENDERMAN_GRISTLE_STEW,
            ModItems.STIR_FRIED_SHULKER_MEAT,
            ModItems.ROASTED_DRAGON_STEAK,
            ModItems.END_MIXED_SALAD,
            ModItems.ASSORTED_SALAD,
            ModItems.END_BARBECUE_STICK,
            ModItems.DRAGON_LEG_BLOCK,
            ModItems.DRAGON_LEG_WITH_SAUCE,
            ModItems.STEAMED_DRAGON_EGG_BLOCK,
            ModItems.STEAMED_DRAGON_EGG,
            ModItems.DRAGON_MEAT_STEW_BLOCK,
            ModItems.DRAGON_MEAT_STEW,
            ModItems.GRILLED_SHULKER_BLOCK,
            ModItems.GRILLED_SHULKER);

    public static void touch() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ENDS_DELIGHT_TAB, FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.ends_delight"))
                .icon(() -> new ItemStack(ModItems.BUBBLE_TEA))
                .displayItems((parameters, output) -> ITEMS.forEach(output::accept))
                .build());
    }
}
