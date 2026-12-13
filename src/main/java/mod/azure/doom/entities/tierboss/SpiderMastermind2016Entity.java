package mod.azure.doom.entities.tierboss;

import net.minecraft.server.level.ServerLevel;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.PlayState;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import java.util.List;
import net.tslat.smartbrainlib.api.core.behaviour.custom.path.SetWalkTargetToAttackTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.InvalidateAttackTarget;
import mod.azure.doom.entities.DemonEntity;
import mod.azure.doom.entities.DoomAnimationsDefault;
import mod.azure.doom.entities.task.DemonProjectileAttack;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class SpiderMastermind2016Entity extends SpiderMastermindEntity {

    public SpiderMastermind2016Entity(EntityType<? extends DemonEntity> entityType, Level worldIn) {
        super((EntityType<SpiderMastermindEntity>) entityType, worldIn);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        var isDead = this.dead || this.getHealth() < 0.01 || this.isDeadOrDying();
        controllers.add(new AnimationController<>(this, "livingController", 0, event -> {
            if (event.isMoving() && !isDead && !this.isSwinging())
                return event.setAndContinue(DoomAnimationsDefault.WALKING);
            return event.setAndContinue(isDead ? DoomAnimationsDefault.DEATH : DoomAnimationsDefault.IDLE);
        }).triggerableAnim("death", DoomAnimationsDefault.DEATH).setSoundKeyframeHandler(event -> {
            if (event.getKeyframeData().getSound().matches("walk") && (level().isClientSide()))
                level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                        DoomSounds.SPIDERDEMON_AMBIENT.get(), SoundSource.HOSTILE,
                        0.25F, 1.0F, false);
        })).add(new AnimationController<>(this, "attackController", 0, event -> PlayState.STOP).setSoundKeyframeHandler(
                event -> {
                    if (event.getKeyframeData().getSound().matches("attack") && (level().isClientSide()))
                        level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                                DoomSounds.PLASMA_FIRING.get(), SoundSource.HOSTILE,
                                0.25F, 1.0F, false);
                }).triggerableAnim("ranged", DoomAnimationsDefault.ATTACKING));
    }

    @Override
    public List<? extends BehaviorControl<?>> getFightingBehaviours(SpiderMastermindEntity brainOwner) {
        return List.of(new InvalidateAttackTarget<>().invalidateIf(
                        (target, entity) -> !target.isAlive() || !entity.hasLineOfSight(target)),
                new SetWalkTargetToAttackTarget<>().speedModifier((owner, target) -> 1.05F),
                new DemonProjectileAttack<>(7).attackInterval(mob -> 40));
    }

    @Override
    public double getEyeY() {
        return 2.5;
    }
}
