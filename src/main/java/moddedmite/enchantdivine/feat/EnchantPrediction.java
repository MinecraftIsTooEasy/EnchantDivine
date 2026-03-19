package moddedmite.enchantdivine.feat;

import moddedmite.enchantdivine.client.EnchantExpression;
import moddedmite.enchantdivine.util.ObjectSerialization;
import net.minecraft.EnchantmentData;
import net.minecraft.EnchantmentHelper;
import net.minecraft.Item;
import net.minecraft.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class EnchantPrediction {
    public static List<String> predict(long seed, ItemStack itemStack, int[] levels) {
        return predict(() -> new Random(seed), itemStack, levels);
    }

    public static List<String> predict(Random random, ItemStack itemStack, int[] levels) {
        byte[] bytes = ObjectSerialization.writeRandom(random);
        return predict(() -> ObjectSerialization.readRandom(bytes), itemStack, levels);
    }

    @SuppressWarnings("unchecked")
    private static List<String> predict(Supplier<Random> supplier, ItemStack itemStack, int[] levels) {
        Random random;

        List<String> strings = new ArrayList<>();

        for (int line = 0; line < 3; line++) {
            random = supplier.get();

            List<EnchantmentData> enchantmentList = EnchantmentHelper.buildEnchantmentList(random, itemStack, levels[line]);
            boolean isBook = itemStack.itemID == Item.book.itemID;
            if (enchantmentList == null) return strings;

            int onlyEnchantment = isBook ? random.nextInt(enchantmentList.size()) : -1;

            List<EnchantmentData> remains = new ArrayList<>();

            for (int curse = 0; curse < enchantmentList.size(); ++curse) {
                EnchantmentData enchantmentData = enchantmentList.get(curse);
                if (isBook && curse != onlyEnchantment) continue;

                remains.add(enchantmentData);
            }

            strings.add(EnchantExpression.of(remains));
        }
        return strings;
    }
}
