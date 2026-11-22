package com.windwoif.equilibrium.content.chemicalStack;

import com.windwoif.equilibrium.AllRecipeSerializers;
import com.windwoif.equilibrium.content.recipe.chemical.Chemical;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;

/**
 * Combines chemical stacks into one carrying the summed contents.
 */
public class ChemicalMixingRecipe extends CustomRecipe {
    public ChemicalMixingRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        int stacks = 0;
        Map<Chemical, Long> contents = new HashMap<>();
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) continue;
            if (!(stack.getItem() instanceof ChemicalStackItem chemicalStack)) return false;
            addContents(contents, stack, chemicalStack);
            stacks++;
        }
        return stacks > 1 && ChemicalStackItem.getVolume(contents) <= ChemicalStackItem.MAX_VOLUME;
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess access) {
        Map<Chemical, Long> contents = new HashMap<>();
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (!(stack.getItem() instanceof ChemicalStackItem chemicalStack)) continue;
            addContents(contents, stack, chemicalStack);
        }
        return contents.isEmpty() ? ItemStack.EMPTY : ChemicalStackItem.create(contents);
    }

    private static void addContents(Map<Chemical, Long> contents, ItemStack stack, ChemicalStackItem item) {
        item.getContents(stack).forEach((chemical, amount) ->
                contents.merge(chemical, amount * stack.getCount(), Long::sum));
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return AllRecipeSerializers.CHEMICAL_MIXING.get();
    }
}
