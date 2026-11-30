package pl.bk.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * For event items, treat right-click as an air-use: skip block/entity
 * interaction so Minecraft can continue to interactItem and send the
 * normal PlayerInteractItem packet to the server.
 */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class EntityInteractionPriorityMixin {
    @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
    private void bk$useItemAsAirOnBlock(PlayerEntity player, Hand hand,
                                        BlockHitResult hit,
                                        CallbackInfoReturnable<ActionResult> cir) {
        if (ItemUsePriorityMixin.bk$hasPriorityItem(player, hand)) {
            cir.setReturnValue(ActionResult.PASS);
        }
    }

    @Inject(method = "interactEntity", at = @At("HEAD"), cancellable = true)
    private void bk$skipEntityUse(PlayerEntity player, Entity entity, Hand hand,
                                  CallbackInfoReturnable<ActionResult> cir) {
        if (ItemUsePriorityMixin.bk$hasPriorityItem(player, hand)) {
            cir.setReturnValue(ActionResult.PASS);
        }
    }

    @Inject(method = "interactEntityAtLocation", at = @At("HEAD"), cancellable = true)
    private void bk$skipEntityUseAtLocation(PlayerEntity player, Entity entity,
                                             EntityHitResult hitResult, Hand hand,
                                             CallbackInfoReturnable<ActionResult> cir) {
        if (ItemUsePriorityMixin.bk$hasPriorityItem(player, hand)) {
            cir.setReturnValue(ActionResult.PASS);
        }
    }
}
