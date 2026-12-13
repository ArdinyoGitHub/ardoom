package mod.azure.doom.client.render.tile;

import mod.azure.doom.blocks.blockentities.BarrelEntity;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.jetbrains.annotations.NotNull;

/** The exploding barrel entity only lives for a tick; like in MCDoom it draws nothing but its shadow. */
public class BarrelRender extends EntityRenderer<BarrelEntity, EntityRenderState> {

    public BarrelRender(EntityRendererProvider.Context context) {
        super(context);
        shadowRadius = 0.5F;
    }

    @Override
    public @NotNull EntityRenderState createRenderState() {
        return new EntityRenderState();
    }
}
