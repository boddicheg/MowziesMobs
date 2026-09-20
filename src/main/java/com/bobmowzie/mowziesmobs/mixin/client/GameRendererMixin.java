package com.bobmowzie.mowziesmobs.mixin.client;

import com.bobmowzie.mowziesmobs.client.ClientEventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void mowziesmobs$onRenderFrameStart(CallbackInfo ci) {
        ClientEventHandler.onRenderFrameStart();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void mowziesmobs$onRenderFrameEnd(CallbackInfo ci) {
        // 26.3 splits the frame into update/extract/render; the delta tracker now lives on the Minecraft instance.
        ClientEventHandler.onRenderFrameEnd(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false));
    }
}
