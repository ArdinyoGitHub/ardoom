package mod.azure.doom.recipes;

import mod.azure.doom.client.gui.GunTableInventory;
import mod.azure.doom.registry.DoomRecipes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Gun table recipes on either side. Since 1.21.2 the client no longer receives every recipe, so the server sends this
 * type on datapack sync and the client keeps its own copy (filled from {@code RecipesReceivedEvent}).
 */
public final class GunTableRecipes {

    private static List<RecipeHolder<GunTableRecipe>> clientRecipes = List.of();

    private GunTableRecipes() {}

    /** All gun table recipes, sorted by id. */
    public static List<RecipeHolder<GunTableRecipe>> all(Level level) {
        List<RecipeHolder<GunTableRecipe>> recipes = level instanceof ServerLevel serverLevel
                ? new ArrayList<>(serverLevel.recipeAccess().recipeMap().byType(DoomRecipes.GUN_TABLE_TYPE.get()))
                : new ArrayList<>(clientRecipes);
        recipes.sort(Comparator.comparing(holder -> holder.id().identifier()));
        return recipes;
    }

    public static Optional<RecipeHolder<GunTableRecipe>> find(Level level, GunTableInventory.CustomRecipeInput input) {
        return all(level).stream().filter(holder -> holder.value().matches(input, level)).findFirst();
    }

    public static void sendToClients(OnDatapackSyncEvent event) {
        event.sendRecipes(DoomRecipes.GUN_TABLE_TYPE.get());
    }

    public static void setClientRecipes(Collection<RecipeHolder<GunTableRecipe>> recipes) {
        clientRecipes = List.copyOf(recipes);
    }
}
