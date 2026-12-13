package mod.azure.doom.mixins;

import net.ardao.sillydoommod.ArgentTubes;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Predicate;

/**
 * silly_doom_mod (not MCDoom): crucibles are refilled only with Argent Tubes, so Mending never picks them -
 * the XP goes to other mending items or to the player instead.
 */
@Mixin(ExperienceOrb.class)
public abstract class CrucibleNoMendingMixin {
    @ModifyArg(method = "repairPlayerItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getRandomItemWith(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Predicate;)Ljava/util/Optional;"), index = 2)
    private Predicate<ItemStack> sillyDoom$skipCrucibles(Predicate<ItemStack> original) {
        return stack -> original.test(stack) && !ArgentTubes.isCrucible(stack);
    }
}
