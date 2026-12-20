package dev.cloudz.everyday.core.registry;

import dev.cloudz.everyday.CloudzEveryday;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

/** Central declarations for first-sprint items; feature behavior is intentionally not implied. */
public final class ModItems {
    public static final Item DIGITAL_CAMERA = register("digital_camera");
    public static final Item HIP_POUCH = register("hip_pouch");
    public static final Item SHOULDER_BAG = register("shoulder_bag");
    public static final Item LARGE_BACKPACK = register("large_backpack");
    public static final Item BOOMBOX = register("boombox");


    private ModItems() { }

    private static Item register(String path) {
        Identifier id = CloudzEveryday.id(path);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        Item item = new Item(new Item.Properties().setId(key));
        return Registry.register(BuiltInRegistries.ITEM, id, item);
    }

    /** Forces static item declarations to initialize at the mod entrypoint. */
    public static void initialize() { }
}
