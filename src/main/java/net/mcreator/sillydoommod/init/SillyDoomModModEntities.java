/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sillydoommod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.sillydoommod.entity.*;
import net.mcreator.sillydoommod.SillyDoomModMod;

@EventBusSubscriber
public class SillyDoomModModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, SillyDoomModMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<EternalPistolProjectileEntity>> ETERNAL_PISTOL_PROJECTILE = register("eternal_pistol_projectile",
			EntityType.Builder.<EternalPistolProjectileEntity>of(EternalPistolProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ToxicShooterProjectileEntity>> TOXIC_SHOOTER_PROJECTILE = register("toxic_shooter_projectile",
			EntityType.Builder.<ToxicShooterProjectileEntity>of(ToxicShooterProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ImpEntity>> IMP = register("imp", EntityType.Builder.<ImpEntity>of(ImpEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SoldierEntity>> SOLDIER = register("soldier",
			EntityType.Builder.<SoldierEntity>of(SoldierEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<HellKnightEntity>> HELL_KNIGHT = register("hell_knight",
			EntityType.Builder.<HellKnightEntity>of(HellKnightEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.8f, 2.6f));
	public static final DeferredHolder<EntityType<?>, EntityType<BaronOfHellEntity>> BARON_OF_HELL = register("baron_of_hell",
			EntityType.Builder.<BaronOfHellEntity>of(BaronOfHellEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(1f, 2.9f));
	public static final DeferredHolder<EntityType<?>, EntityType<ZombieEntity>> ZOMBIE = register("zombie",
			EntityType.Builder.<ZombieEntity>of(ZombieEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechaZombieEntity>> MECHA_ZOMBIE = register("mecha_zombie",
			EntityType.Builder.<MechaZombieEntity>of(MechaZombieEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MarauderEntity>> MARAUDER = register("marauder",
			EntityType.Builder.<MarauderEntity>of(MarauderEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(SillyDoomModMod.MODID, registryname))));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		ImpEntity.init(event);
		SoldierEntity.init(event);
		HellKnightEntity.init(event);
		BaronOfHellEntity.init(event);
		ZombieEntity.init(event);
		MechaZombieEntity.init(event);
		MarauderEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(IMP.get(), ImpEntity.createAttributes().build());
		event.put(SOLDIER.get(), SoldierEntity.createAttributes().build());
		event.put(HELL_KNIGHT.get(), HellKnightEntity.createAttributes().build());
		event.put(BARON_OF_HELL.get(), BaronOfHellEntity.createAttributes().build());
		event.put(ZOMBIE.get(), ZombieEntity.createAttributes().build());
		event.put(MECHA_ZOMBIE.get(), MechaZombieEntity.createAttributes().build());
		event.put(MARAUDER.get(), MarauderEntity.createAttributes().build());
	}
}