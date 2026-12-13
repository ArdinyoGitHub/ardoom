package mod.azure.doom.azcompat;

public final class AzureLibUtil {

    private AzureLibUtil() {}

    public static AnimatableInstanceCache createInstanceCache(GeoAnimatable animatable) {
        return new AnimatableInstanceCache(animatable);
    }
}
