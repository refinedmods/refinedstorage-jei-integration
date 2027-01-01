package com.refinedmods.refinedstorage.jei.common;

import com.refinedmods.refinedstorage.quartzarsenal.common.Items;
import com.refinedmods.refinedstorage.quartzarsenal.common.wirelesscraftinggrid.WirelessCraftingGridContainerMenu;
import com.refinedmods.refinedstorage.quartzarsenal.common.wirelesspatterngrid.WirelessPatternGridContainerMenu;

import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;

public final class QuartzArsenalIntegration {
    private QuartzArsenalIntegration() {
    }

    public static boolean isWirelessCraftingGridLoaded() {
        return isClassLoaded(
            "com.refinedmods.refinedstorage.quartzarsenal.common.wirelesscraftinggrid"
                + ".WirelessCraftingGridContainerMenu"
        );
    }

    public static boolean isWirelessPatternGridLoaded() {
        return isClassLoaded(
            "com.refinedmods.refinedstorage.quartzarsenal.common.wirelesspatterngrid"
                + ".WirelessPatternGridContainerMenu"
        );
    }

    private static boolean isClassLoaded(final String className) {
        try {
            Class.forName(className);
            return true;
        } catch (final ClassNotFoundException e) {
            return false;
        }
    }

    public static void loadWirelessCraftingGrid(final IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(new CraftingGridRecipeTransferHandler<>(
            WirelessCraftingGridContainerMenu.class
        ), RecipeTypes.CRAFTING);
    }

    public static void loadWirelessCraftingGrid(final IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(RecipeTypes.CRAFTING, Items.INSTANCE.getWirelessCraftingGrid());
    }

    public static void loadWirelessPatternGrid(final IRecipeTransferRegistration registration) {
        RefinedStorageModPlugin.registerPatternGridRecipeTransferHandlers(
            registration,
            WirelessPatternGridContainerMenu.class
        );
    }
}
