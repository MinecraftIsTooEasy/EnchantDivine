package moddedmite.enchantdivine.client;

import net.minecraft.EnchantmentData;
import net.minecraft.StatCollector;

import java.util.List;

public class EnchantExpression {
    public static String of(List<EnchantmentData> enchantmentList) {
        StringBuilder builder = new StringBuilder();
        for (int curse = 0; curse < enchantmentList.size(); ++curse) {
            if (curse > 0) {
                builder.append(",");
            }
            EnchantmentData enchantmentData = enchantmentList.get(curse);
            builder.append(enchantmentData.enchantmentobj.toString()).append(StatCollector.translateToLocal("enchantment.level." + enchantmentData.enchantmentLevel));
        }
        return builder.toString();
    }
}
