package pl.bk.mixin;

import net.minecraft.client.MinecraftClient;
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

/**
 * Limits repeated use of Fire Charge and Beetroot Soup only while right-click
 * is continuously held. Releasing the button resets the interval.
 */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class FireballCooldownMixin {
    private static long bk$lastAllowedUseNanos = 0L;
    private static final long BK_HOLD_INTERVAL_NANOS = 1_500_000_000L;

    public static void bk$observeClientTick(MinecraftClient client) {
        if (client == null || !client.options.useKey.isPressed()) {
            bk$resetHoldInterval();
        }
    }

    public static void bk$resetHoldInterval() {
        bk$lastAllowedUseNanos = 0L;
    }

    @Inject(method = "interactItem", at = @At("HEAD"), cancellable = true)
    private void bk$limitHeldItemUse(PlayerEntity player, Hand hand,
                                     CallbackInfoReturnable<ActionResult> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (player != client.player) return;

        ItemStack stack = player.getStackInHand(hand);
        if (!stack.isOf(Items.FIRE_CHARGE) && !stack.isOf(Items.BEETROOT_SOUP)) return;

        if (!client.options.useKey.isPressed()) {
            bk$lastAllowedUseNanos = 0L;
            return;
        }

        long now = System.nanoTime();
        if (bk$lastAllowedUseNanos != 0L
                && now - bk$lastAllowedUseNanos < BK_HOLD_INTERVAL_NANOS) {
            cir.setReturnValue(ActionResult.FAIL);
            return;
        }

        bk$lastAllowedUseNanos = now;
    }
}
