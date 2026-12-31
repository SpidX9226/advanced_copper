package net.spidx.advanced_copper_mod.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.custom.CopperBatteryBlockEntity;
import net.spidx.advanced_copper_mod.util.ModMaps;

@EventBusSubscriber(modid = AdvancedCopperMod.MOD_ID)
public class ModEvents {
    /** Chance per tick for each copper stack in a player's inventory to oxidize one stage. */
    private static final float OXIDATION_CHANCE = 0.000156f;
    /** Ticks an item has to lie in a water cauldron before it oxidizes one stage. */
    private static final int CAULDRON_DELAY = 20;

    @SubscribeEvent
    public static void onTickInventoryEvent(PlayerTickEvent.Pre event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) {
            return;
        }

        Inventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); ++i) {
            ItemStack stack = inventory.getItem(i);
            Item oxidized = ModMaps.getOxidized(stack.getItem());
            if (oxidized != null && player.getRandom().nextFloat() < OXIDATION_CHANCE) {
                // Keeps enchantments, custom names, damage and all other components.
                inventory.setItem(i, stack.transmuteCopy(oxidized));
            }
        }
    }

    /** Oxidizes a stack that was thrown into a water cauldron. Uses up one water level per stage. */
    @SubscribeEvent
    public static void onItemEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof ItemEntity itemEntity)) {
            return;
        }
        Level level = itemEntity.level();
        if (!(level instanceof ServerLevel serverLevel) || itemEntity.isRemoved() || itemEntity.getAge() <= CAULDRON_DELAY) {
            return;
        }

        ItemStack stack = itemEntity.getItem();
        Item oxidized = ModMaps.OXIDATION_MAP_FOR_CAULDRON.get(stack.getItem());
        BlockPos pos = itemEntity.blockPosition();
        if (oxidized == null || !level.getBlockState(pos).is(Blocks.WATER_CAULDRON)) {
            return;
        }

        useCauldron(serverLevel, pos);
        // A new entity, because its age has to start from 0 for the next stage.
        ItemEntity result = new ItemEntity(level, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(),
                stack.transmuteCopy(oxidized, stack.getCount()), 0.0, 0.0, 0.0);
        itemEntity.discard();
        level.addFreshEntity(result);
    }

    /** Right-clicking a water cauldron oxidizes one item from the held stack. */
    @SubscribeEvent
    public static void onUseItemOnCauldron(UseItemOnBlockEvent event) {
        Player player = event.getPlayer();
        ItemStack stack = event.getItemStack();
        BlockPos pos = event.getPos();
        Item oxidized = ModMaps.getOxidized(stack.getItem());
        if (player == null || oxidized == null || !event.getLevel().getBlockState(pos).is(Blocks.WATER_CAULDRON)) {
            return;
        }

        InteractionHand hand = event.getHand();
        if (event.getLevel() instanceof ServerLevel serverLevel) {
            ItemStack result = stack.transmuteCopy(oxidized, 1);
            useCauldron(serverLevel, pos);
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, result));
        }
        event.cancelWithResult(InteractionResult.SUCCESS);
    }

    /** Runs before the block and item get their turn, because sneaking players would otherwise skip the battery. */
    @SubscribeEvent
    public static void onUseItemOnBattery(UseItemOnBlockEvent event) {
        Player player = event.getPlayer();
        if (player != null && CopperBatteryBlockEntity.accepts(event.getItemStack(), player.isShiftKeyDown())
                && event.getLevel().getBlockEntity(event.getPos()) instanceof CopperBatteryBlockEntity battery) {
            if (!event.getLevel().isClientSide()) {
                battery.useItem(player, event.getHand(), player.isShiftKeyDown());
            }
            event.cancelWithResult(InteractionResult.SUCCESS);
        }
    }

    private static void useCauldron(ServerLevel level, BlockPos pos) {
        LayeredCauldronBlock.lowerFillLevel(level.getBlockState(pos), level, pos);
        level.sendParticles(ParticleTypes.BUBBLE, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 10, 0.3, 0.2, 0.3, 0.05);
        level.sendParticles(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 5, 0.1, 0.1, 0.1, 0.01);
        level.playSound(null, pos, SoundEvents.COPPER_HIT, SoundSource.BLOCKS, 1.0f, 1.0f);
        level.gameEvent(null, GameEvent.ITEM_INTERACT_FINISH, pos);
    }
}
