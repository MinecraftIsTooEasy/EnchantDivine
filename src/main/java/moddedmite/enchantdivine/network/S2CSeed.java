package moddedmite.enchantdivine.network;

import moddedmite.enchantdivine.api.IGuiEnchantment;
import net.minecraft.GuiEnchantment;
import net.minecraft.GuiScreen;
import net.minecraft.Minecraft;

import java.io.DataInputStream;
import java.io.IOException;

public class S2CSeed {
    public static final String CHANNEL = "MED|Seed";

    public static void apply(Minecraft mc, DataInputStream var2) {
        try {
            long seed = var2.readLong();
            GuiScreen openingGUI = mc.currentScreen;
            if (openingGUI instanceof GuiEnchantment guiEnchantment) {
                ((IGuiEnchantment) guiEnchantment).medMod$setEnchantSeed(seed);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
