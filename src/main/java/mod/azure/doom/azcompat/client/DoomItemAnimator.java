package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzItemAnimator;
import mod.azure.doom.azcompat.GeoItem;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

/** Item animator for MCDoom's 2.x style controllers; items only use triggered animations. */
public class DoomItemAnimator<T extends Item & GeoItem> extends AzItemAnimator {

    private final GeoModel<T> model;
    private final PredicateDriver<T, ItemStack> driver = new PredicateDriver<>();

    public DoomItemAnimator(GeoModel<T> model) {
        this.model = model;
    }

    @SuppressWarnings("unchecked")
    private static <T> T item(ItemStack stack) {
        return (T) stack.getItem();
    }

    @Override
    public void registerControllers(AzAnimationControllerContainer<ItemStack> container) {
        driver.registerControllers(this, item(context().animatable()), container);
    }

    @Override
    public @NotNull Identifier getAnimationLocation(ItemStack stack) {
        return model.getAnimationResource(item(stack));
    }
}
