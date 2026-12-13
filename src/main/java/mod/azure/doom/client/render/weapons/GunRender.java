package mod.azure.doom.client.render.weapons;

import com.mojang.blaze3d.vertex.PoseStack;
import mod.azure.doom.azcompat.client.GeoItemRenderer;
import mod.azure.doom.azcompat.GeoItem;
import mod.azure.azurelib.model.AzBone;
import mod.azure.doom.client.models.weapons.GunModel;
import mod.azure.doom.helper.PlayerProperties;
import mod.azure.doom.items.enums.GunTypeEnum;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.item.Item;

public class GunRender<T extends Item & GeoItem> extends GeoItemRenderer<T> {
    private final GunTypeEnum gunTypeEnum;

    public GunRender(GunTypeEnum gunTypeEnum) {
        super(new GunModel<>(gunTypeEnum));
        this.gunTypeEnum = gunTypeEnum;
    }

}
