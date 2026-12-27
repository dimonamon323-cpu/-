package ru.healingherb;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Healing Herb — вымышленное игровое растение.
 * Даёт регенерацию и психоделические визуальные эффекты в игре.
 * Это игровой предмет, не связанный с реальными веществами.
 */
public class HealingHerbMod implements ModInitializer {
    public static final String MOD_ID = "healingherb";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModItems.register();

        // Добавляем предметы в вкладку "Ингредиенты" креатива
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ModItems.HEALING_HERB);
            entries.add(ModItems.HEALING_SEEDS);
        });

        LOGGER.info("[HealingHerb] Mod loaded! Regeneration + psychedelic effects ready.");
    }

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }
}
