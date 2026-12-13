package net.ardao.sillydoommod;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

/**
 * Vanilla Mace "smash attack" for both Sentinel Hammers
 * (MCDoom silly_doom_mod:sentinelhammer and MCreator silly_doom_mod:sentiel_hammer).
 * Mirrors net.minecraft.world.item.MaceItem; hooked in via SentinelHammerItemMixin / SentinelHammerStackMixin.
 * An empty (uncharged) hammer cannot smash.
 */
public final class SentinelSmash {
	private SentinelSmash() {
	}

	public static boolean isHammer(Item item) {
		var id = BuiltInRegistries.ITEM.getKey(item);
		return "silly_doom_mod".equals(id.getNamespace())
				&& ("sentinelhammer".equals(id.getPath()) || "sentiel_hammer".equals(id.getPath()));
	}

	private static boolean canSmash(ItemStack stack, LivingEntity attacker) {
		return isHammer(stack.getItem()) && !ArgentTubes.isEmptyCrucible(stack)
				&& attacker.fallDistance > 1.5 && !attacker.isFallFlying();
	}

	/** Extra damage from falling, same curve as the Mace. */
	public static float bonusDamage(Item item, DamageSource source) {
		if (!(source.getDirectEntity() instanceof LivingEntity attacker))
			return 0.0F;
		ItemStack stack = attacker.getWeaponItem();
		if (stack.getItem() != item || !canSmash(stack, attacker))
			return 0.0F;
		double fall = attacker.fallDistance;
		if (fall <= 3.0)
			return (float) (4.0 * fall);
		if (fall <= 8.0)
			return (float) (12.0 + 2.0 * (fall - 3.0));
		return (float) (22.0 + fall - 8.0);
	}

	public static DamageSource damageSource(ItemStack stack, LivingEntity attacker) {
		return canSmash(stack, attacker) ? attacker.damageSources().mace(attacker) : null;
	}

	/** Called before the item's own hurtEnemy. */
	public static void onHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		if (!canSmash(stack, attacker) || !(attacker.level() instanceof ServerLevel level))
			return;
		attacker.setDeltaMovement(attacker.getDeltaMovement().with(Direction.Axis.Y, 0.01F));
		Vec3 impact = attacker.isIgnoringFallDamageFromCurrentImpulse() && attacker.currentImpulseImpactPos.y <= attacker.position().y
				? attacker.currentImpulseImpactPos
				: attacker.position();
		attacker.setIgnoreFallDamageFromCurrentImpulse(true, impact);
		if (attacker instanceof ServerPlayer player)
			player.connection.send(new ClientboundSetEntityMotionPacket(player));

		if (target.onGround()) {
			if (attacker instanceof ServerPlayer player)
				player.setSpawnExtraParticlesOnFall(true);
			SoundEvent sound = attacker.fallDistance > 5.0 ? SoundEvents.MACE_SMASH_GROUND_HEAVY : SoundEvents.MACE_SMASH_GROUND;
			level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), sound, attacker.getSoundSource(), 1.0F, 1.0F);
		} else {
			level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), SoundEvents.MACE_SMASH_AIR, attacker.getSoundSource(), 1.0F, 1.0F);
		}
		knockback(level, attacker, target);
	}

	/** Called before the item's own postHurtEnemy. */
	public static void onPostHurtEnemy(ItemStack stack, LivingEntity attacker) {
		if (canSmash(stack, attacker))
			attacker.resetFallDistance();
	}

	private static void knockback(ServerLevel level, LivingEntity attacker, LivingEntity target) {
		level.levelEvent(2013, target.getOnPos(), 750);
		double heavy = attacker.fallDistance > 5.0 ? 2.0 : 1.0;
		for (LivingEntity nearby : level.getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(3.5))) {
			if (nearby.isSpectator() || nearby == attacker || nearby == target || attacker.isAlliedTo(nearby))
				continue;
			if (nearby instanceof TamableAnimal animal && animal.isTame() && animal.isOwnedBy(attacker))
				continue;
			if (nearby instanceof ArmorStand stand && stand.isMarker())
				continue;
			if (nearby instanceof Player p && p.isCreative() && p.getAbilities().flying)
				continue;
			if (target.distanceToSqr(nearby) > 3.5 * 3.5)
				continue;
			Vec3 dir = nearby.position().subtract(target.position());
			double power = (3.5 - dir.length()) * 0.7F * heavy * (1.0 - nearby.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
			if (power > 0.0) {
				Vec3 v = dir.normalize().scale(power);
				nearby.push(v.x, 0.7F, v.z);
				if (nearby instanceof ServerPlayer other)
					other.connection.send(new ClientboundSetEntityMotionPacket(other));
			}
		}
	}
}
