package com.refinedmods.refinedstorage.jei.common;

import com.refinedmods.refinedstorage.common.autocrafting.patterngrid.AbstractPatternGridContainerMenu;

import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import org.jspecify.annotations.Nullable;

class PatternGridStonecutterRecipeTransferHandler<T extends AbstractPatternGridContainerMenu>
    extends AbstractPatternGridRecipeTransferHandler<T, RecipeHolder<StonecutterRecipe>> {
    PatternGridStonecutterRecipeTransferHandler(final Class<T> clazz) {
        super(clazz);
    }

    @Override
    public IRecipeType<RecipeHolder<StonecutterRecipe>> getRecipeType() {
        return RecipeTypes.STONECUTTING;
    }

    @Override
    @Nullable
    public IRecipeTransferError transferRecipe(final T containerMenu,
                                               final RecipeHolder<StonecutterRecipe> recipe,
                                               final IRecipeSlotsView recipeSlots,
                                               final Player player,
                                               final boolean maxTransfer,
                                               final boolean doTransfer) {
        if (doTransfer) {
            final var inputStacks = SlotUtil.getItems(recipeSlots, RecipeIngredientRole.INPUT);
            final var outputStacks = SlotUtil.getItems(recipeSlots, RecipeIngredientRole.OUTPUT);
            if (inputStacks.isEmpty()
                || outputStacks.isEmpty()
                || inputStacks.getFirst().isEmpty()
                || outputStacks.getFirst().isEmpty()) {
                return null;
            }
            containerMenu.transferStonecutterRecipe(
                inputStacks.getFirst().getFirst(),
                outputStacks.getFirst().getFirst()
            );
        }
        return autocraftableHint(containerMenu.getRepository(), recipeSlots);
    }
}
