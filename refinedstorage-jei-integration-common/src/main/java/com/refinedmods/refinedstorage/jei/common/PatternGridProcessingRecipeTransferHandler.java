package com.refinedmods.refinedstorage.jei.common;

import com.refinedmods.refinedstorage.api.resource.ResourceAmount;
import com.refinedmods.refinedstorage.common.autocrafting.patterngrid.AbstractPatternGridContainerMenu;

import java.util.List;
import java.util.Optional;

import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IUniversalRecipeTransferHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import org.jspecify.annotations.Nullable;

class PatternGridProcessingRecipeTransferHandler<T extends AbstractPatternGridContainerMenu>
    implements IUniversalRecipeTransferHandler<T> {
    private final Class<T> clazz;

    PatternGridProcessingRecipeTransferHandler(final Class<T> clazz) {
        this.clazz = clazz;
    }

    @Override
    public Class<T> getContainerClass() {
        return clazz;
    }

    @Override
    public Optional<MenuType<T>> getMenuType() {
        return Optional.empty();
    }

    @Override
    @Nullable
    public IRecipeTransferError transferRecipe(
        final T container,
        final Object recipe,
        final IRecipeSlotsView recipeSlots,
        final Player player,
        final boolean maxTransfer,
        final boolean doTransfer
    ) {
        if (doTransfer) {
            final List<List<ResourceAmount>> inputs = SlotUtil.getResources(recipeSlots, RecipeIngredientRole.INPUT);
            final List<List<ResourceAmount>> outputs = SlotUtil.getResources(recipeSlots, RecipeIngredientRole.OUTPUT);
            container.transferProcessingRecipe(inputs, outputs);
        }
        return AbstractPatternGridRecipeTransferHandler.autocraftableHint(container.getRepository(), recipeSlots);
    }
}
