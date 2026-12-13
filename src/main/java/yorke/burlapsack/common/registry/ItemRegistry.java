package yorke.burlapsack.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import yorke.burlapsack.common.BurlapSack;
import yorke.burlapsack.common.items.ItemBurlapSack;

public class ItemRegistry {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, BurlapSack.MODID);

    public static final DeferredHolder<Item, Item> BURLAP_FABRIC = ITEMS
            .register("burlap_fabric", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, ItemBurlapSack> BURLAP_SACK = ITEMS.register("burlap_sack", ItemBurlapSack::new);

}
