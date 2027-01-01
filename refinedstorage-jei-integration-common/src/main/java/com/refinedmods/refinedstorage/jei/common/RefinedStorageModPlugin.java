package com.refinedmods.refinedstorage.jei.common;

import com.refinedmods.refinedstorage.common.autocrafting.patterngrid.AbstractPatternGridContainerMenu;
import com.refinedmods.refinedstorage.common.autocrafting.patterngrid.PatternGridContainerMenu;
import com.refinedmods.refinedstorage.common.content.Blocks;
import com.refinedmods.refinedstorage.common.content.Items;
import com.refinedmods.refinedstorage.common.grid.CraftingGridContainerMenu;
import com.refinedmods.refinedstorage.common.grid.screen.AbstractGridScreen;
import com.refinedmods.refinedstorage.common.support.AbstractBaseScreen;

import java.util.function.Supplier;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.Nullable;

import static com.refinedmods.refinedstorage.jei.common.Common.MOD_ID;

@JeiPlugin
public class RefinedStorageModPlugin implements IModPlugin {
    private static final Identifier ID = Identifier.fromNamespaceAndPath(MOD_ID, "plugin");
    @Nullable
    private static IJeiRuntime runtime;

    @Override
    public Identifier getPluginUid() {
        return ID;
    }

    @Override
    public void registerIngredientAliases(final IIngredientAliasRegistration registration) {
        registration.addAliases(VanillaTypes.ITEM_STACK, Items.INSTANCE.getDiskInterfaces()
            .stream()
            .map(Supplier::get)
            .map(Item::getDefaultInstance)
            .toList(), "alias.%s.refinedstorage1_disk_manipulator".formatted(MOD_ID));
    }

    @Override
    public void registerRecipeCatalysts(final IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(RecipeTypes.CRAFTING, Blocks.INSTANCE.getCraftingGrid().getDefault());
        if (QuartzArsenalIntegration.isWirelessCraftingGridLoaded()) {
            QuartzArsenalIntegration.loadWirelessCraftingGrid(registration);
        }
    }

    @Override
    public void registerRecipeTransferHandlers(final IRecipeTransferRegistration registration) {
        if (EmiIntegration.isLoaded()) {
            return;
        }
        registration.addRecipeTransferHandler(new CraftingGridRecipeTransferHandler<>(
            CraftingGridContainerMenu.class
        ), RecipeTypes.CRAFTING);
        if (QuartzArsenalIntegration.isWirelessCraftingGridLoaded()) {
            QuartzArsenalIntegration.loadWirelessCraftingGrid(registration);
        }
        registerPatternGridRecipeTransferHandlers(registration, PatternGridContainerMenu.class);
        if (QuartzArsenalIntegration.isWirelessPatternGridLoaded()) {
            QuartzArsenalIntegration.loadWirelessPatternGrid(registration);
        }
    }

    static <T extends AbstractPatternGridContainerMenu> void registerPatternGridRecipeTransferHandlers(
        final IRecipeTransferRegistration registration,
        final Class<T> clazz
    ) {
        registration.addRecipeTransferHandler(
            new PatternGridCraftingRecipeTransferHandler<>(clazz),
            RecipeTypes.CRAFTING
        );
        registration.addRecipeTransferHandler(
            new PatternGridStonecutterRecipeTransferHandler<>(clazz),
            RecipeTypes.STONECUTTING
        );
        registration.addRecipeTransferHandler(
            new PatternGridSmithingTableRecipeTransferHandler<>(clazz),
            RecipeTypes.SMITHING
        );
        registration.addUniversalRecipeTransferHandler(new PatternGridProcessingRecipeTransferHandler<>(clazz));
    }

    @Override
    public void onRuntimeAvailable(final IJeiRuntime newRuntime) {
        RefinedStorageModPlugin.runtime = newRuntime;
    }

    @Override
    public void onRuntimeUnavailable() {
        RefinedStorageModPlugin.runtime = null;
    }

    @Override
    public void registerGuiHandlers(final IGuiHandlerRegistration registration) {
        if (EmiIntegration.isLoaded()) {
            return;
        }
        registration.addGenericGuiContainerHandler(
            AbstractBaseScreen.class,
            new ResourceGuiContainerHandler(registration.getJeiHelpers().getIngredientManager())
        );
        registration.addGenericGuiContainerHandler(
            AbstractGridScreen.class,
            new GridGuiContainerHandler(registration.getJeiHelpers().getIngredientManager())
        );
        registration.addGenericGuiContainerHandler(
            AbstractBaseScreen.class,
            new ExclusionZonesGuiContainerHandler()
        );
        registration.addGhostIngredientHandler(AbstractBaseScreen.class, new ResourceGhostIngredientHandler());
        registration.addGhostIngredientHandler(AbstractBaseScreen.class, new FilterGhostIngredientHandler());
    }

    @Nullable
    public static IJeiRuntime getRuntime() {
        return runtime;
    }
}
