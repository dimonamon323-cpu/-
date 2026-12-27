package ru.healingherb;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

/**
 * Лечебная трава: после еды спавнит радужные частицы и играет звук.
 * Основные эффекты (регенерация и др.) заданы через FoodComponent в ModItems.
 */
public class HealingHerbItem extends Item {
    public HealingHerbItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack result = super.finishUsing(stack, world, user);

        if (world instanceof ServerWorld serverWorld) {
            double x = user.getX();
            double y = user.getY() + 1.5;
            double z = user.getZ();

            // Радужные частицы вокруг игрока — "психоделический" эффект
            serverWorld.spawnParticles(ParticleTypes.WITCH, x, y, z, 30, 1.0, 1.0, 1.0, 0.15);
            serverWorld.spawnParticles(ParticleTypes.ELECTRIC_SPARK, x, y, z, 20, 1.2, 1.2, 1.2, 0.2);
            serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 20, 1.0, 1.0, 1.0, 0.1);
            serverWorld.spawnParticles(ParticleTypes.END_ROD, x, y, z, 15, 0.8, 0.8, 0.8, 0.05);

            // Звук
            serverWorld.playSound(null, user.getBlockPos(), SoundEvents.BLOCK_NOTE_BLOCK_PLING,
                    SoundCategory.PLAYERS, 1.0f, 1.5f);
            serverWorld.playSound(null, user.getBlockPos(), SoundEvents.BLOCK_NOTE_BLOCK_HARP,
                    SoundCategory.PLAYERS, 0.8f, 1.2f);
        }

        return result;
    }
}
