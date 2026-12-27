package ru.healingherb;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

import java.util.List;

/**
 * Растение лечебной травы: 4 стадии, растёт на грядке (и для удобства — на траве/земле).
 * Со зрелого растения выпадает трава + семена.
 */
public class HealingPlantBlock extends CropBlock {
    public static final int MAX_AGE = 3;

    public HealingPlantBlock(Settings settings) {
        super(settings);
    }

    @Override
    public IntProperty getAgeProperty() {
        return AGE;
    }

    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    @Override
    public Item getSeedsItem() {
        return ModItems.HEALING_SEEDS;
    }

    @Override
    public boolean canPlaceAt(BlockState state, BlockView world, BlockPos pos) {
        BlockState below = world.getBlockState(pos.down());
        // Удобно: грядка, трава или земля
        return below.isOf(net.minecraft.block.Blocks.FARMLAND)
                || below.isOf(net.minecraft.block.Blocks.GRASS_BLOCK)
                || below.isOf(net.minecraft.block.Blocks.DIRT);
    }

    @Override
    public List<ItemStack> getDroppedStacks(BlockState state, ServerWorld world, BlockPos pos,
                                             net.minecraft.block.entity.BlockEntity blockEntity) {
        java.util.List<ItemStack> drops = new java.util.ArrayList<>();
        int age = getAge(state);
        if (age >= MAX_AGE) {
            drops.add(new ItemStack(ModItems.HEALING_HERB, 1));
            // 1-2 семени
            int seeds = 1 + world.getRandom().nextInt(2);
            drops.add(new ItemStack(ModItems.HEALING_SEEDS, seeds));
        } else {
            drops.add(new ItemStack(ModItems.HEALING_SEEDS, 1));
        }
        return drops;
    }
}
