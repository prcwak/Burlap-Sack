package yorke.burlapsack.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import yorke.burlapsack.common.BurlapSack;

public class CreativeTabRegistry {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BurlapSack.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BURLAP_SACK_TAB = CREATIVE_MODE_TABS.register(BurlapSack.MODID,
            () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.burlapsack"))
                    .icon(() -> new ItemStack(ItemRegistry.BURLAP_SACK.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ItemRegistry.BURLAP_FABRIC.get());
                        output.accept(ItemRegistry.BURLAP_SACK.get());
                    })
                    .build());
}
