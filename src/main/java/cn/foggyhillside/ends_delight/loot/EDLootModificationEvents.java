package cn.foggyhillside.ends_delight.loot;

import cn.foggyhillside.ends_delight.EndsDelight;
import cn.foggyhillside.ends_delight.registry.ModBlocks;
import cn.foggyhillside.ends_delight.registry.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.entity.EntityEquipmentPredicate;
import net.minecraft.advancements.predicates.entity.EntityFlagsPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.tag.ModTags;

import static vectorwing.farmersdelight.refabricated.LootModificationEvents.pastrySlicing;

// Rơi đồ thêm từ sinh vật vùng End (đánh bằng dao) và cắt Bánh quả chorus bằng dao. Viết theo cùng kiểu với FD 26.3.
public final class EDLootModificationEvents {
    private static final ResourceKey<LootTable> ENTITIES_ENDERMAN = vanillaKey("entities/enderman");
    private static final ResourceKey<LootTable> ENTITIES_ENDERMITE = vanillaKey("entities/endermite");
    private static final ResourceKey<LootTable> ENTITIES_SHULKER = vanillaKey("entities/shulker");
    private static final ResourceKey<LootTable> ENTITIES_ENDER_DRAGON = vanillaKey("entities/ender_dragon");
    private static final ResourceKey<LootTable> BLOCKS_CHORUS_FRUIT_PIE = ResourceKey.create(Registries.LOOT_TABLE, EndsDelight.id("blocks/chorus_fruit_pie"));

    private EDLootModificationEvents() {
    }

    public static void init() {
        LootTableEvents.MODIFY.register(EDLootModificationEvents::modifyTable);
    }

    private static void modifyTable(ResourceKey<LootTable> key, LootTable.Builder table, LootTableSource source, HolderLookup.Provider registries) {
        if (!source.isBuiltin()) {
            return; // bảng bị datapack thay thì để nguyên
        }
        if (key.equals(ENTITIES_ENDERMAN)) {
            table.withPool(pool(ModItems.ENDERMAN_GRISTLE, 1, killedWithKnife(registries)
                    .and(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(registries.lookupOrThrow(Registries.ENCHANTMENT), 0.4F, 0.1F))));
        }
        if (key.equals(ENTITIES_ENDERMITE)) {
            // Cháy thì ra Thịt mạt End khô, không cháy thì ra thịt sống: 2 cái chắc chắn, thêm 1 cái 75%, 1 cái 50%
            for (boolean onFire : new boolean[]{true, false}) {
                Item meat = onFire ? ModItems.DRIED_ENDERMITE_MEAT : ModItems.RAW_ENDERMITE_MEAT;
                table.withPool(pool(meat, 2, killedWithKnife(registries).and(burning(onFire))));
                table.withPool(pool(meat, 1, killedWithKnife(registries).and(burning(onFire)).and(LootItemRandomChanceCondition.randomChance(0.75F))));
                table.withPool(pool(meat, 1, killedWithKnife(registries).and(burning(onFire)).and(LootItemRandomChanceCondition.randomChance(0.5F))));
            }
        }
        if (key.equals(ENTITIES_SHULKER)) {
            table.withPool(pool(ModItems.SHULKER_MEAT, 1, killedWithKnife(registries).and(LootItemRandomChanceCondition.randomChance(0.9F))));
        }
        if (key.equals(ENTITIES_ENDER_DRAGON)) {
            table.withPool(pool(ModItems.DRAGON_LEG, 2, null));
            table.withPool(pool(ModItems.RAW_DRAGON_MEAT, 5, null));
            table.withPool(pool(ModItems.RAW_DRAGON_MEAT, 1, LootItemRandomChanceCondition.randomChance(0.75F)));
            table.withPool(pool(ModItems.RAW_DRAGON_MEAT, 1, LootItemRandomChanceCondition.randomChance(0.5F)));
            table.withPool(pool(ModItems.RAW_DRAGON_MEAT, 2, killedWithKnife(registries)));
            table.withPool(pool(ModItems.DRAGON_TOOTH, 3, null));
            table.withPool(pool(ModItems.DRAGON_TOOTH, 1, LootItemRandomChanceCondition.randomChance(0.75F)));
            table.withPool(pool(ModItems.DRAGON_TOOTH, 1, LootItemRandomChanceCondition.randomChance(0.5F)));
            table.withPool(pool(ModItems.DRAGON_TOOTH, 1, killedWithKnife(registries)));
        }
        if (key.equals(BLOCKS_CHORUS_FRUIT_PIE)) {
            pastrySlicing(table, ModBlocks.CHORUS_FRUIT_PIE, ModItems.CHORUS_FRUIT_PIE_SLICE, PieBlock.BITES, 4, registries);
        }
    }

    private static LootPool.Builder pool(Item item, int count, LootItemCondition.Builder condition) {
        var entry = LootItem.lootTableItem(item);
        if (count != 1) {
            entry.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(count)));
        }
        if (condition != null) {
            entry.when(condition);
        }
        return LootPool.lootPool().add(entry);
    }

    private static LootItemCondition.Builder killedWithKnife(HolderLookup.Provider registries) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().equipment(
                EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(registries.lookupOrThrow(Registries.ITEM), ModTags.Items.KNIVES))));
    }

    private static LootItemCondition.Builder burning(boolean onFire) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(onFire)));
    }

    private static ResourceKey<LootTable> vanillaKey(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace(path));
    }
}
