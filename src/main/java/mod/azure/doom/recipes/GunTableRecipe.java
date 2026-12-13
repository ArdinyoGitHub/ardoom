package mod.azure.doom.recipes;

import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeBookCategories;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.core.NonNullList;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import mod.azure.doom.client.gui.GunTableInventory;
import mod.azure.doom.registry.DoomRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public record GunTableRecipe(List<Pair<Ingredient, Integer>> ingredients, ItemStackTemplate result) implements Recipe<GunTableInventory.CustomRecipeInput>, Comparable<GunTableRecipe> {

    @Override
    public boolean matches(@NotNull GunTableInventory.CustomRecipeInput inv, @NotNull Level world) {
        for (int i = 0; i < this.ingredients.size(); i++) {
            var slotStack = inv.getItem(i);
            var pair = ingredients.get(i);
            var ingredient = pair.getFirst();
            var count = pair.getSecond();
            if (slotStack.getCount() < count || !(ingredient.test(slotStack)))
                return false;
        }
        return true;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull GunTableInventory.CustomRecipeInput craftingContainer) {
        return output();
    }

    /** The crafted stack; recipes keep an {@link ItemStackTemplate} since items have no components yet while datapacks load. */
    public ItemStack output() {
        return result.create();
    }

    /** Gun table ingredients have no crafting remainders. */
    public NonNullList<ItemStack> getRemainingItems(GunTableInventory.CustomRecipeInput input) {
        // silly_doom_mod: give back crafting remainders (Filled Argent Tube -> empty Argent Tube)
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        for (int i = 0; i < this.ingredients.size() && i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty())
                continue;
            var template = stack.getItem().getCraftingRemainder(stack);
            if (template != null)
                remaining.set(i, template.withCount(template.count() * countRequired(i)).create());
        }
        return remaining;
    }

    public Ingredient getIngredientForSlot(int index) {
        return ingredients.get(index).getFirst();
    }

    public int countRequired(int index) {
        return ingredients.get(index).getSecond();
    }

    public ItemStack getResultItem() {
        return output();
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public @NotNull String group() {
        return "";
    }

    @Override
    public @NotNull PlacementInfo placementInfo() {
        // the recipe manager drops recipes that report no placeable ingredients
        return PlacementInfo.create(ingredients.stream().map(Pair::getFirst).toList());
    }

    @Override
    public @NotNull RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }

    @Override
    public @NotNull RecipeType<GunTableRecipe> getType() {
        return DoomRecipes.GUN_TABLE_TYPE.get();
    }

    @Override
    public @NotNull RecipeSerializer<GunTableRecipe> getSerializer() {
        return DoomRecipes.GUN_TABLE_SERIAL.get();
    }

    @Override
    public int compareTo(@NotNull GunTableRecipe o) {
        var outputThis = result.item().value();
        var outputOther = o.result.item().value();
        return BuiltInRegistries.ITEM.getKey(outputThis).compareTo(BuiltInRegistries.ITEM.getKey(outputOther));
    }

    public static final class Serializer {

        private Serializer() {
        }

        public static final MapCodec<GunTableRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.list(
                        Codec.mapPair(Ingredient.CODEC.fieldOf("ingredient"),
                                Codec.INT.fieldOf("count")).codec()).fieldOf("ingredients").forGetter(i -> i.ingredients),
                ItemStackTemplate.CODEC.fieldOf("result").forGetter(GunTableRecipe::result)
        ).apply(inst, GunTableRecipe::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, GunTableRecipe> STREAM_CODEC = StreamCodec.of(
                Serializer::toNetwork, Serializer::fromNetwork);

        public static final RecipeSerializer<GunTableRecipe> INSTANCE = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

        private static final StreamCodec<RegistryFriendlyByteBuf, Pair<Ingredient, Integer>> PAIR_STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, Pair::getFirst,
                net.minecraft.network.codec.ByteBufCodecs.VAR_INT, Pair::getSecond,
                Pair::of);
        private static final StreamCodec<RegistryFriendlyByteBuf, List<Pair<Ingredient, Integer>>> INGREDIENTS_STREAM_CODEC =
                net.minecraft.network.codec.ByteBufCodecs.collection(java.util.ArrayList::new, PAIR_STREAM_CODEC);

        private static GunTableRecipe fromNetwork(RegistryFriendlyByteBuf buffer) {
            List<Pair<Ingredient, Integer>> list = INGREDIENTS_STREAM_CODEC.decode(buffer);
            ItemStackTemplate output = ItemStackTemplate.STREAM_CODEC.decode(buffer);
            return new GunTableRecipe(list, output);
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, GunTableRecipe recipe) {
            INGREDIENTS_STREAM_CODEC.encode(buffer, recipe.ingredients);
            ItemStackTemplate.STREAM_CODEC.encode(buffer, recipe.result);
        }
    }
}