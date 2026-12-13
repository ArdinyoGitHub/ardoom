package mod.azure.doom.helper;

import net.minecraft.server.level.ServerLevel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.BFGEntity;
import mod.azure.doom.entities.projectiles.BulletEntity;
import mod.azure.doom.entities.projectiles.RocketEntity;
import mod.azure.doom.items.weapons.BaseSwordItem;
import mod.azure.doom.items.weapons.DoomBaseItem;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

public class CommonUtils {

    private CommonUtils() {
    }

    /**
     * Removes matching item from offhand first then checks inventory for item
     *
     * @param ammo         Item you want to be used as ammo
     * @param playerEntity Player whose inventory is being checked.
     */
    public static void removeAmmo(Item ammo, Player playerEntity) {
        if ((playerEntity.getItemInHand(
                playerEntity.getUsedItemHand()).getItem() instanceof DoomBaseItem || playerEntity.getItemInHand(
                playerEntity.getUsedItemHand()).getItem() instanceof BaseSwordItem) && !playerEntity.isCreative()) { // Creative mode reloading breaks things
            var offhand = playerEntity.getOffhandItem();
            if (offhand.is(ammo)) {
                offhand.shrink(1);
                return;
            }
            for (var stack : playerEntity.getInventory().getNonEquipmentItems()) {
                if (stack.is(ammo)) {
                    stack.shrink(1);
                    break;
                }
            }
        }
    }

    /**
     * Call wherever you are firing weapon to place the half tick light-block, making sure do so only on the server.
     *
     * @param entity         Usually the player or mob that is using the weapon
     * @param isInWaterBlock no longer used; the light is only ever placed in air
     */
    public static void spawnLightSource(Entity entity, boolean isInWaterBlock) {
        if (!(entity.level() instanceof ServerLevel serverLevel))
            return;
        var lightBlockPos = CommonUtils.findFreeSpace(serverLevel, entity.blockPosition());
        if (lightBlockPos != null)
            MuzzleLights.place(serverLevel, lightBlockPos);
    }

    private static BlockPos findFreeSpace(Level world, BlockPos blockPos) {
        if (blockPos == null) return null;

        var offsets = new int[2 * 2 + 1];
        offsets[0] = 0;
        for (var i = 2; i <= 2 * 2; i += 2) {
            offsets[i - 1] = i / 2;
            offsets[i] = -i / 2;
        }
        for (var x : offsets)
            for (var y : offsets)
                for (var z : offsets) {
                    var offsetPos = blockPos.offset(x, y, z);
                    var state = world.getBlockState(offsetPos);
                    if (state.isAir() || MuzzleLights.isMuzzleLight(world, offsetPos))
                        return offsetPos;
                }
        return null;
    }

    public static BulletEntity createBullet(Level worldIn, ItemStack stack, LivingEntity shooter, float damage) {
        return new BulletEntity(worldIn, shooter, damage){};
    }

    public static RocketEntity createRocket(Level worldIn, ItemStack stack, LivingEntity shooter) {
        return new RocketEntity(worldIn, shooter, MCDoom.config.rocket_damage){};
    }

    public static BFGEntity createBFG(Level worldIn, LivingEntity shooter) {
        return new BFGEntity(worldIn, shooter){};
    }

    public static boolean isUsable(ItemStack stack) {
        return stack.getDamageValue() < stack.getMaxDamage() - 1;
    }

    public static boolean nonCentered() {
        return MCDoom.config.enable_noncenter;
    }

    public static void setOnFire(Projectile projectile) {
        if (projectile.isOnFire())
            projectile.level().getEntitiesOfClass(LivingEntity.class, projectile.getBoundingBox().inflate(2)).forEach(
                    e -> {
                        if (e.isAlive() && !(e instanceof Player)) e.setRemainingFireTicks(90);
                    });
    }
}
