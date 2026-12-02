package com.kng.create_ebp.registry;

import com.kng.create_ebp.content.blasting_catalyst.BlastingCatalystBE;
import com.kng.create_ebp.content.electric_blasting_catalyst.ElectricBlastingCatalystBE;
import com.kng.create_ebp.content.electric_blasting_catalyst.ElectricBlastingCatalystBlock;
import com.kng.create_ebp.content.electric_smoking_catalyst.ElectricSmokingCatalystBE;
import com.kng.create_ebp.content.electric_smoking_catalyst.ElectricSmokingCatalystBlock;
import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.kng.create_ebp.content.haunting_catalyst.HauntingCatalystBE;
import com.kng.create_ebp.content.haunting_catalyst.HauntingCatalystBlock;
import com.kng.create_ebp.content.smoking_catalyst.SmokingCatalystBE;
import com.kng.create_ebp.content.washing_catalyst.WashingCatalystBE;
import com.kng.create_ebp.content.blasting_catalyst.BlastingCatalystBlock;
import com.kng.create_ebp.content.smoking_catalyst.SmokingCatalystBlock;
import com.kng.create_ebp.content.washing_catalyst.WashingCatalystBlock;
import com.simibubi.create.AllTags;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import com.tterrag.registrate.util.entry.BlockEntry;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.REGISTRATE;
import static com.simibubi.create.foundation.data.ModelGen.customItemModel;

public class BlockRegistry {

    public static final BlockEntry<BlastingCatalystBlock> POWERED_BLASTING_CATALYST_BLOCK =
            REGISTRATE.block("powered_blasting_catalyst_block", BlastingCatalystBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.noOcclusion()
                            .lightLevel(state -> state.getValue(GenericCatalystBlock.CATALYST_WORKING) ? 10 : 0))
                    .tag(AllTags.AllBlockTags.FAN_TRANSPARENT.tag)
                    .tag(AllTags.AllBlockTags.FAN_PROCESSING_CATALYSTS_BLASTING.tag)
                    .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(),
                            prov.models().cubeAll(ctx.getName(), prov.mcLoc("block/iron_block"))))
                    .item()
                    .transform(customItemModel())
                    .register();

    public static final BlockEntry<WashingCatalystBlock> POWERED_WASHING_CATALYST_BLOCK =
            REGISTRATE.block("powered_washing_catalyst_block", WashingCatalystBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.noOcclusion())
                    .tag(AllTags.AllBlockTags.FAN_TRANSPARENT.tag)
                    .tag(AllTags.AllBlockTags.FAN_PROCESSING_CATALYSTS_SPLASHING.tag)
                    .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(),
                            prov.models().cubeAll(ctx.getName(), prov.mcLoc("block/iron_block"))))
                    .item()
                    .transform(customItemModel())
                    .register();

    public static final BlockEntry<SmokingCatalystBlock> POWERED_SMOKING_CATALYST_BLOCK =
            REGISTRATE.block("powered_smoking_catalyst_block", SmokingCatalystBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.noOcclusion()
                            .lightLevel(state -> state.getValue(GenericCatalystBlock.CATALYST_WORKING) ? 7 : 0))
                    .tag(AllTags.AllBlockTags.FAN_TRANSPARENT.tag)
                    .tag(AllTags.AllBlockTags.FAN_PROCESSING_CATALYSTS_SMOKING.tag)
                    .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(),
                            prov.models().cubeAll(ctx.getName(), prov.mcLoc("block/iron_block"))))
                    .item()
                    .transform(customItemModel())
                    .register();

    public static final BlockEntry<HauntingCatalystBlock> POWERED_HAUNTING_CATALYST_BLOCK =
            REGISTRATE.block("powered_haunting_catalyst_block", HauntingCatalystBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.noOcclusion()
                            .lightLevel(state -> state.getValue(GenericCatalystBlock.CATALYST_WORKING) ? 7 : 0))
                    .tag(AllTags.AllBlockTags.FAN_TRANSPARENT.tag)
                    .tag(AllTags.AllBlockTags.FAN_PROCESSING_CATALYSTS_HAUNTING.tag)
                    .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(),
                            prov.models().cubeAll(ctx.getName(), prov.mcLoc("block/iron_block"))))
                    .item()
                    .transform(customItemModel())
                    .register();

    public static final BlockEntry<ElectricBlastingCatalystBlock> ELECTRIC_BLASTING_CATALYST_BLOCK =
            REGISTRATE.block("electric_blasting_catalyst_block", ElectricBlastingCatalystBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.noOcclusion()
                            .lightLevel(state -> state.getValue(GenericCatalystBlock.CATALYST_WORKING) ? 10 : 0))
                    .tag(AllTags.AllBlockTags.FAN_TRANSPARENT.tag)
                    .tag(AllTags.AllBlockTags.FAN_PROCESSING_CATALYSTS_BLASTING.tag)
                    .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(),
                            prov.models().cubeAll(ctx.getName(), prov.mcLoc("block/iron_block"))))
                    .item()
                    .transform(customItemModel())
                    .register();

    public static final BlockEntry<ElectricSmokingCatalystBlock> ELECTRIC_SMOKING_CATALYST_BLOCK =
            REGISTRATE.block("electric_smoking_catalyst_block", ElectricSmokingCatalystBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.noOcclusion()
                            .lightLevel(state -> state.getValue(GenericCatalystBlock.CATALYST_WORKING) ? 7 : 0))
                    .tag(AllTags.AllBlockTags.FAN_TRANSPARENT.tag)
                    .tag(AllTags.AllBlockTags.FAN_PROCESSING_CATALYSTS_SMOKING.tag)
                    .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(),
                            prov.models().cubeAll(ctx.getName(), prov.mcLoc("block/iron_block"))))
                    .item()
                    .transform(customItemModel())
                    .register();

    public static final BlockEntityEntry<BlastingCatalystBE> POWERED_BLASTING_CATALYST_BE =
            REGISTRATE.blockEntity("blasting_catalyst", BlastingCatalystBE::new)
                    .validBlocks(POWERED_BLASTING_CATALYST_BLOCK)
                    .register();

    public static final BlockEntityEntry<WashingCatalystBE> POWERED_WASHING_CATALYST_BE =
            REGISTRATE.blockEntity("washing_catalyst", WashingCatalystBE::new)
                    .validBlocks(POWERED_WASHING_CATALYST_BLOCK)
                    .register();

    public static final BlockEntityEntry<SmokingCatalystBE> POWERED_SMOKING_CATALYST_BE =
            REGISTRATE.blockEntity("smoking_catalyst", SmokingCatalystBE::new)
                    .validBlocks(POWERED_SMOKING_CATALYST_BLOCK)
                    .register();

    public static final BlockEntityEntry<HauntingCatalystBE> POWERED_HAUNTING_CATALYST_BE =
            REGISTRATE.blockEntity("haunting_catalyst", HauntingCatalystBE::new)
                    .validBlocks(POWERED_HAUNTING_CATALYST_BLOCK)
                    .register();

    public static final BlockEntityEntry<ElectricBlastingCatalystBE> ELECTRIC_BLASTING_CATALYST_BE =
            REGISTRATE.blockEntity("electric_blasting_catalyst", ElectricBlastingCatalystBE::new)
                    .validBlocks(ELECTRIC_BLASTING_CATALYST_BLOCK)
                    .register();

    public static final BlockEntityEntry<ElectricSmokingCatalystBE> ELECTRIC_SMOKING_CATALYST_BE =
            REGISTRATE.blockEntity("electric_smoking_catalyst", ElectricSmokingCatalystBE::new)
                    .validBlocks(ELECTRIC_SMOKING_CATALYST_BLOCK)
                    .register();

    public static void init() {}
}
