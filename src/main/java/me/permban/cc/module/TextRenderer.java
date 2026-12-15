/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;

public class TextRenderer {
    private static final List<a> P = new ArrayList<a>();

    public static void a(ItemStack itemStack, long l2, String string) {
        if (itemStack == null || itemStack.isEmpty()) {
            return;
        }
        ItemStack itemStack2 = itemStack.copy();
        P.add(0, new a(itemStack2, l2, string, System.currentTimeMillis()));
        if (P.size() > 100) {
            P.remove(P.size() - 1);
        }
    }

    public static List<a> t() {
        return P;
    }

    public static void clear() {
        P.clear();
    }

    public static int size() {
        return P.size();
    }

    public static class a {
        public final ItemStack h;
        public final long at;
        public final String az;
        public final long au;

        public a(ItemStack itemStack, long l2, String string, long l3) {
            this.h = itemStack.copy();
            this.at = l2;
            this.az = string;
            this.au = l3;
        }
    }
}

