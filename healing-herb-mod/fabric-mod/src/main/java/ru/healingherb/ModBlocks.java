package ru.healingherb;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.BlockSoundGroup;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

/**
 * Блок растения лечебной травы (культура, 4 стадии роста).
 */
public class ModBlocks {
    public static final Block HEALING_PLANT = registerBlock("healing_plant",
            new HealingPlantBlock(Block.Settings.copy(Blocks.WHEAT)
                    .nonOpaque()
                    .noCollision()
                    .ticksRandomly()
                    .breakInstantly()
                    .sounds(BlockSoundGroup.GRASS)));

    private static Block registerBlock(String name, Block block) {
        Registry.register(Registries.BLOCK, HealingHerbMod.id(name), block);
        // BlockItem, чтобы блок можно было поставить из креатива для теста
        Registry.register(Registries.ITEM, HealingHerbMod.id(name),
                new BlockItem(block, new Item.Settings()));
        return block;
    }

    public static void register() {
        // Инициализация статических полей
    }
}
