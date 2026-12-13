package mod.azure.doom.client.render.mobs.heavy;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.doom.client.models.mobs.heavy.SpectreModel;
import mod.azure.doom.client.render.mobs.DoomMobRender;
import mod.azure.doom.entities.tierheavy.SpectreEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class SpectreRender extends DoomMobRender<SpectreEntity> {

    public SpectreRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new SpectreModel());
    }

}