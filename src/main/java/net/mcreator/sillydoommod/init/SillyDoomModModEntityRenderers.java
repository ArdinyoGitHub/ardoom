/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sillydoommod.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.mcreator.sillydoommod.client.renderer.*;

@EventBusSubscriber(Dist.CLIENT)
public class SillyDoomModModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(SillyDoomModModEntities.ETERNAL_PISTOL_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.TOXIC_SHOOTER_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.IMP.get(), ImpRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.SOLDIER.get(), SoldierRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.HELL_KNIGHT.get(), HellKnightRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.BARON_OF_HELL.get(), BaronOfHellRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.ZOMBIE.get(), ZombieRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.MECHA_ZOMBIE.get(), MechaZombieRenderer::new);
		event.registerEntityRenderer(SillyDoomModModEntities.MARAUDER.get(), MarauderRenderer::new);
	}
}