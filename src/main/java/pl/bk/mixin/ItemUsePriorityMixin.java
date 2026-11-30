package pl.bk.mixin;

import net.minecraft.block.AbstractBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Gives stew and fire charges priority on right-click.
 * Returning PASS skips the block's own menu/action but lets Minecraft continue
 * to the held item's normal use path.
 */
@Mixin(AbstractBlock.AbstractBlockState.class)
public abstract class ItemUsePriorityMixin {
    public static boolean bk$hasPriorityItem(PlayerEntity player, Hand hand) {
        if (player == null || player != MinecraftClient.getInstance().player) return false;

        ItemStack stack = player.getStackInHand(hand);
        return stack.isOf(Items.FIRE_CHARGE)
                || stack.isOf(Items.MUSHROOM_STEW)
                || stack.isOf(Items.SUSPICIOUS_STEW)
                || stack.isOf(Items.RABBIT_STEW)
                || stack.isOf(Items.BEETROOT_SOUP);
    }

    @Inject(method = "onUse", at = @At("HEAD"), cancellable = true)
    private void bk$skipBlockUse(World world, PlayerEntity player, Hand hand,
                                 BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
        if (bk$hasPriorityItem(player, hand)) {
            cir.setReturnValue(ActionResult.PASS);
        }
    }
}
