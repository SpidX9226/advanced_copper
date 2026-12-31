package net.spidx.advanced_copper_mod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.ModBlockEntities;
import net.spidx.advanced_copper_mod.util.ModDataComponents;
import net.spidx.advanced_copper_mod.util.ModMaps;
import net.spidx.advanced_copper_mod.util.ModSounds;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Oxidizing one copper ingot by one stage gives 1 charge, restoring one item by one stage costs 1 charge.
 * A lightning strike fills the battery completely.
 * A charged battery also shocks everything in the water it touches, and attracts items while it has a redstone signal.
 */
public class CopperBatteryBlockEntity extends BlockEntity {
    public static final int CAPACITY = 60;
    /** How long one charge runs a production furnace, enough for two items by default. */
    public static final int FURNACE_TICKS_PER_CHARGE = 200;

    public static final ResourceKey<DamageType> ELECTRIC_SHOCK = ResourceKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(AdvancedCopperMod.MOD_ID, "electric_shock"));
    private static final int SHOCK_RANGE = 5;
    private static final int SHOCK_INTERVAL = 20;
    private static final float SHOCK_DAMAGE = 4.0f;

    private static final int MAGNET_RANGE = 8;
    /** Items stop being pulled here, which is in the blocks right next to the battery. */
    private static final double MAGNET_STOP_DISTANCE = 1.25;
    private static final double MAGNET_STRENGTH = 0.1;
    /** One charge moves items for this long. Holding or waiting for items is free. */
    private static final int MAGNET_TICKS_PER_CHARGE = 100;
    private static final int HUM_LENGTH = 40;

    private int charge;
    private int magnetTicks;

    public CopperBatteryBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.COPPER_BATTERY_BLOCK_ENTITY.get(), pos, state);
    }

    public int getCharge() {
        return this.charge;
    }

    /** The charge scaled to 0..steps. Only an empty battery returns 0, and only a full one returns the maximum. */
    public int getCharge(int steps) {
        return this.charge == 0 ? 0 : 1 + this.charge * (steps - 1) / CAPACITY;
    }

    public void setCharge(int charge) {
        charge = Mth.clamp(charge, 0, CAPACITY);
        if (this.charge != charge) {
            this.charge = charge;
            this.updateGauge();
            this.setChanged();
        }
    }

    /** Called when lightning hits a rod attached to the battery. */
    public void strike() {
        if (this.charge < CAPACITY && this.level != null) {
            this.setCharge(CAPACITY);
            this.playSound(ModSounds.BATTERY_STRIKE.get());
        }
    }

    public void tick(ServerLevel level, BlockPos pos, BlockState state) {
        if (this.charge > 0 && level.getGameTime() % SHOCK_INTERVAL == 0) {
            this.shockWater(level, pos);
        }
        if (this.charge > 0 && state.getValue(CopperBatteryBlock.POWERED)) {
            this.attractItems(level, pos);
        }
    }

    /** Damages everything in the water connected to the battery. One charge is used per shock, no matter how many are hit. */
    private void shockWater(ServerLevel level, BlockPos pos) {
        // Looking for victims first is much cheaper than searching the water every time.
        List<LivingEntity> victims = level.getEntitiesOfClass(LivingEntity.class, new AABB(pos).inflate(SHOCK_RANGE),
                entity -> entity.isAlive() && entity.isInWater());
        if (victims.isEmpty()) {
            return;
        }

        Set<BlockPos> water = findWater(level, pos);
        DamageSource shock = new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(ELECTRIC_SHOCK));
        boolean hit = false;
        for (LivingEntity victim : victims) {
            if (BlockPos.betweenClosedStream(victim.getBoundingBox()).anyMatch(water::contains) && victim.hurtServer(level, shock, SHOCK_DAMAGE)) {
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, victim.getX(), victim.getY(0.5), victim.getZ(), 15, 0.3, 0.4, 0.3, 0.1);
                hit = true;
            }
        }

        if (hit) {
            this.setCharge(this.charge - 1);
            this.playSound(ModSounds.BATTERY_SHOCK.get());
        }
    }

    /** All water blocks in range that are connected to the battery through other water. */
    private static Set<BlockPos> findWater(Level level, BlockPos start) {
        BoundingBox range = new BoundingBox(start).inflatedBy(SHOCK_RANGE);
        Set<BlockPos> found = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            BlockPos current = queue.remove();
            for (Direction direction : Direction.values()) {
                BlockPos next = current.relative(direction);
                if (range.isInside(next) && level.getFluidState(next).is(FluidTags.WATER) && found.add(next)) {
                    queue.add(next);
                }
            }
        }
        return found;
    }

    private void attractItems(ServerLevel level, BlockPos pos) {
        Vec3 center = Vec3.atCenterOf(pos);
        boolean moving = false;
        for (ItemEntity item : level.getEntitiesOfClass(ItemEntity.class, new AABB(pos).inflate(MAGNET_RANGE))) {
            Vec3 path = center.subtract(item.position());
            if (path.length() <= MAGNET_STOP_DISTANCE) {
                continue;
            }

            Vec3 direction = path.normalize();
            item.setDeltaMovement(item.getDeltaMovement().scale(0.9).add(direction.scale(MAGNET_STRENGTH)));
            item.hasImpulse = true;
            // Items stuck behind a wall don't use up charge.
            moving |= item.position().subtract(item.xOld, item.yOld, item.zOld).dot(direction) > 0.01;
        }

        if (moving) {
            if (this.magnetTicks % HUM_LENGTH == 0) {
                this.playSound(ModSounds.BATTERY_HUM.get());
            }
            if (++this.magnetTicks >= MAGNET_TICKS_PER_CHARGE) {
                this.magnetTicks = 0;
                this.setCharge(this.charge - 1);
            }
        }
    }

    private void playSound(SoundEvent sound) {
        if (this.level != null) {
            this.level.playSound(null, this.worldPosition, sound, SoundSource.BLOCKS, 1.0f, 0.95f + this.level.random.nextFloat() * 0.1f);
        }
    }

    public void updateGauge() {
        BlockState state = this.getBlockState().setValue(CopperBatteryBlock.CHARGE_LEVEL, this.getCharge(4));
        if (this.level != null && !this.level.isClientSide && state != this.getBlockState()) {
            this.level.setBlockAndUpdate(this.worldPosition, state);
        }
    }

    public void showCharge(Player player) {
        player.displayClientMessage(Component.translatable("tooltip.advanced_copper.copper_battery.charge", this.charge, CAPACITY), true);
    }

    /** Takes one charge from any battery next to the position. Returns false if there is none. */
    public static boolean takeCharge(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (level.getBlockEntity(pos.relative(direction)) instanceof CopperBatteryBlockEntity battery && battery.charge > 0) {
                battery.setCharge(battery.charge - 1);
                return true;
            }
        }
        return false;
    }

    /** Whether using this item on a battery does something, see {@link #useItem}. */
    public static boolean accepts(ItemStack stack, boolean sneaking) {
        Item item = stack.getItem();
        return sneaking ? ModMaps.BATTERY_FUEL_MAP.containsKey(item)
                : ModMaps.OXIDATION_MAP.containsKey(item) || ModMaps.RESTORATION_MAP.containsKey(item);
    }

    /** Sneaking oxidizes the held ingots to charge the battery, otherwise the held items are restored using its charge. */
    public void useItem(Player player, InteractionHand hand, boolean sneaking) {
        ItemStack stack = player.getItemInHand(hand);
        Item result = (sneaking ? ModMaps.BATTERY_FUEL_MAP : ModMaps.RESTORATION_MAP).get(stack.getItem());
        int count = result == null ? 0 : Math.min(stack.getCount(), sneaking ? CAPACITY - this.charge : this.charge);
        if (count > 0) {
            ItemStack converted = stack.transmuteCopy(result, count);
            stack.shrink(count);
            if (stack.isEmpty()) {
                player.setItemInHand(hand, converted);
            } else if (!player.addItem(converted)) {
                player.drop(converted, false);
            }

            this.setCharge(this.charge + (sneaking ? count : -count));
            if (this.level instanceof ServerLevel serverLevel) {
                this.playSound(sneaking ? ModSounds.BATTERY_CHARGE.get() : ModSounds.BATTERY_DISCHARGE.get());
                serverLevel.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1.1,
                        this.worldPosition.getZ() + 0.5, 10, 0.3, 0.1, 0.3, 0.05);
            }
        }
        this.showCharge(player);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("charge", this.charge);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.charge = Mth.clamp(tag.getIntOr("charge", 0), 0, CAPACITY);
    }

    // The two methods below keep the charge in the item when the battery is mined and placed again.

    @Override
    protected void applyImplicitComponents(DataComponentGetter components) {
        super.applyImplicitComponents(components);
        this.charge = components.getOrDefault(ModDataComponents.CHARGE.get(), 0);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        if (this.charge > 0) {
            // Empty batteries have no component, so they stack with newly crafted ones.
            components.set(ModDataComponents.CHARGE.get(), this.charge);
        }
    }
}
