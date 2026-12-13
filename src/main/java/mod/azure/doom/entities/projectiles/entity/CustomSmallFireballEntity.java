package mod.azure.doom.entities.projectiles.entity;

import mod.azure.doom.entities.DemonEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class CustomSmallFireballEntity extends SmallFireball {

    private final float directHitDamage;

    public CustomSmallFireballEntity(Level worldIn, LivingEntity shooter, Vec3 movement, float directHitDamage) {
        super(worldIn, shooter, movement);
        this.directHitDamage = directHitDamage;
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        if (!level().isClientSide()) {
            final var entity = entityHitResult.getEntity();
            final var entity2 = getOwner();
            if (entity instanceof LivingEntity livingEntity && (!(entity instanceof DemonEntity))) {
                livingEntity.hurtOrSimulate(damageSources().mobProjectile(this, livingEntity), directHitDamage);
            }
            if (entity2 instanceof LivingEntity) {
                remove(RemovalReason.DISCARDED);
            }
        }
    }

}
