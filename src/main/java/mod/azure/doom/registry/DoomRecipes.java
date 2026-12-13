package mod.azure.doom.registry;

import mod.azure.doom.NeoForgeMCDoomMod;
import net.minecraft.world.item.crafting.RecipeType;
import mod.azure.doom.recipes.GunTableRecipe;
import mod.azure.doom.MCDoom;
import mod.azure.doom.recipes.GunTableRecipe.Serializer;
import mod.azure.doom.registry.interfaces.CommonRecipeRegistryInterface;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.function.Supplier;

public class DoomRecipes {
    public static final Supplier<RecipeSerializer<GunTableRecipe>> GUN_TABLE_SERIAL = CommonRecipeRegistryInterface.registerRecipe(
            MCDoom.MOD_ID, "gun_table", () -> Serializer.INSTANCE);
    // 26.1 needs recipe types in the registry so recipe maps (and their client sync) can find them
    public static final Supplier<RecipeType<GunTableRecipe>> GUN_TABLE_TYPE = NeoForgeMCDoomMod.RECIPE_TYPES.register(
            "gun_table", () -> RecipeType.simple(MCDoom.modResource("gun_table")));

    public static void init() {
    }
}
