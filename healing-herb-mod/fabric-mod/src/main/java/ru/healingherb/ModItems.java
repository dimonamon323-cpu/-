package ru.healingherb;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.food.FoodComponent;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

/**
 * Предметы мода: лечебная трава и её семена.
 */
public class ModItems {
    /**
     * Лечебная трава (вымышленная).
     * При употреблении даёт:
     * - Регенерацию II (30 сек)
     * - Поглощение (20 сек)
     * - Скорость, Прыгучесть, Ночное зрение, Медленное падение
     * - Тошноту (психоделический волнообразный экран) 15 сек
     * - Свечение 10 сек
     * Плюс кастомные частицы и звук (см. HealingHerbItem).
     */
    public static final Item HEALING_HERB = register("healing_herb",
            new HealingHerbItem(new Item.Settings()
                    .food(new FoodComponent.Builder()
                            .hunger(4)
                            .saturationModifier(2.4f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 600, 1), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 400, 1), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 600, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 600, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 400, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 300, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 200, 0), 1.0f)
                            .build())
                    .maxCount(64)));

    /**
     * Семена лечебной травы. ПКМ по земле/грядке — посадить растение.
     */
    public static final Item HEALING_SEEDS = register("healing_seeds",
            new AliasedBlockItem(ModBlocks.HEALING_PLANT, new Item.Settings().maxCount(64)));

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, HealingHerbMod.id(name), item);
    }

    public static void register() {
        // Вызывается из HealingHerbMod.onInitialize, чтобы статические поля инициализировались
    }
}
