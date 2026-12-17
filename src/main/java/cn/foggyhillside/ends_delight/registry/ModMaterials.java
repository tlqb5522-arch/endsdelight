package cn.foggyhillside.ends_delight.registry;

import cn.foggyhillside.ends_delight.EndsDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

// 26.3: ToolMaterial là record (khối không rơi đồ, độ bền, tốc độ, sát thương cộng thêm, độ phù phép, tag vật liệu sửa).
public final class ModMaterials {
    private ModMaterials() {
    }

    private static TagKey<Item> repair(String name) {
        return TagKey.create(Registries.ITEM, EndsDelight.id(name + "_repair_materials"));
    }

    public static final ToolMaterial DRAGON_EGG_SHELL = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 1250, 6.0F, 2.5F, 14, repair("dragon_egg_shell"));
    public static final ToolMaterial END_STONE = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 4.0F, 1.0F, 5, repair("end_stone"));
    public static final ToolMaterial PURPUR = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 4.0F, 1.0F, 5, repair("purpur"));
    public static final ToolMaterial DRAGON_TOOTH = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 8.0F, 3.5F, 10, repair("dragon_tooth"));
}
