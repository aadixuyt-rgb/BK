package pl.bk;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

/**
 * Applies a 1.5-second interval only while right-click stays continuously
 * pressed. A release or a separate quick click starts a fresh use sequence.
 */
public final class UseCooldownState {
    private static final long HOLD_INTERVAL_NANOS = 1_500_000_000L;
    private static long lastAllowedUseNanos;

    private UseCooldownState() {
    }

    public static boolean shouldBlockUse(PlayerEntity player, Hand hand) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (player != client.player) return false;

        ItemStack stack = player.getStackInHand(hand);
        if (!stack.isOf(Items.FIRE_CHARGE) && !stack.isOf(Items.BEETROOT_SOUP)) {
            return false;
        }

        // A queued click that is processed after mouse-up is always a new tap.
        if (!client.options.useKey.isPressed()) {
            reset();
            return false;
        }

        long now = System.nanoTime();
        if (lastAllowedUseNanos != 0L
                && now - lastAllowedUseNanos < HOLD_INTERVAL_NANOS) {
            return true;
        }

        lastAllowedUseNanos = now;
        return false;
    }

    /** Fallback in case the game loses a release event when focus changes. */
    public static void observeRightClick(MinecraftClient client) {
        if (client == null || !client.options.useKey.isPressed()) {
            reset();
        }
    }

    /** Invoked from the use-key release callback. */
    public static void reset() {
        lastAllowedUseNanos = 0L;
    }
}
