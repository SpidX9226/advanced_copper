package net.spidx.advanced_copper_mod;

import net.spidx.advanced_copper_mod.block.ModBlockEntities;
import net.spidx.advanced_copper_mod.block.ModBlocks;
import net.spidx.advanced_copper_mod.item.ModCreativeModTabs;
import net.spidx.advanced_copper_mod.item.ModItems;
import net.spidx.advanced_copper_mod.util.ModDataComponents;
import net.spidx.advanced_copper_mod.util.ModMenuType;
import net.spidx.advanced_copper_mod.util.ModRecipeBookCategories;
import net.spidx.advanced_copper_mod.util.ModRecipeSerializer;
import net.spidx.advanced_copper_mod.util.ModRecipeType;
import net.spidx.advanced_copper_mod.util.ModSounds;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.neoforge.registries.datamaps.*;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(AdvancedCopperMod.MOD_ID)
public class AdvancedCopperMod {
    public static final String MOD_ID = "advanced_copper";
    private static final Logger LOGGER = LogUtils.getLogger();

    public AdvancedCopperMod(IEventBus modEventBus, ModContainer modContainer)
    {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);
        ModCreativeModTabs.register(modEventBus);

        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModDataComponents.DATA_COMPONENTS.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        ModRecipeType.RECIPE_TYPE.register(modEventBus);
        ModRecipeSerializer.RECIPE_SERIALIZER.register(modEventBus);
        ModRecipeBookCategories.RECIPE_BOOK_CATEGORY.register(modEventBus);
        ModMenuType.MENU_TYPE.register(modEventBus);

        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::registerCapabilities);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }


    // Lets pipes and other modded item transport access the furnace, vanilla hoppers work without this.
    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.PRODUCTION_FURNACE_BLOCK_ENTITY.get(),
                (furnace, side) -> side == null ? new InvWrapper(furnace) : new SidedInvWrapper(furnace, side)
        );
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        //if (event.getTabKey() == CreativeModeTabs.INGREDIENTS)
        //    event.accept(ModItems.OXIDIZED_COPPER_INGOT);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
        }
    }
}