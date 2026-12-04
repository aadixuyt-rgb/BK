package pl.bk.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Resets the hold interval on the exact release event, including quick clicks. */
@Mixin(KeyBinding.class)
public abstract class UseKeyReleaseMixin {
    @Inject(method = "setPressed", at = @At("HEAD"))
    private void bk$resetOnUseKeyRelease(boolean pressed, CallbackInfo ci) {
        if (pressed) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if ((Object) this == client.options.useKey) {
            FireballCooldownMixin.bk$resetHoldInterval();
        }
    }
}
