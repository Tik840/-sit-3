package de.sitmod.mixin;

import de.sitmod.SitMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL"))
    private void sitmod$sit(Avatar avatar, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (SitMod.sitting && avatar == Minecraft.getInstance().player) {
            state.isPassenger = true;   // Sitzpose
            state.y -= 0.6;             // Modell auf den Boden setzen
        }
    }
}
