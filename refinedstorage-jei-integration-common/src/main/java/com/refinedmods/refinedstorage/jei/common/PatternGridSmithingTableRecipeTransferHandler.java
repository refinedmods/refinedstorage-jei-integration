package com.refinedmods.refinedstorage.jei.common;

import com.refinedmods.refinedstorage.common.autocrafting.patterngrid.AbstractPatternGridContainerMenu;
import com.refinedmods.refinedstorage.common.support.resource.ItemResource;

import java.util.List;

import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SmithingRecipe;
import org.jspecify.annotations.Nullable;

class PatternGridSmithingTableRecipeTransferHandler<T extends AbstractPatternGridContainerMenu>
    extends AbstractPatternGridRecipeTransferHandler<T, RecipeHolder<SmithingRecipe>> {
    PatternGridSmithingTableRecipeTransferHandler(final Class<T> clazz) {
        super(clazz);
    }

    @Override
    public IRecipeType<RecipeHolder<SmithingRecipe>> getRecipeType() {
        return RecipeTypes.SMITHING;
    }

    @Override
    @Nullable
    public IRecipeTransferError transferRecipe(final T containerMenu,
                                               final RecipeHolder<SmithingRecipe> recipe,
                                               final IRecipeSlotsView recipeSlots,
                                               final Player player,
                                               final boolean maxTransfer,
                                               final boolean doTransfer) {
        if (doTransfer) {
            final List<List<ItemResource>> inputSlots = SlotUtil.getItems(recipeSlots, RecipeIngredientRole.INPUT);
            if (inputSlots.size() != 3) {
                return null;
            }
            containerMenu.transferSmithingTableRecipe(
                inputSlots.getFirst(),
                inputSlots.get(1),
                inputSlots.get(2)
            );
        }
        return autocraftableHint(containerMenu.getRepository(), recipeSlots);
    }
}
