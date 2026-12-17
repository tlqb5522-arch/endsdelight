package cn.foggyhillside.ends_delight;

import cn.foggyhillside.ends_delight.loot.EDLootModificationEvents;
import cn.foggyhillside.ends_delight.registry.ModBiomeFeatures;
import cn.foggyhillside.ends_delight.registry.ModBiomeModifiers;
import cn.foggyhillside.ends_delight.registry.ModBlocks;
import cn.foggyhillside.ends_delight.registry.ModCreativeTab;
import cn.foggyhillside.ends_delight.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

public class EndsDelight implements ModInitializer {

    public static final String MOD_ID = "ends_delight";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        EDCommonConfigs.touch();
        ModBlocks.touch();
        ModItems.touch();
        ModBiomeFeatures.touch();
        ModCreativeTab.touch();
        ModBiomeModifiers.init();
        EDLootModificationEvents.init();
        // Bếp End dùng chung block entity Bếp của FD (6 ô nướng, khói, hiển thị đồ ăn)
        ModBlockEntityTypes.STOVE.get().addValidBlock(ModBlocks.END_STOVE);
    }
}
