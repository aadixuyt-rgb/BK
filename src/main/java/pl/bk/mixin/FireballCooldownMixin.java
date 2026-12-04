package pl.bk.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.bk.UseCooldownState;

/** Applies the shared interval only during one continuous right-click hold. */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class FireballCooldownMixin {
    @Inject(method = "interactItem", at = @At("HEAD"), cancellable = true)
    private void bk$limitHeldItemUse(PlayerEntity player, Hand hand,
                                     CallbackInfoReturnable<ActionResult> cir) {
        ItemStack stack = player.getStackInHand(hand);
        if ((stack.isOf(Items.FIRE_CHARGE) || stack.isOf(Items.BEETROOT_SOUP))
                && UseCooldownState.shouldBlockUse(player, hand)) {
            cir.setReturnValue(ActionResult.FAIL);
        }
    }
}
