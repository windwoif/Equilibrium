package com.windwoif.equilibrium;

import com.tterrag.registrate.util.entry.RegistryEntry;
import com.windwoif.equilibrium.content.chemicalStack.ChemicalMixingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;

import static com.windwoif.equilibrium.Equilibrium.REGISTRATE;

public class AllRecipeSerializers {
    public static final RegistryEntry<SimpleCraftingRecipeSerializer<ChemicalMixingRecipe>> CHEMICAL_MIXING =
            REGISTRATE.simple("chemical_mixing", Registries.RECIPE_SERIALIZER,
                    () -> new SimpleCraftingRecipeSerializer<>(
                            (id, category) -> new ChemicalMixingRecipe(id, category)));

    public static void init() {
    }
}
