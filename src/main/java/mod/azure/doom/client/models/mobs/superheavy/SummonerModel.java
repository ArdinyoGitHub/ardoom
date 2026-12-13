package mod.azure.doom.client.models.mobs.superheavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tiersuperheavy.SummonerEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class SummonerModel extends GeoModel<SummonerEntity> {

    @Override
    public Identifier getModelResource(SummonerEntity object) {
        return MCDoom.modResource("geo/summoner.geo.json");
    }

    @Override
    public Identifier getTextureResource(SummonerEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "textures/entity/" + (object.getVariant() == 2 ? "summoner_red" : "summoner") + ".png");
    }

    @Override
    public Identifier getAnimationResource(SummonerEntity object) {
        return MCDoom.modResource("animations/summoner.animation.json");
    }

    @Override
    public RenderType getRenderType(SummonerEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }

}