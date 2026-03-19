package moddedmite.enchantdivine.mixins;

import moddedmite.enchantdivine.event.Hooks;
import moddedmite.enchantdivine.network.S2CSeed;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Random;

@Mixin(ContainerEnchantment.class)
public abstract class ContainerEnchantmentMixin extends Container {
    @Shadow
    private Random rand;
    @Unique
    private final Random randomForSeeds = new Random();
    @Shadow
    public IInventory tableInventory;

    public ContainerEnchantmentMixin(EntityPlayer player) {
        super(player);
    }

    @Inject(method = "onCraftMatrixChanged", at = @At(value = "INVOKE", target = "Lnet/minecraft/ContainerEnchantment;detectAndSendChanges()V"))
    private void inject(IInventory par1IInventory, CallbackInfo ci) {
        if (this.world.isRemote) return;
        ItemStack itemStack = this.tableInventory.getStackInSlot(0);
        if (Hooks.skipDivine(itemStack)) return;
        long seed = this.randomForSeeds.nextLong();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(baos);
        try {
            dos.writeLong(seed);
            this.player.sendPacket(new Packet250CustomPayload(S2CSeed.CHANNEL, baos.toByteArray()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.rand.setSeed(seed);
    }
}
