package yorke.burlapsack.common.handler;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import yorke.burlapsack.common.BurlapSack;
import yorke.burlapsack.common.items.ItemBurlapSack;
import yorke.burlapsack.common.registry.ItemRegistry;

/**
 * Sneak + empty sack + right-click on a living entity captures it, even for
 * entities whose own right-click interaction (mounting, opening an inventory, ...)
 * would otherwise take the interaction. The handler runs on the game event bus,
 * before the entity's own {@code interactAt}, so no behavior change happens unless
 * the player sneaks while holding an empty burlap sack.
 */
@EventBusSubscriber(modid = BurlapSack.MODID)
public class SackInteractionHandler {

    @SubscribeEvent
    public static void onEntityInteractSpecific(PlayerInteractEvent.EntityInteractSpecific event) {
        if (!event.getEntity().isCrouching()) return;
        if (!(event.getTarget() instanceof LivingEntity target) || target.isRemoved()) return;

        ItemStack stack = event.getItemStack();
        if (!stack.is(ItemRegistry.BURLAP_SACK.get())) return;
        if (stack.has(DataComponents.CUSTOM_DATA)) return;

        // Only intercept when we can actually capture; otherwise leave the vanilla
        // right-click behavior (mounting, opening an inventory, ...) untouched.
        if (ItemBurlapSack.capture(target, event.getEntity(), event.getHand(), stack)) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
        }
    }
}
