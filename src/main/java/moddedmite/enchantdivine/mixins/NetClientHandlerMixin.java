package moddedmite.enchantdivine.mixins;

import moddedmite.enchantdivine.network.S2CSeed;
import net.minecraft.Minecraft;
import net.minecraft.NetClientHandler;
import net.minecraft.NetHandler;
import net.minecraft.Packet250CustomPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

@Mixin(NetClientHandler.class)
public abstract class NetClientHandlerMixin extends NetHandler {
    @Shadow
    private Minecraft mc;

    @Inject(method = "handleCustomPayload", at = @At("HEAD"))
    private void handleEnchantDivine(Packet250CustomPayload par1Packet250CustomPayload, CallbackInfo ci) {
        if (par1Packet250CustomPayload.channel.equals(S2CSeed.CHANNEL)) {
            DataInputStream var2 = new DataInputStream(new ByteArrayInputStream(par1Packet250CustomPayload.data));
            S2CSeed.apply(this.mc, var2);
        }
    }
}
