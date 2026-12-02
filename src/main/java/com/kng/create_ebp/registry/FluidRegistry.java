package com.kng.create_ebp.registry;

import com.kng.create_ebp.CreateEnhancedBulkProcessing;
import com.simibubi.create.AllFluids;
import com.tterrag.registrate.builders.FluidBuilder;
import com.tterrag.registrate.util.entry.FluidEntry;
import net.createmod.catnip.theme.Color;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import org.joml.Vector3f;

import java.util.function.Supplier;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.REGISTRATE;

public class FluidRegistry {

    public static final FluidEntry<BaseFlowingFluid.Flowing> HAUNTING_OIL_FLUID = REGISTRATE
            .fluid("haunting_oil",
                    CreateEnhancedBulkProcessing.asResource("fluid/haunting_oil_still"),
                    CreateEnhancedBulkProcessing.asResource("fluid/haunting_oil_flow"))
            .lang("Haunting Oil")
            .properties(p -> p.density(1500)
                    .viscosity(2000)
                    .lightLevel(10))
            .fluidProperties(p -> p.levelDecreasePerBlock(3)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .bucket()
            .build().register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> CRIMSON_ACID_FLUID = REGISTRATE
            .fluid("crimson_acid",
                    CreateEnhancedBulkProcessing.asResource("fluid/crimson_acid_still"),
                    CreateEnhancedBulkProcessing.asResource("fluid/crimson_acid_flow"))
            .lang("Crimson Acid")
            .properties(p -> p.density(1500)
                    .viscosity(2000)
                    .lightLevel(10))
            .fluidProperties(p -> p.levelDecreasePerBlock(3)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .bucket()
            .build().register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> CRIMSON_ACID_BASE_FLUID = REGISTRATE
            .fluid("crimson_acid",
                    CreateEnhancedBulkProcessing.asResource("fluid/crimson_acid_base_still"),
                    CreateEnhancedBulkProcessing.asResource("fluid/crimson_acid_base_flow"))
            .lang("Crimson Acid Base")
            .properties(p -> p.density(1500)
                    .viscosity(2000)
                    .lightLevel(10))
            .fluidProperties(p -> p.levelDecreasePerBlock(3)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .bucket()
            .build().register();

    public static class TransparentFluidType extends AllFluids.TintedFluidType {
        protected TransparentFluidType(FluidType.Properties properties, ResourceLocation stillTexture, ResourceLocation flowingTexture) {
            super(properties, stillTexture, flowingTexture);
        }

        @Override
        protected int getTintColor(FluidStack stack) {
            return NO_TINT;
        }

        @Override
        protected int getTintColor(FluidState state, BlockAndTintGetter getter, BlockPos pos) {
            return NO_TINT;
        }
    }



    private static class SolidRenderedPlaceableFluidType extends AllFluids.TintedFluidType {

        private Vector3f fogColor;
        private Supplier<Float> fogDistance;

        public static FluidBuilder.FluidTypeFactory create(int fogColor, Supplier<Float> fogDistance) {
            return (p, s, f) -> {
                SolidRenderedPlaceableFluidType fluidType = new SolidRenderedPlaceableFluidType(p, s, f);
                fluidType.fogColor = new Color(fogColor, false).asVectorF();
                fluidType.fogDistance = fogDistance;
                return fluidType;
            };
        }

        private SolidRenderedPlaceableFluidType(Properties properties, ResourceLocation stillTexture,
                                                ResourceLocation flowingTexture) {
            super(properties, stillTexture, flowingTexture);
        }

        @Override
        protected int getTintColor(FluidStack stack) {
            return NO_TINT;
        }

        /*
         * Removing alpha from tint prevents optifine from forcibly applying biome
         * colors to modded fluids (this workaround only works for fluids in the solid
         * render layer)
         */
        @Override
        public int getTintColor(FluidState state, BlockAndTintGetter world, BlockPos pos) {
            return 0x00ffffff;
        }

        @Override
        protected Vector3f getCustomFogColor() {
            return fogColor;
        }

        @Override
        protected float getFogDistanceModifier() {
            return fogDistance.get();
        }
    }

    public static void register() {}
}
