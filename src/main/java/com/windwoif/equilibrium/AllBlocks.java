package com.windwoif.equilibrium;

import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.ModelGen;
import com.simibubi.create.foundation.data.TagGen;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.windwoif.equilibrium.content.extractor.ExtractorBlock;
import com.windwoif.equilibrium.content.pump.PumpBlock;
import com.windwoif.equilibrium.content.valve.ValveBlock;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.Direction;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;

import javax.annotation.ParametersAreNonnullByDefault;

import static com.windwoif.equilibrium.AllItems.HAMMER;
import static com.windwoif.equilibrium.Equilibrium.MODID;
import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;


@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class AllBlocks {
    public static final BlockEntry<ValveBlock> VALVE_BLOCK = Equilibrium.REGISTRATE
            .block("valve", ValveBlock::new)
            .initialProperties(() -> Blocks.DEEPSLATE)
            .blockstate((ctx, prov) -> {
                ModelFile off = prov.models().getExistingFile(fromNamespaceAndPath(MODID, "block/valve/off"));
                ModelFile on = prov.models().getExistingFile(fromNamespaceAndPath(MODID, "block/valve/on"));
                prov.getVariantBuilder(ctx.getEntry())
                        .forAllStatesExcept(state -> {
                            Direction dir = state.getValue(BlockStateProperties.FACING);
                            boolean powered = state.getValue(BlockStateProperties.POWERED);
                            ModelFile model = powered ? on : off;
                            int xRot = 0;
                            int yRot = 0;
                            if (!(dir == Direction.UP || dir == Direction.DOWN)) {
                                xRot = 90;
                                yRot = (int) dir.toYRot();
                            }
                            return ConfiguredModel.builder()
                                    .modelFile(model)
                                    .rotationX(xRot)
                                    .rotationY(yRot)
                                    .build();
                        });
            })
            .transform(TagGen.pickaxeOnly())
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .item()
            .tab(CreativeModeTabs.FUNCTIONAL_BLOCKS)
            .transform(ModelGen.customItemModel())
            .recipe((ctx, provider) -> ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ctx.get())
                    .requires(Items.POLISHED_DEEPSLATE)
                    .requires(Items.REDSTONE)
                    .unlockedBy("has_hammer", RegistrateRecipeProvider.has(HAMMER))
                    .save(provider, Equilibrium.modLoc("valve")))
            .register();

    public static final BlockEntry<PumpBlock> PUMP = Equilibrium.REGISTRATE
            .block("pump", PumpBlock::new)
            .initialProperties(() -> Blocks.DEEPSLATE)
            .properties(BlockBehaviour.Properties::noOcclusion)
            .blockstate(BlockStateGen.directionalBlockProvider(true))
            .transform(TagGen.pickaxeOnly())
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .item()
            .tab(CreativeModeTabs.FUNCTIONAL_BLOCKS)
            .transform(ModelGen.customItemModel())
            .recipe((ctx, provider) -> ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ctx.get())
                    .requires(VALVE_BLOCK)
                    .requires(com.simibubi.create.AllBlocks.COGWHEEL.asItem())
                    .unlockedBy("has_hammer", RegistrateRecipeProvider.has(HAMMER))
                    .save(provider, Equilibrium.modLoc("pump")))
            .register();


    public static final BlockEntry<ExtractorBlock> EXTRACTOR = Equilibrium.REGISTRATE
            .block("extracting_chute", ExtractorBlock::new)
            .initialProperties(() -> Blocks.DEEPSLATE)
            .properties(BlockBehaviour.Properties::noOcclusion)
            .blockstate((ctx, prov) -> prov.getVariantBuilder(ctx.getEntry())
                    .forAllStates(state -> ConfiguredModel.builder()
                            .modelFile(prov.models().getExistingFile(Equilibrium.modLoc("block/extracting_chute/block")))
                            .build()))
            .transform(TagGen.pickaxeOnly())
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .item()
            .tab(CreativeModeTabs.FUNCTIONAL_BLOCKS)
            .model((ctx, prov) -> prov.withExistingParent(ctx.getName(), Equilibrium.modLoc("block/extracting_chute/item")))
            .transform(ModelGen.customItemModel())
            .register();

    public static void init() {}
}
