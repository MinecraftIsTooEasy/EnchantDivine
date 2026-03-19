package moddedmite.enchantdivine.mixins;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import moddedmite.enchantdivine.feat.EnchantPrediction;
import moddedmite.enchantdivine.event.Hooks;
import moddedmite.enchantdivine.api.IGuiEnchantment;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.ArrayList;
import java.util.List;

@Mixin(GuiEnchantment.class)
public abstract class GuiEnchantmentMixin extends GuiContainer implements IGuiEnchantment {
    @Shadow
    ItemStack theItemStack;

    @Shadow
    private ContainerEnchantment containerEnchantment;

    @Unique
    private List<String> info = new ArrayList<>();

    public GuiEnchantmentMixin(Container par1Container) {
        super(par1Container);
    }

    @Override
    public void medMod$setEnchantSeed(long seed) {
        ItemStack itemStack = this.theItemStack;
        if (Hooks.skipDivine(itemStack)) return;
        this.info = EnchantPrediction.predict(seed, itemStack, this.containerEnchantment.enchantLevels);
    }

    @WrapWithCondition(method = "drawGuiContainerBackgroundLayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/FontRenderer;drawSplitString(Ljava/lang/String;IIII)V", ordinal = 1))
    private boolean doNotDrawGalaxy(FontRenderer instance, String par1Str, int par2, int par3, int par4, int par5) {
        return false;
    }

    @Inject(method = "drawGuiContainerBackgroundLayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/FontRenderer;drawStringWithShadow(Ljava/lang/String;III)I", ordinal = 1, shift = At.Shift.AFTER), locals = LocalCapture.CAPTURE_FAILSOFT)
    private void drawInfo(float par1, int par2, int par3, CallbackInfo ci, int var4, int var5, ScaledResolution var6, float var7, float var8, float var9, float var10, float var11, List tooltips, int var12, String var13, int var14, int experience_cost, String var15, FontRenderer var16, int var17, int var18, int var19) {
        if (this.info.size() <= var12) {
            return;
        }
        var16.drawStringWithShadow(this.info.get(var12), var4 + 62, var5 + 16 + 19 * var12, EnumChatFormatting.AQUA.rgb);
//        var16.drawStringWithShadow(this.info.get(var12), var4 + 62 + 104 + 15, var5 + 16 + 19 * var12 + 4, EnumChatFormatting.AQUA.rgb);
    }
}
