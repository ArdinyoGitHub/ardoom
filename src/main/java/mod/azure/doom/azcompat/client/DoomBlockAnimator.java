package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.animation.AzAnimatorConfig;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzBlockAnimator;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.azcompat.GeoBlockEntity;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;

/** Block entity animator for MCDoom's 2.x style controllers (see {@link PredicateDriver}). */
public class DoomBlockAnimator<T extends BlockEntity & GeoBlockEntity> extends AzBlockAnimator<T> {

    private final GeoModel<T> model;
    private final PredicateDriver<T, T> driver = new PredicateDriver<>();

    public DoomBlockAnimator(GeoModel<T> model) {
        super(AzAnimatorConfig.defaultConfig());
        this.model = model;
    }

    @Override
    public void registerControllers(AzAnimationControllerContainer<T> container) {
        driver.registerControllers(this, context().animatable(), container);
    }

    @Override
    public @NotNull Identifier getAnimationLocation(T animatable) {
        return model.getAnimationResource(animatable);
    }

    @Override
    public void animate(T animatable, float partialTicks, boolean updateTimer) {
        driver.run(animatable, getAnimationControllerContainer(), new AnimationState<>(animatable, partialTicks, false),
                command -> command.sendForBlockEntity(animatable));
        super.animate(animatable, partialTicks, updateTimer);
    }
}
