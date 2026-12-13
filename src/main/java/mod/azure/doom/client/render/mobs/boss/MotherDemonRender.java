package mod.azure.doom.client.render.mobs.boss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.doom.client.models.mobs.boss.MotherDemonModel;
import mod.azure.doom.client.render.mobs.DoomMobRender;
import mod.azure.doom.entities.tierboss.MotherDemonEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class MotherDemonRender extends DoomMobRender<MotherDemonEntity> {

    public MotherDemonRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new MotherDemonModel());
    }

    @Override
    public void preRender(PoseStack poseStack, MotherDemonEntity animatable, AzBakedModel model, float partialTick) {
        super.preRender(poseStack, animatable, model, partialTick);
        if (animatable.getEntityData().get(MotherDemonEntity.DEATH_STATE) == 1) {
            model.getBone("Toob").get().setHidden(true);
            model.getBone("heart").get().setHidden(true);
        }
        if (animatable.getEntityData().get(MotherDemonEntity.DEATH_STATE) == 0) {
            model.getBone("Toob").get().setHidden(false);
            model.getBone("heart").get().setHidden(false);
        }
    }
}