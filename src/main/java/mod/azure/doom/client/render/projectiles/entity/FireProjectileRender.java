package mod.azure.doom.client.render.projectiles.entity;

import mod.azure.doom.MCDoom;
import mod.azure.doom.client.render.projectiles.BoltRender;
import mod.azure.doom.entities.projectiles.entity.FireProjectile;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class FireProjectileRender extends BoltRender<FireProjectile> {

    public FireProjectileRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, MCDoom.modResource("textures/entity/projectiles/argent_bolt.png"), true);
    }
}
