/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.vector.Vector4f;
import restance.events.EventAttackh;
import restance.modules.misc.FuntimeHelper;
import restance.gui.ClickGui.a.a;
import restance.gui.GuiTheme.b;
import restance.gui.GuiColors;

public class RenderConfig
implements a {
    private final restance.utils.ChatFormatter k;

    public e(restance.utils.ChatFormatter a2) {
        this.k = a2;
    }

    @Override
    public void h(ah.a a2) {
        float f2 = this.k.getX();
        float f3 = this.k.getY();
        MatrixStack matrixStack = a2.a();
        this.b(matrixStack, f2, f3);
    }

    private void b(MatrixStack matrixStack, float f2, float f3) {
        restance.module.Module b2 = restance.command.Command().a().a(m.class);
        if (b2 != null && b2 instanceof m) {
            m m2 = (m)b2;
            String[][] stringArrayArray = new String[][]{{"Дезорент", restance.utils.PacketUtils.getKey((Integer)m2.j.get())}, {"Трапка", restance.utils.PacketUtils.getKey((Integer)m2.k.get())}, {"Снежок", restance.utils.PacketUtils.getKey((Integer)m2.p.get())}, {"Явная Пыль", restance.utils.PacketUtils.getKey((Integer)m2.l.get())}, {"Пласт", restance.utils.PacketUtils.getKey((Integer)m2.n.get())}, {"Божья Аура", restance.utils.PacketUtils.getKey((Integer)m2.o.get())}, {"Смерч", restance.utils.PacketUtils.getKey((Integer)m2.m.get())}};
            float f4 = f2;
            for (String[] stringArray : stringArrayArray) {
                String string = stringArray[0];
                String string2 = this.h(stringArray[1]);
                if (string2.equals("None")) continue;
                ItemStack itemStack = switch (string) {
                    case "Дезорент" -> Items.ENDER_EYE.getDefaultInstance();
                    case "Трапка" -> Items.NETHERITE_SCRAP.getDefaultInstance();
                    case "Снежок" -> Items.SNOWBALL.getDefaultInstance();
                    case "Явная Пыль" -> Items.SUGAR.getDefaultInstance();
                    case "Пласт" -> Items.DRIED_KELP.getDefaultInstance();
                    case "Божья Аура" -> Items.PHANTOM_MEMBRANE.getDefaultInstance();
                    case "Смерч" -> Items.FIRE_CHARGE.getDefaultInstance();
                    default -> Items.BARRIER.getDefaultInstance();
                };
                float f5 = restance.utils.VertexHelper.a[14].a(string);
                float f6 = restance.utils.VertexHelper.a[14].a(string2);
                float f7 = Math.max(f5, f6);
                float f8 = 20.0f + f7 + 6.0f;
                int n2 = b.a(c.LOGO);
                int n3 = restance.utils.MatrixHelper(n2, 0.1f);
                restance.utils.RenderState.a(f4 - 0.5f, f3 - 0.5f, f8 + 1.0f, 17.0f, new Vector4f(4.0f, 4.0f, 4.0f, 4.0f), restance.utils.MatrixHelper(n3, 90));
                restance.utils.RenderState.a(f4, f3, f8, 16.0f, new Vector4f(3.5f, 3.5f, 3.5f, 3.5f), restance.utils.MatrixHelper(n3, 190));
                float f9 = 13.0f;
                float f10 = f4 + 3.0f - 1.0f;
                float f11 = f3 + 8.0f - f9 / 2.0f;
                restance.utils.RenderState.a(f10, f11, f9, f9, new Vector4f(3.0f, 3.0f, 3.0f, 3.0f), restance.utils.MatrixHelper(b.a(c.MODULE_VISUAL), 60));
                float f12 = f4 + 3.0f - 1.7f;
                float f13 = f3 + 6.4f - 5.5f;
                restance.utils.RenderState.a(itemStack, f12, f13, 0.85f);
                float f14 = f4 + 3.0f + 11.0f + 3.0f + 1.0f;
                restance.utils.VertexHelper.a[14].a(matrixStack, string, (double)f14, (double)(f3 + 3.5f), -1);
                restance.utils.VertexHelper.a[11].a(matrixStack, string2, (double)f14, (double)(f3 + 16.0f - 5.5f), -1);
                f4 += f8 + 4.0f;
            }
            this.k.o(Math.max(0.0f, f4 - f2 - 4.0f));
            this.k.p(16.0f);
        }
    }

    private void a(float f2, float f3, float f4, float f5, int n2, int n3) {
        restance.utils.RenderState.a(f2 - (float)n2, f3 - (float)n2, f4 + (float)(n2 * 2), f5 + (float)(n2 * 2), new Vector4f(4.0f, 4.0f, 4.0f, 4.0f), n3);
    }

    private String h(String string) {
        if (string != null && !string.isEmpty() && !string.equals("None")) {
            String string2;
            if (string.toLowerCase().startsWith("mouse") && !(string2 = string.replaceAll("[^0-9]", "")).isEmpty()) {
                return switch (Integer.parseInt(string2)) {
                    case 0 -> "LMB";
                    case 1 -> "RMB";
                    case 2 -> "MMB";
                    case 3 -> "MB4";
                    case 4 -> "MB5";
                    default -> "MB" + string2;
                };
            }
            string = string.replace("key.keyboard.", "");
            return switch (string.toLowerCase()) {
                case "left.shift", "shift" -> "Shift";
                case "left.control", "control" -> "Ctrl";
                case "left.alt", "alt" -> "Alt";
                case "space" -> "Space";
                case "caps.lock" -> "Caps";
                case "enter" -> "Enter";
                case "backspace" -> "Back";
                case "tab" -> "Tab";
                case "escape" -> "Esc";
                default -> string.length() == 1 ? string.toUpperCase() : string.substring(0, 1).toUpperCase() + string.substring(1).toLowerCase();
            };
        }
        return "None";
    }
}

