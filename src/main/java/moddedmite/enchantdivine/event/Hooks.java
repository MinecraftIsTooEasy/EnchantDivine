package moddedmite.enchantdivine.event;

import net.minecraft.ItemAppleGold;
import net.minecraft.ItemPotion;
import net.minecraft.ItemStack;

public class Hooks {
    public static boolean skipDivine(ItemStack itemStack){
        return itemStack == null || ItemPotion.isBottleOfWater(itemStack) || ItemAppleGold.isUnenchantedGoldenApple(itemStack);
    }
}
