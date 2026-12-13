package mod.azure.doom.mixins;

import net.ardao.sillydoommod.SentinelSmash;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Mace smash knockback / sounds / fall reset for the Sentinel Hammers (runs before the item's own logic). */
@Mixin(ItemStack.class)
public abstract class SentinelHammerStackMixin {
	@Inject(method = "hurtEnemy", at = @At("HEAD"))
	private void sillydoom$smash(LivingEntity mob, LivingEntity attacker, CallbackInfoReturnable<Boolean> cir) {
		SentinelSmash.onHurtEnemy((ItemStack) (Object) this, mob, attacker);
	}

	@Inject(method = "postHurtEnemy", at = @At("HEAD"))
	private void sillydoom$smashReset(LivingEntity mob, LivingEntity attacker, CallbackInfo ci) {
		SentinelSmash.onPostHurtEnemy((ItemStack) (Object) this, attacker);
	}
}
