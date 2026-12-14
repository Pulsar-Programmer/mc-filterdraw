package net.nosam08.filterdraw.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.nosam08.filterdraw.FilterDrawClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin {
    @Inject(method = "handleContainerContent", at = @At("RETURN"))
    private void filterdraw$contents(ClientboundContainerSetContentPacket packet, CallbackInfo ci) {
        FilterDrawClient.onContents(packet.containerId());
    }
}
