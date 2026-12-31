package net.spidx.advanced_copper_mod.event;

import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.InteractionEvent;
import dev.architectury.event.events.common.TickEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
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
import net.spidx.advanced_copper_mod.block.custom.CopperBatteryBlockEntity;
import net.spidx.advanced_copper_mod.util.ModMaps;

public class ModEvents {
    /** Chance per tick for each copper stack in a player's inventory to oxidize one stage. */
    private static final float OXIDATION_CHANCE = 0.000156f;
    /** Ticks an item has to lie in a water cauldron before it oxidizes one stage. */
    private static final int CAULDRON_DELAY = 20;

    public static void register() {
        TickEvent.PLAYER_PRE.register(ModEvents::oxidizeInventory);
        InteractionEvent.RIGHT_CLICK_BLOCK.register(ModEvents::useItemOnCauldron);
        InteractionEvent.RIGHT_CLICK_BLOCK.register(ModEvents::useItemOnBattery);
    }

    public static void oxidizeInventory(Player player) {
        if (player.level().isClientSide()) {
            return;
        }

        Inventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); ++i) {
            ItemStack stack = inventory.getItem(i);
            Item oxidized = ModMaps.getOxidized(stack.getItem());
            if (oxidized != null && player.getRandom().nextFloat() < OXIDATION_CHANCE) {
                // Keeps enchantments, custom names, damage and all other components.
                inventory.setItem(i, stack.transmuteCopy(oxidized, stack.getCount()));
            }
        }
    }

    /** Oxidizes a stack that was thrown into a water cauldron. Called every tick by ItemEntityMixin. Uses up one water level per stage. */
    public static void oxidizeInCauldron(ItemEntity itemEntity) {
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
    private static EventResult useItemOnCauldron(Player player, InteractionHand hand, BlockPos pos, Direction face) {
        ItemStack stack = player.getItemInHand(hand);
        Item oxidized = ModMaps.getOxidized(stack.getItem());
        if (oxidized == null || player.isSpectator() || !player.level().getBlockState(pos).is(Blocks.WATER_CAULDRON)) {
            return EventResult.pass();
        }

        if (player.level() instanceof ServerLevel serverLevel) {
            ItemStack result = stack.transmuteCopy(oxidized, 1);
            useCauldron(serverLevel, pos);
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, result));
        }
        return EventResult.interruptTrue();
    }

    /** Runs before the block and item get their turn, because sneaking players would otherwise skip the battery. */
    private static EventResult useItemOnBattery(Player player, InteractionHand hand, BlockPos pos, Direction face) {
        if (player.isSpectator() || !CopperBatteryBlockEntity.accepts(player.getItemInHand(hand), player.isShiftKeyDown())
                || !(player.level().getBlockEntity(pos) instanceof CopperBatteryBlockEntity battery)) {
            return EventResult.pass();
        }

        if (!player.level().isClientSide()) {
            battery.useItem(player, hand, player.isShiftKeyDown());
        }
        return EventResult.interruptTrue();
    }

    private static void useCauldron(ServerLevel level, BlockPos pos) {
        LayeredCauldronBlock.lowerFillLevel(level.getBlockState(pos), level, pos);
        level.sendParticles(ParticleTypes.BUBBLE, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 10, 0.3, 0.2, 0.3, 0.05);
        level.sendParticles(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 5, 0.1, 0.1, 0.1, 0.01);
        level.playSound(null, pos, SoundEvents.COPPER_HIT, SoundSource.BLOCKS, 1.0f, 1.0f);
        level.gameEvent(null, GameEvent.ITEM_INTERACT_FINISH, pos);
    }
}
