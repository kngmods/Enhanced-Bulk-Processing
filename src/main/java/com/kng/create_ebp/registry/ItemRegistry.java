package com.kng.create_ebp.registry;

import com.tterrag.registrate.util.entry.FluidEntry;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.REGISTRATE;

public class ItemRegistry {

    public static final ItemEntry<Item> NETHERRAX_INGOT = REGISTRATE.item("netherrax_ingot", Item::new).register();
    public static final ItemEntry<Item> NETHERRAX_SHEET = REGISTRATE.item("netherrax_sheet", Item::new).register();
    public static final ItemEntry<Item> NETHERRAX_HEATER = REGISTRATE.item("netherrax_heater", Item::new).register();

    public static final ItemEntry<Item> HARDENED_NETHERRAX_INGOT = REGISTRATE.item("hardened_netherrax_ingot", Item::new).register();
    public static final ItemEntry<Item> HARDENED_NETHERRAX_SHEET = REGISTRATE.item("hardened_netherrax_sheet", Item::new).register();
    public static final ItemEntry<Item> HARDENED_NETHERRAX_HEATER = REGISTRATE.item("hardened_netherrax_heater", Item::new).register();

    public static final ItemEntry<Item> IMPURE_IRON_GRIT = REGISTRATE.item("impure_iron_grit", Item::new).register();
    public static final ItemEntry<Item> IMPURE_GOLD_GRIT = REGISTRATE.item("impure_gold_grit", Item::new).register();

    public static void init() {}
}
