package net.bigmanmad.torchesntrinkets.item;

import net.bigmanmad.torchesntrinkets.TorchesnTrinkets;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item TORCHBELT = registerItem("torch_belt",
            new Item(new Item.Settings().maxCount(1)));
    public static final Item LANTERNBELT = registerItem("lantern_belt",
            new Item(new Item.Settings().maxCount(1)));
    public static final Item SOULLANTERNBELT = registerItem("soul_lantern_belt",
            new Item(new Item.Settings().maxCount(1)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(TorchesnTrinkets.MOD_ID, name), item);
    }

    public static void registerModItems() {
        TorchesnTrinkets.LOGGER.info("Registering Mod Items for " + TorchesnTrinkets.MOD_ID);
    }
}