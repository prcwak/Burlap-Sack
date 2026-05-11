package yorke.burlapsack.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import yorke.burlapsack.common.BurlapSack;

public class CreativeTabRegistry {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BurlapSack.MODID);

    public static final RegistryObject<CreativeModeTab> BURLAP_SACK_TAB = CREATIVE_MODE_TABS.register(BurlapSack.MODID,
            () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.burlapsack"))
                    .icon(() -> new ItemStack(ItemRegistry.BURLAP_SACK.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ItemRegistry.BURLAP_FABRIC.get());
                        output.accept(ItemRegistry.BURLAP_SACK.get());
                    })
                    .build());
}
