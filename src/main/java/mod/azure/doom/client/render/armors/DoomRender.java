package mod.azure.doom.client.render.armors;

import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.azurelib.model.AzBone;
import mod.azure.azurelib.render.armor.AzArmorRenderer;
import mod.azure.azurelib.render.armor.AzArmorRendererConfig;
import mod.azure.azurelib.render.armor.bone.AzDefaultArmorBoneProvider;
import mod.azure.doom.client.models.armor.DoomModel;
import mod.azure.doom.items.armor.DoomArmor;
import mod.azure.doom.items.enums.ArmorTypeEnum;

public class DoomRender extends AzArmorRenderer {

    public DoomRender(ArmorTypeEnum armorTypeEnum) {
        this(new DoomModel<>(armorTypeEnum));
    }

    private DoomRender(DoomModel<DoomArmor> model) {
        super(AzArmorRendererConfig.builder(
                        (entity, stack) -> model.getModelResource((DoomArmor) stack.getItem()),
                        (entity, stack) -> model.getTextureResource((DoomArmor) stack.getItem()))
                .setBoneProvider(new MirroredLegsBoneProvider())
                .build());
    }

    /** MCDoom's armor models name their leg bones from the viewer's side, so left and right are swapped. */
    private static final class MirroredLegsBoneProvider extends AzDefaultArmorBoneProvider {

        @Override
        public AzBone getLeftBootBone(AzBakedModel model) {
            return model.getBoneOrNull("armorRightBoot");
        }

        @Override
        public AzBone getLeftLegBone(AzBakedModel model) {
            return model.getBoneOrNull("armorRightLeg");
        }

        @Override
        public AzBone getRightBootBone(AzBakedModel model) {
            return model.getBoneOrNull("armorLeftBoot");
        }

        @Override
        public AzBone getRightLegBone(AzBakedModel model) {
            return model.getBoneOrNull("armorLeftLeg");
        }
    }
}
