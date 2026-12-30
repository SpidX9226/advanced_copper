package net.spidx.advanced_copper_mod.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.spidx.advanced_copper_mod.block.custom.CopperBatteryBlockEntity;
import net.spidx.advanced_copper_mod.util.ModDataComponents;

import java.util.List;

/** Shows the stored charge as a bar and in the tooltip. */
public class CopperBatteryItem extends BlockItem {
    private static final int BAR_COLOR = 0x4ADECB;

    public CopperBatteryItem(Block block, Properties properties) {
        super(block, properties);
    }

    private static int getCharge(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.CHARGE.get(), 0);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return getCharge(stack) > 0;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.max(1, 13 * getCharge(stack) / CopperBatteryBlockEntity.CAPACITY);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return BAR_COLOR;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(line("charge", getCharge(stack), CopperBatteryBlockEntity.CAPACITY));
        lines.add(line("charging"));
        lines.add(line("restoring"));
        lines.add(line("furnace"));
        lines.add(line("water"));
        lines.add(line("magnet"));
    }

    private static Component line(String key, Object... args) {
        return Component.translatable("tooltip.advanced_copper.copper_battery." + key, args).withStyle(ChatFormatting.GRAY);
    }
}
