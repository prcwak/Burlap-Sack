package yorke.burlapsack.common;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import yorke.burlapsack.common.handler.ConfigHandler;
import yorke.burlapsack.common.items.ItemBurlapSack;
import yorke.burlapsack.common.registry.CreativeTabRegistry;
import yorke.burlapsack.common.registry.ItemRegistry;

import java.util.List;

@Mod(BurlapSack.MODID)
public class BurlapSack {

    public static final String MODID = "burlapsack";

    public BurlapSack(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, ConfigHandler.CONFIG);
        ItemRegistry.ITEMS.register(modEventBus);
        CreativeTabRegistry.CREATIVE_MODE_TABS.register(modEventBus);
        modEventBus.addListener(this::loadComplete);
    }

    public void loadComplete(final FMLLoadCompleteEvent event) {
        blacklistEntities();
    }

    public void blacklistEntities() {
        List<? extends String> blacklist = ConfigHandler.sackBlacklist.get();
        blacklist.forEach(ItemBurlapSack::blacklistEntity);
    }

}
