package mod.azure.doom.mixins;

import net.ardao.sillydoommod.SentinelSmash;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Mace smash damage bonus + mace damage source for the Sentinel Hammers. */
@Mixin(Item.class)
public abstract class SentinelHammerItemMixin {
	@Inject(method = "getAttackDamageBonus", at = @At("RETURN"), cancellable = true)
	private void sillydoom$smashBonus(Entity victim, float damage, DamageSource source, CallbackInfoReturnable<Float> cir) {
		Item self = (Item) (Object) this;
		if (SentinelSmash.isHammer(self))
			cir.setReturnValue(cir.getReturnValue() + SentinelSmash.bonusDamage(self, source));
	}

	@Inject(method = "getItemDamageSource", at = @At("HEAD"), cancellable = true)
	private void sillydoom$smashSource(LivingEntity attacker, CallbackInfoReturnable<DamageSource> cir) {
		Item self = (Item) (Object) this;
		if (SentinelSmash.isHammer(self)) {
			DamageSource src = SentinelSmash.damageSource(attacker.getWeaponItem(), attacker);
			if (src != null)
				cir.setReturnValue(src);
		}
	}
}
