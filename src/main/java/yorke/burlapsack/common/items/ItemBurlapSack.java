package yorke.burlapsack.common.items;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ItemBurlapSack extends Item {

    // Entity blacklist
    private static final List<EntityType<?>> blacklist = new ArrayList<>();

    public ItemBurlapSack() {
        super(new Item.Properties().stacksTo(16));
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack item, Player player, LivingEntity target, InteractionHand hand) {
        return capture(target, player, hand, item) ? InteractionResult.SUCCESS : InteractionResult.PASS;
    }

    /**
     * Captures the target entity into the (empty) sack held in the given hand.
     *
     * @return true if the entity was captured (the stack now holds it)
     */
    public static boolean capture(LivingEntity target, Player player, InteractionHand hand, ItemStack stack) {
        if (stack.has(DataComponents.CUSTOM_DATA)) return false;
        if (target instanceof Enemy) return false;
        if (blacklist.contains(target.getType())) return false;
        CompoundTag tag = new CompoundTag();
        if (!target.save(tag)) return false;
        if (stack.getCount() > 1) {
            stack.shrink(1);
            ItemStack stack2 = stack.copy();
            stack2.setCount(1);
            stack2.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
            stack2.set(DataComponents.CUSTOM_NAME, makeNewName(stack2, target));
            if (!player.addItem(stack2)) player.drop(stack2, false);
        } else {
            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
            stack.set(DataComponents.CUSTOM_NAME, makeNewName(stack, target));
        }
        target.remove(RemovalReason.DISCARDED);
        return true;
    }

    /** Whether the given entity type is in the config blacklist. */
    public static boolean isBlacklisted(EntityType<?> type) {
        return blacklist.contains(type);
    }

    private static Component makeNewName(ItemStack stack, LivingEntity target) {
        return stack.getHoverName().copy()
            .append(" (")
            .append(target.hasCustomName() ? target.getDisplayName() : target.getName())
            .append(")")
            .setStyle(Style.EMPTY.withItalic(false));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer().level().isClientSide) return InteractionResult.PASS;

        int offsetX = context.getClickedFace().getStepX();
        int offsetY = context.getClickedFace().getStepY();
        int offsetZ = context.getClickedFace().getStepZ();

        ItemStack stack = context.getItemInHand();

        if (stack != null && stack.has(DataComponents.CUSTOM_DATA)) {
            ServerLevel level = (ServerLevel) context.getPlayer().level();
            CompoundTag tag = stack.get(DataComponents.CUSTOM_DATA).copyTag();
            Optional<Entity> e = EntityType.create(tag, level);

            if (e.isPresent()) {
                AABB bb = e.get().getBoundingBox();
                BlockPos pos = context.getClickedPos();

                e.get().moveTo(pos.getX() + (bb.maxX - bb.minX) * 0.5 + offsetX, pos.getY() + offsetY, pos.getZ() + (bb.maxZ - bb.minZ) * 0.5 + offsetZ, level.random.nextFloat() * 360.0F, 0);

                level.addFreshEntity(e.get());

                stack.remove(DataComponents.CUSTOM_DATA);
                stack.remove(DataComponents.CUSTOM_NAME);

                if (e.get() instanceof Mob) ((Mob) e.get()).playAmbientSound();

                return InteractionResult.SUCCESS;
            } else return InteractionResult.PASS;
        } else return InteractionResult.PASS;
    }

    /**
     * Adds an entity to the Burlap Sack blacklist
     *
     * @param entity The name of the entity
     */
    public static void blacklistEntity(String entity) {
        ResourceLocation entityId = ResourceLocation.tryParse(entity);
        if (entityId != null) {
            EntityType<?> entityClass = BuiltInRegistries.ENTITY_TYPE.getOptional(entityId).orElse(null);
            if (entityClass != null) blacklist.add(entityClass);
        }
    }
}
