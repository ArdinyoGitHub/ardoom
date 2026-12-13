package mod.azure.doom.client.render.projectiles.entity;

import mod.azure.doom.MCDoom;
import mod.azure.doom.client.render.projectiles.BoltRender;
import mod.azure.doom.entities.projectiles.entity.ChaingunMobEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class ChaingunMobRender extends BoltRender<ChaingunMobEntity> {

    public ChaingunMobRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, MCDoom.modResource("textures/entity/projectiles/argent_bolt.png"), true);
    }
}
