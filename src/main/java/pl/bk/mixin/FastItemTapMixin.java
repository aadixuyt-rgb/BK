package pl.bk.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Clears vanilla's held-use timer only for the two configured items.
 * The mod's own 1.5-second limit still controls continuous holding.
 */
@Mixin(MinecraftClient.class)
public abstract class FastItemTapMixin {
    @Shadow
    private int itemUseCooldown;

    @Inject(method = "doItemUse", at = @At("HEAD"))
    private void bk$allowFastSeparateTaps(CallbackInfo ci) {
        MinecraftClient client = (MinecraftClient) (Object) this;
        ClientPlayerEntity player = client.player;
        if (player == null) return;

        boolean hasTargetItem =
                player.getMainHandStack().isOf(Items.FIRE_CHARGE)
                || player.getOffHandStack().isOf(Items.FIRE_CHARGE)
                || player.getMainHandStack().isOf(Items.BEETROOT_SOUP)
                || player.getOffHandStack().isOf(Items.BEETROOT_SOUP);

        if (hasTargetItem) {
            itemUseCooldown = 0;
        }
    }
}
