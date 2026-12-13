package mod.azure.doom.client.render.projectiles;

import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.BulletEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class BulletsRender extends BoltRender<BulletEntity> {

    public BulletsRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, MCDoom.modResource("textures/entity/projectiles/argent_bolt.png"), false);
    }
}
