package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.EntityModelData;
import mod.azure.doom.azcompat.GeoAnimatable;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;


/**
 * Entity animator for MCDoom's AzureLib 2.x style controllers (see {@link PredicateDriver}), plus the 2.x
 * {@code GeoModel#setCustomAnimations} hook with entity model data.
 */
public class DoomAnimator<T extends Entity & GeoAnimatable> extends AzEntityAnimator<T> {

    private final GeoModel<T> model;
    private final float motionThreshold;
    private final PredicateDriver<T, T> driver = new PredicateDriver<>();

    public DoomAnimator(GeoModel<T> model, float motionThreshold) {
        this.model = model;
        this.motionThreshold = motionThreshold;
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
        var state = new AnimationState<>(animatable, partialTicks, isMoving(animatable, partialTicks));
        driver.run(animatable, getAnimationControllerContainer(), state, command -> command.sendForEntity(animatable));
        super.animate(animatable, partialTicks, updateTimer);
    }

    private boolean isMoving(T animatable, float partialTicks) {
        if (animatable instanceof LivingEntity living) {
            var limbSwingAmount = living.isAlive() ? living.walkAnimation.speed(partialTicks) : 0;
            return Math.abs(limbSwingAmount) > motionThreshold;
        }
        var velocity = animatable.getDeltaMovement();
        return Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z) > motionThreshold;
    }

    @Override
    public void setCustomAnimations(T animatable, float partialTicks) {
        super.setCustomAnimations(animatable, partialTicks);
        var state = new AnimationState<>(animatable, partialTicks, isMoving(animatable, partialTicks));
        state.setData(DataTickets.ENTITY_MODEL_DATA, modelData(animatable, partialTicks));
        model.getAnimationProcessor().setModel(context().boneCache().getBakedModel());
        try {
            model.setCustomAnimations(animatable, animatable.getId(), state);
        } finally {
            model.getAnimationProcessor().setModel(null);
        }
    }

    private static EntityModelData modelData(Entity entity, float partialTicks) {
        var headPitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
        if (!(entity instanceof LivingEntity living))
            return new EntityModelData(false, false, 0, headPitch);
        var bodyYaw = Mth.rotLerp(partialTicks, living.yBodyRotO, living.yBodyRot);
        var headYaw = Mth.rotLerp(partialTicks, living.yHeadRotO, living.yHeadRot);
        return new EntityModelData(entity.isPassenger(), living.isBaby(), Mth.wrapDegrees(headYaw - bodyYaw), headPitch);
    }
}
