/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.registry.Registry;
import restance.events.EventAttackh;
import restance.gui.ClickGui.a.a;
import restance.gui.GuiTheme.b;
import restance.gui.GuiColors;
import restance.utils.RenderState;
import restance.utils.GLHelper;

public class FontConfig
implements a {
    private final restance.utils.ChatFormatter j;
    private final restance.utils.AnimationUtils B = new restance.utils.AnimationUtils(0.0f, 10.0f);
    private final Map<Item, restance.utils.AnimationUtils[]> v = new HashMap<Item, restance.utils.AnimationUtils[]>();
    private final Map<Item, String> w = new HashMap<Item, String>();
    private final Map<Item, Float> x = new HashMap<Item, Float>();
    public static restance.module.SettingBase$KeyValue cu = new restance.module.SettingBase$KeyValue("Прозрачный фон", false);
    private final restance.utils.AnimationUtils C = new restance.utils.AnimationUtils(0.0f, 15.0f);
    private final restance.utils.AnimationUtils D = new restance.utils.AnimationUtils(0.0f, 15.0f);

    @Override
    public void h(ah.a a2) {
        float f2;
        restance.utils.AnimationUtils[] aArray;
        Object object;
        MatrixStack matrixStack = a2.a();
        float f3 = this.j.getX();
        float f4 = this.j.getY();
        List<Item> list = this.o();
        this.B.E(d.g.currentScreen instanceof ChatScreen || !list.isEmpty() ? 1.0f : 0.0f);
        float f5 = this.B.getValue();
        HashMap<Item, Float> hashMap = new HashMap<Item, Float>();
        int n2 = 0;
        while (true) {
            if (n2 >= Minecraft.player.inventory.getSizeInventory()) break;
            ItemStack itemStack = Minecraft.player.inventory.getStackInSlot(n2);
            if (!itemStack.isEmpty()) {
                object = itemStack.getItem();
                float f6 = Minecraft.player.getCooldownTracker().getCustomCooldown((Item)object, g.getRenderPartialTicks());
                if (f6 > 0.0f) {
                    hashMap.put((Item)object, Float.valueOf(f6));
                    this.w.put((Item)object, this.a(f6));
                    this.x.put((Item)object, Float.valueOf(f6));
                }
            }
            ++n2;
        }
        n2 = restance.utils.GLStateManager(-1, f5);
        int n3 = restance.utils.MatrixHelper(b.a(c.LOGO), 0.1f);
        object = new ArrayList<Item>(list);
        object.addAll(this.v.keySet());
        float[] fArray = this.a((List<Item>)object, hashMap);
        float f7 = fArray[0];
        e.a(f3, f4, this.C.getValue(), this.D.getValue(), 3.0f, (Boolean)cu.get() != false ? restance.utils.MatrixHelper(n3, 0) : n3, f5);
        restance.utils.VertexHelper.e[16].a(matrixStack, "T", (double)(f3 - 11.5f + this.C.getValue()), (double)(f4 + 6.5f), n2);
        restance.utils.VertexHelper.a[15].a(matrixStack, "Cooldowns", (double)(f3 + 3.5f), (double)(f4 + 5.5f), n2);
        float f8 = f4 + 12.5f;
        ArrayList<Item> arrayList = new ArrayList<Item>();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            Map.Entry<Item, restance.utils.AnimationUtils[]> entry = list.get(i2);
            int n4 = i2;
            aArray = this.v.computeIfAbsent((Item)((Object)entry), item -> new restance.utils.AnimationUtils[]{new restance.utils.AnimationUtils(0.0f, 10.0f), new restance.utils.AnimationUtils(-5.0f, 10.0f), new restance.utils.AnimationUtils(n4 * 10, 15.0f)});
            aArray[0].E(1.0f);
            aArray[1].E(0.0f);
            f2 = i2 * 10;
            aArray[2].E(f2);
        }
        for (Map.Entry<Item, restance.utils.AnimationUtils[]> entry : this.v.entrySet()) {
            if (list.contains(entry.getKey())) continue;
            restance.utils.AnimationUtils[] aArray2 = (restance.utils.AnimationUtils[])entry.getValue();
            aArray2[0].E(0.0f);
            aArray2[1].E(-5.0f);
            if (!aArray2[0].isDone() || !aArray2[1].isDone()) continue;
            arrayList.add(entry.getKey());
        }
        arrayList.forEach(item -> {
            this.v.remove(item);
            this.w.remove(item);
            this.x.remove(item);
        });
        f.b(f3, f4, this.C.getValue(), this.D.getValue());
        for (Map.Entry<Item, restance.utils.AnimationUtils[]> entry : this.v.entrySet()) {
            Item item2 = entry.getKey();
            aArray = entry.getValue();
            f2 = f5 * aArray[0].getValue();
            if (f2 <= 0.01f && aArray[0].isDone()) continue;
            float f9 = f8 + aArray[2].getValue();
            float f10 = hashMap.getOrDefault(item2, Float.valueOf(0.0f)).floatValue();
            String string = new ItemStack(item2).getDisplayName().getString();
            String string2 = hashMap.containsKey(item2) ? this.a(f10) : this.w.getOrDefault(item2, "");
            float f11 = restance.utils.VertexHelper.a[13].a(string2);
            String string3 = Registry.ITEM.getKey(item2).getPath();
            String string4 = "enchanted_golden_apple".equals(string3) ? "golden_apple" : ("crossbow".equals(string3) ? "crossbow_arrow" : string3);
            ResourceLocation resourceLocation = new ResourceLocation(Registry.ITEM.getKey(item2).getNamespace(), "textures/item/" + string4 + ".png");
            int n5 = restance.utils.GLStateManager(-1, f2);
            int n6 = restance.utils.GLStateManager(b.a(c.SEPARATOR), b.a(c.SEPARATOR) / 255.0f * f2);
            restance.utils.VertexHelper.a[13].a(matrixStack, string, (double)(f3 + 3.5f + 5.0f + 2.5f + 2.0f), (double)(f9 + 4.5f), n5);
            restance.utils.VertexHelper.a[13].a(matrixStack, string2, (double)(f3 + 3.5f + this.C.getValue() - 7.5f - f11), (double)(f9 + 4.5f), n5);
            e.a(matrixStack, f3 + 10.5f, f9 + 3.0f, 0.5f, 5.5f, n6);
            e.a(resourceLocation, f3 + 2.5f, f9 + 2.0f, 7.0f, 7.0f, restance.utils.GLStateManager(-1, f2));
        }
        f.end();
        this.C.E(f7);
        this.D.E(15 + list.size() * 10);
        this.j.p(this.D.getValue());
        this.j.o(this.C.getValue());
    }

    private List<Item> o() {
        HashSet<Item> hashSet = new HashSet<Item>();
        int n2 = 0;
        while (true) {
            if (n2 >= Minecraft.player.inventory.getSizeInventory()) break;
            ItemStack itemStack = Minecraft.player.inventory.getStackInSlot(n2);
            if (!itemStack.isEmpty()) {
                Item item = itemStack.getItem();
                float f2 = Minecraft.player.getCooldownTracker().getCustomCooldown(item, g.getRenderPartialTicks());
                if (f2 > 0.0f) {
                    hashSet.add(item);
                }
            }
            ++n2;
        }
        return new ArrayList<Item>(hashSet);
    }

    private float[] a(List<Item> list, Map<Item, Float> map) {
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (Item item : list) {
            f2 = Math.max(f2, restance.utils.VertexHelper.a[13].a(new ItemStack(item).getDisplayName().getString()));
            String string = map.containsKey(item) ? this.a(map.get(item).floatValue()) : this.w.getOrDefault(item, "");
            f3 = Math.max(f3, restance.utils.VertexHelper.a[13].a(string));
        }
        float f4 = Math.max(62.0f, 3.5f + f2 + 3.5f + f3 + 3.5f + 1.0f + 6.0f + 3.5f);
        return new float[]{f4};
    }

    private String a(float f2) {
        int n2 = (int)(f2 / 60.0f);
        int n3 = (int)(f2 % 60.0f);
        StringBuilder stringBuilder = new StringBuilder();
        if (n2 > 0) {
            stringBuilder.append(n2).append("м");
        }
        if (n3 > 0 || n2 == 0) {
            stringBuilder.append(n3).append("с");
        }
        return stringBuilder.toString();
    }

    public d(restance.utils.ChatFormatter a2) {
        this.j = a2;
    }
}

