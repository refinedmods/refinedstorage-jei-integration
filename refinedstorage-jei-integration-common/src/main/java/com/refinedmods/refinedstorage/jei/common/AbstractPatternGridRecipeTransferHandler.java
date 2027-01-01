package com.refinedmods.refinedstorage.jei.common;

import com.refinedmods.refinedstorage.api.resource.ResourceAmount;
import com.refinedmods.refinedstorage.api.resource.repository.ResourceRepository;
import com.refinedmods.refinedstorage.common.api.grid.view.GridResource;
import com.refinedmods.refinedstorage.common.autocrafting.patterngrid.AbstractPatternGridContainerMenu;

import java.util.List;
import java.util.Optional;

import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.world.inventory.MenuType;
import org.jspecify.annotations.Nullable;

abstract class AbstractPatternGridRecipeTransferHandler<T extends AbstractPatternGridContainerMenu, R>
    implements IRecipeTransferHandler<T, R> {
    private final Class<T> clazz;

    protected AbstractPatternGridRecipeTransferHandler(final Class<T> clazz) {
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

    @Nullable
    public static IRecipeTransferError autocraftableHint(final ResourceRepository<GridResource> repository,
                                                         final IRecipeSlotsView recipeSlots) {
        final List<IRecipeSlotView> inputs = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);
        final boolean allAreAutocraftable = inputs.stream()
            .filter(slotView -> !slotView.isEmpty())
            .allMatch(slotView -> SlotUtil.getResources(slotView)
                .stream()
                .map(ResourceAmount::resource)
                .anyMatch(repository::isSticky));
        final List<IRecipeSlotView> autocraftableSlots = inputs.stream()
            .filter(slotView -> SlotUtil.getResources(slotView)
                .stream()
                .map(ResourceAmount::resource)
                .anyMatch(repository::isSticky))
            .toList();
        return autocraftableSlots.isEmpty()
            ? null
            : new PatternGridRecipeTransferError(autocraftableSlots, allAreAutocraftable);
    }
}
