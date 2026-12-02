package com.kng.create_ebp;

import com.kng.create_ebp.config.ClientConfig;
import com.kng.create_ebp.config.ServerConfig;
import com.kng.create_ebp.registry.BlockRegistry;
import com.kng.create_ebp.registry.FluidRegistry;
import com.kng.create_ebp.registry.ItemRegistry;
import com.kng.create_ebp.registry.SoundRegistry;
import com.simibubi.create.foundation.data.CreateRegistrate;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateEnhancedBulkProcessing.MODID)
public class CreateEnhancedBulkProcessing {

    public static final String MODID = "create_ebp";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID);


    static {
        REGISTRATE.defaultCreativeTab((ResourceKey<CreativeModeTab>) null);
    }

    public CreateEnhancedBulkProcessing(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);

        modEventBus.addListener(this::commonSetup);

        REGISTRATE.registerEventListeners(modEventBus);
        REGISTRATE.setCreativeTab(EBPCreativeTabs.MAIN_TAB);
        BlockRegistry.init();
        FluidRegistry.register();
        ItemRegistry.init();

        SoundRegistry.register(modEventBus);
        EBPCreativeTabs.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.register(new CustomEventHandler());

        modEventBus.addListener((RegisterCapabilitiesEvent event) ->
                event.registerBlockEntity(Capabilities.FluidHandler.BLOCK,
                        BlockRegistry.POWERED_BLASTING_CATALYST_BE.get(), (be, side) -> be.getMedium().getHandler() instanceof IFluidHandler h ? h : null));

        modEventBus.addListener((RegisterCapabilitiesEvent event) ->
                event.registerBlockEntity(Capabilities.FluidHandler.BLOCK,
                        BlockRegistry.POWERED_WASHING_CATALYST_BE.get(), (be, side) -> be.getMedium().getHandler() instanceof IFluidHandler h ? h : null));

        modEventBus.addListener((RegisterCapabilitiesEvent event) ->
                event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                        BlockRegistry.POWERED_SMOKING_CATALYST_BE.get(), (be, side) -> be.getMedium().getHandler() instanceof IItemHandler h ? h : null));

        modEventBus.addListener((RegisterCapabilitiesEvent event) ->
                event.registerBlockEntity(Capabilities.FluidHandler.BLOCK,
                        BlockRegistry.POWERED_HAUNTING_CATALYST_BE.get(), (be, side) -> be.getMedium().getHandler() instanceof IFluidHandler h ? h : null));

        modEventBus.addListener((RegisterCapabilitiesEvent event) ->
                event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK,
                        BlockRegistry.ELECTRIC_BLASTING_CATALYST_BE.get(), (be, side) -> be.getMedium().getHandler() instanceof IEnergyStorage h ? h : null));

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
