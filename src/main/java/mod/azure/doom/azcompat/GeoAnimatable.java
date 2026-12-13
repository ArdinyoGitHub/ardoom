package mod.azure.doom.azcompat;

public interface GeoAnimatable {

    void registerControllers(AnimatableManager.ControllerRegistrar controllers);

    AnimatableInstanceCache getAnimatableInstanceCache();
}
