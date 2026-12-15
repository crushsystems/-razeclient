/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import java.awt.Color;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import restance.events.EventAttackh;
import restance.modules.render.Interface;
import restance.gui.ClickGui.a.a;
import restance.gui.GuiTheme.b;
import restance.gui.GuiColors;
import restance.utils.RenderState;

public class MinecraftAccessor
implements a {
    public static restance.module.SettingBase$KeyValue cv = new restance.module.SettingBase$KeyValue("Координаты", true);
    public static restance.module.SettingBase$KeyValue cw = new restance.module.SettingBase$KeyValue("БПС", true);
    public static restance.module.SettingBase$KeyValue cx = new restance.module.SettingBase$KeyValue("ТПС", true);
    private final restance.utils.ChatFormatter l;

    public ModeSetting(restance.utils.ChatFormatter a2) {
        this.l = a2;
    }

    @Override
    public void h(ah.a a2) {
        float f2;
        float f3;
        if (!w.bz()) {
            return;
        }
        Minecraft.getInstance();
        if (Minecraft.player == null) {
            return;
        }
        MatrixStack matrixStack = a2.a();
        float f4 = this.l.getX();
        float f5 = this.l.getY();
        String string = "20";
        String string2 = "tps";
        String string3 = string + string2;
        Minecraft.getInstance();
        int n2 = (int)Minecraft.player.getPosX();
        Minecraft.getInstance();
        int n3 = (int)Minecraft.player.getPosY();
        Minecraft.getInstance();
        int n4 = (int)Minecraft.player.getPosZ();
        String string4 = "x" + n2 + " y" + n3 + " z" + n4;
        Minecraft.getInstance();
        double d2 = Minecraft.player.getPosX();
        Minecraft.getInstance();
        double d3 = d2 - Minecraft.player.prevPosX;
        Minecraft.getInstance();
        double d4 = Minecraft.player.getPosY();
        Minecraft.getInstance();
        double d5 = d4 - Minecraft.player.prevPosY;
        Minecraft.getInstance();
        double d6 = Minecraft.player.getPosZ();
        Minecraft.getInstance();
        double d7 = d6 - Minecraft.player.prevPosZ;
        String string5 = String.format(Locale.ENGLISH, "%.1f", Math.sqrt(d3 * d3 + d5 * d5 + d7 * d7) * 20.0);
        String string6 = "bps";
        String string7 = string5 + string6;
        int n5 = b.a(c.LOGO);
        int n6 = b.a(c.WINDOW_BG);
        int n7 = -1;
        Color color = new Color(n7);
        float[] fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        float f6 = Math.max(0.0f, fArray[2] - 0.2f);
        Color color2 = Color.getHSBColor(fArray[0], fArray[1], f6);
        int n8 = color2.getRGB();
        float f7 = 15.0f;
        float f8 = 3.5f;
        int n9 = this.j(15);
        float f9 = 6.0f;
        float f10 = 6.5f;
        float f11 = f5;
        int n10 = 0;
        if (((Boolean)cx.get()).booleanValue()) {
            ++n10;
        }
        if (((Boolean)cv.get()).booleanValue()) {
            ++n10;
        }
        if (((Boolean)cw.get()).booleanValue()) {
            ++n10;
        }
        if (n10 == 0) {
            this.l.o(60.0f);
            this.l.p(15.0f);
            return;
        }
        float f12 = 0.0f;
        if (((Boolean)cx.get()).booleanValue()) {
            f3 = restance.utils.VertexHelper.a[14].a(string3) + 19.0f;
            f12 = Math.max(f12, f3);
            e.a(f4, f11, f3, f7, f8, n6, 1.0f);
            f2 = restance.utils.VertexHelper.f[n9].a("h");
            restance.utils.VertexHelper.f[n9].a(matrixStack, "h", (double)(f4 + 8.0f - f2 / 2.0f), (double)(f11 + f10), n5);
            restance.utils.VertexHelper.a[14].a(matrixStack, string, (double)(f4 + 13.0f), (double)(f11 + f9), n7);
            restance.utils.VertexHelper.a[14].a(matrixStack, string2, (double)(f4 + 13.0f + restance.utils.VertexHelper.a[14].a(string)), (double)(f11 + f9), n8);
            f11 += f7 + 1.0f;
        }
        if (((Boolean)cw.get()).booleanValue()) {
            f3 = restance.utils.VertexHelper.a[14].a(string7) + 18.0f;
            f12 = Math.max(f12, f3);
            e.a(f4, f11, f3, f7, f8, n6, 1.0f);
            f2 = restance.utils.VertexHelper.r[n9].a("P");
            restance.utils.VertexHelper.r[n9].a(matrixStack, "P", (double)(f4 + 8.0f - f2 / 2.0f), (double)(f11 + f10), n5);
            restance.utils.VertexHelper.a[14].a(matrixStack, string5, (double)(f4 + 13.0f), (double)(f11 + f9), n7);
            restance.utils.VertexHelper.a[14].a(matrixStack, string6, (double)(f4 + 13.0f + restance.utils.VertexHelper.a[14].a(string5)), (double)(f11 + f9), n8);
            f11 += f7 + 1.0f;
        }
        if (((Boolean)cv.get()).booleanValue()) {
            f3 = restance.utils.VertexHelper.a[14].a(string4) + 20.0f;
            f12 = Math.max(f12, f3);
            e.a(f4, f11, f3, f7, f8, n6, 1.0f);
            f2 = restance.utils.VertexHelper.n[n9].a("F");
            restance.utils.VertexHelper.n[n9].a(matrixStack, "F", (double)(f4 + 8.0f - f2 / 2.0f), (double)(f11 + f10), n5);
            restance.utils.VertexHelper.a[14].a(matrixStack, string4, (double)(f4 + 15.0f), (double)(f11 + f9), n7);
            f11 += f7 + 1.0f;
        }
        f3 = (float)n10 * f7 + (float)((n10 - 1) * 1);
        this.l.o(f12);
        this.l.p(f3);
    }

    private int j(int n2) {
        int n3 = Math.max(1, Math.min(n2, restance.utils.VertexHelper.n.length - 1));
        if (restance.utils.VertexHelper.n[n3] == null) {
            for (int i2 = n3; i2 >= 1; --i2) {
                if (i2 >= restance.utils.VertexHelper.n.length || restance.utils.VertexHelper.n[i2] == null) continue;
                return i2;
            }
            return Math.min(15, restance.utils.VertexHelper.n.length - 1);
        }
        return n3;
    }
}

