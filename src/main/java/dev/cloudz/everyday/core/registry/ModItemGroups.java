package dev.cloudz.everyday.core.registry;

import dev.cloudz.everyday.CloudzEveryday;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/** Creative inventory registration, kept separate from item definitions. */
public final class ModItemGroups {
    private static final ResourceKey<CreativeModeTab> CLOUDZ_TAB_KEY =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, CloudzEveryday.id("equipment"));

    private ModItemGroups() { }

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CLOUDZ_TAB_KEY,
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.cloudzeveryday.equipment"))
                        .icon(() -> new ItemStack(ModItems.DIGITAL_CAMERA))
                        .displayItems((context, entries) -> {
                            entries.accept(ModItems.DIGITAL_CAMERA);
                            entries.accept(ModItems.HIP_POUCH);
                            entries.accept(ModItems.SHOULDER_BAG);
                            entries.accept(ModItems.LARGE_BACKPACK);
                            entries.accept(ModItems.BOOMBOX);
                        })
                        .build());
    }
}
