package mod.azure.doom.mixins;

import mod.azure.doom.helper.PlayerProperties;
import mod.azure.doom.registry.DoomAttachments;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Player.class)
public abstract class PlayerEntityMixin extends LivingEntity implements PlayerProperties {

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, Level world) {
        super(entityType, world);
    }

    @Override
    public boolean hasMeatHook() {
        return getData(DoomAttachments.HAS_MEATHOOK);
    }

    @Override
    public void setHasMeatHook(boolean hasHook) {
        setData(DoomAttachments.HAS_MEATHOOK, hasHook);
    }
}
