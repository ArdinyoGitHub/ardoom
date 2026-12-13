package mod.azure.doom.mixins;

import net.ardao.sillydoommod.ArgentTubes;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * silly_doom_mod (not MCDoom): crucible durability is argent charge, so crucibles never break - damage is capped at
 * max-1 (= empty, refilled with a Filled Argent Tube). Covers every damage path (attacks, mining, axe stripping).
 */
@Mixin(ItemStack.class)
public abstract class CrucibleNoBreakMixin {
    @ModifyVariable(method = "applyDamage(ILnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private int sillyDoom$keepCrucible(int newDamage) {
        ItemStack self = (ItemStack) (Object) this;
        return ArgentTubes.isCrucible(self) ? Math.min(newDamage, self.getMaxDamage() - 1) : newDamage;
    }
}
