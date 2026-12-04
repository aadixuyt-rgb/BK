package pl.bk.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.bk.UseCooldownState;

/** Resets the held-use interval immediately when right-click is released. */
@Mixin(KeyBinding.class)
public abstract class UseKeyReleaseMixin {
    @Inject(method = "setPressed", at = @At("HEAD"))
    private void bk$resetOnUseKeyRelease(boolean pressed, CallbackInfo ci) {
        if (pressed) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if ((Object) this == client.options.useKey) {
            UseCooldownState.reset();
        }
    }
}
