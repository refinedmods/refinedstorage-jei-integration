package com.refinedmods.refinedstorage.jei.common;

/**
 * When EMI is installed alongside JEI, EMI is the recipe viewer the player interacts with, and JEI only runs
 * underneath it for legacy plugin support. In that case the Refined Storage EMI integration is responsible for
 * ingredient conversion, grid synchronization and screen handlers, and this addon must step aside.
 */
final class EmiIntegration {
    private static final boolean LOADED = detect();

    private EmiIntegration() {
    }

    static boolean isLoaded() {
        return LOADED;
    }

    private static boolean detect() {
        try {
            Class.forName("dev.emi.emi.api.EmiApi", false, EmiIntegration.class.getClassLoader());
            return true;
        } catch (final ClassNotFoundException e) {
            return false;
        }
    }
}
