/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.adl.nativeprotect.Native;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import restance.module.SettingBase.j;
import restance.module.ModuleCategory.b.a.k;
import restance.gui.SettingRenderer;
import restance.gui.GuiColors;
import restance.utils.IClient;
import restance.utils.GlyphData;
import restance.utils.GuiUtilsHelper;
import restance.utils.RenderState;
import restance.utils.GLHelper;

public class ModuleRenderer
extends restance.gui.PanelRenderer
implements d {
    private final List<k> I = new ArrayList<k>();
    private final List<restance.module.ModuleCategory.b.a.g> J = new ArrayList<restance.module.ModuleCategory.b.a.g>();
    private final List<k> K = new ArrayList<k>();
    private final List<k> L = new ArrayList<k>();
    private final List<restance.module.ModuleCategory.b.a.b> M = new ArrayList<restance.module.ModuleCategory.b.a.b>();
    private final restance.utils.AnimationUtils ae = new restance.utils.AnimationUtils(0.0f, 10.0f, restance.utils.EasingFunction.p);
    private float df;
    private float dg;
    private float dh;
    private int selectedIndex = -1;
    private String ay = "";

    public ModuleRenderer() {
        this.width = 420.0f;
        this.height = 300.0f;
        this.bP();
        this.I.add(new k(new j("Search...")));
    }

    private void bP() {
        this.x = ((float)g.getMainWindow().getScaledWidth() - this.width) / 2.0f;
        this.y = ((float)g.getMainWindow().getScaledHeight() - this.height) / 2.0f;
    }

    @Native
    private void bQ() {
        this.J.clear();
        this.M.clear();
        this.K.clear();
        this.L.clear();
        for (restance.module.SettingBase.f f2 : b.getItems()) {
            this.J.add(new restance.module.ModuleCategory.b.a.g(f2));
            this.M.add(new restance.module.ModuleCategory.b.a.b(new restance.module.SettingBase$KeyValue("Auto Resell", f2.x())));
            this.K.add(new k(new j("0")));
            this.L.add(new k(new j(String.valueOf(f2.m()))));
        }
        if (!this.J.isEmpty()) {
            this.J.get(0).setSelected(true);
            this.selectedIndex = 0;
        }
        this.df = 0.0f;
    }

    @Override
    public void a(MatrixStack matrixStack, float f3, float f4, float f5) {
        int n2;
        float f6;
        float f7;
        float f8;
        String string = (String)restance.modules.player.AutoBuy.a.B.get();
        if (!string.equals(this.ay)) {
            this.bQ();
            this.bP();
            this.ay = string;
        }
        this.ae.E(this.df);
        this.dg = this.ae.getValue();
        e.a(this.x, this.y, this.width, this.height, 12.0f, restance.gui.GuiTheme.b.a(c.MAIN), f5);
        e.b(this.x, this.y, this.width, this.height, 12.0f, restance.gui.GuiTheme.b.a(c.OUTLINE), restance.gui.GuiTheme.b.a(c.OUTLINE) * f5);
        boolean bl = g.a(f3, f4, this.x + this.width - 22.0f, this.y + 8.0f, 14.0f, 14.0f);
        restance.utils.VertexHelper.a[18].a(matrixStack, "q", (double)(this.x + this.width - 20.0f), (double)(this.y + 10.0f), bl ? restance.utils.TextureHelper(0) : 0x60FFFFFF);
        restance.utils.VertexHelper.d[24].a(matrixStack, "AutoBuy", (double)(this.x + 15.0f), (double)(this.y + 15.0f), -1);
        if (string.equalsIgnoreCase("Холиворлд")) {
            restance.utils.VertexHelper.a[14].a(matrixStack, "HOLYWORLD", (double)(this.x + 70.0f), (double)(this.y + 19.0f), -13395457);
        } else {
            float f9 = restance.utils.VertexHelper.a[14].a("SPOOKY");
            restance.utils.VertexHelper.a[14].a(matrixStack, "SPOOKY", (double)(this.x + 70.0f), (double)(this.y + 19.0f), -45747);
            restance.utils.VertexHelper.a[14].a(matrixStack, "TIME", (double)(this.x + 70.0f + f9), (double)(this.y + 19.0f), -1);
        }
        k k2 = this.I.get(0);
        k2.setX(this.x + 10.0f);
        k2.setY(this.y + 45.0f);
        k2.o(this.width / 2.2f);
        k2.a(matrixStack, f3, f4, f5);
        float f10 = this.y + 75.0f;
        float f11 = this.height - 95.0f;
        float f12 = 20.0f;
        List<restance.module.ModuleCategory.b.a.g> list = this.s();
        this.dh = (float)list.size() * f12;
        this.df = MathHelper.clamp(this.df, Math.min(0.0f, -this.dh + f11), 0.0f);
        f.b(this.x + 10.0f, f10, this.width / 2.2f + 10.0f, f11);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            restance.module.ModuleCategory.b.a.g g2 = list.get(i2);
            g2.setX(this.x + 15.0f);
            g2.setY(f10 + (float)i2 * f12 + this.dg);
            g2.o(this.width / 2.2f - 10.0f);
            g2.a(matrixStack, f3, f4, f5);
        }
        f.end();
        float f13 = this.x + this.width / 2.2f + 25.0f;
        float f14 = this.width - this.width / 2.2f - 40.0f;
        if (this.selectedIndex != -1 && this.selectedIndex < this.J.size()) {
            k k3;
            restance.module.SettingBase.f f15 = this.J.get(this.selectedIndex).b();
            this.a(matrixStack, f15.getItemStack(), f13 + f14 / 2.0f - 20.0f, this.y + 55.0f, 2.5f);
            Object object = f15.getName();
            if (((String)object).length() > 16) {
                object = ((String)object).substring(0, 14) + "..";
            }
            restance.utils.VertexHelper.d[18].a(matrixStack, (String)object, (double)(f13 + (f14 - restance.utils.VertexHelper.d[18].a((String)object)) / 2.0f), (double)(this.y + 105.0f), -1);
            restance.module.ModuleCategory.b.a.b b2 = this.M.get(this.selectedIndex);
            b2.setX(f13);
            b2.setY(this.y + 125.0f);
            b2.o(f14);
            b2.a(matrixStack, f3, f4, f5);
            f15.r((Boolean)b2.a().get());
            if (f15.x()) {
                restance.utils.VertexHelper.a[12].a(matrixStack, "Наценка %:", (double)(f13 + 6.0f), (double)(this.y + 152.0f), -1862270977);
                k3 = this.L.get(this.selectedIndex);
                k3.setX(f13 + 65.0f);
                k3.setY(this.y + 143.0f);
                k3.o(f14 - 65.0f);
                k3.a(matrixStack, f3, f4, f5);
                if (k3.F) {
                    try {
                        f15.p(Integer.parseInt(k3.g().replaceAll("[^0-9]", "")));
                    }
                    catch (Exception exception) {}
                } else {
                    k3.h(String.valueOf(f15.m()));
                }
            }
            restance.utils.VertexHelper.a[12].a(matrixStack, "Цена за 1:", (double)(f13 + 6.0f), (double)(this.y + 177.0f), -1862270977);
            k3 = this.K.get(this.selectedIndex);
            k3.setX(f13 + 65.0f);
            k3.setY(this.y + 168.0f);
            k3.o(f14 - 65.0f);
            k3.a(matrixStack, f3, f4, f5);
            if (!k3.F) {
                k3.h(i.n(String.valueOf(f15.a())));
            } else {
                f15.d(k3.g());
            }
            float f16 = this.y + 205.0f;
            e.b(f13, f16, f14, 45.0f, 6.0f, 0x10FFFFFF, 1.0f);
            restance.utils.VertexHelper.d[11].a(matrixStack, "Stats", (double)(f13 + 6.0f), (double)(f16 + 6.0f), restance.utils.TextureHelper(0));
            restance.utils.VertexHelper.b[11].a(matrixStack, "Active: " + b.getItems().stream().filter(restance.module.SettingBase::get).count(), (double)(f13 + 6.0f), (double)(f16 + 18.0f), -1778384897);
            restance.utils.VertexHelper.b[11].a(matrixStack, "Total: " + b.getItems().size(), (double)(f13 + 6.0f), (double)(f16 + 28.0f), -1778384897);
        }
        if (this.a(matrixStack, "ENABLE", f13, f8 = this.y + this.height - 30.0f, f7 = f14 / 2.0f - 3.0f, f6 = 18.0f, f3, f4, n2 = restance.utils.TextureHelper(0))) {
            b.getItems().forEach(f2 -> f2.set(true));
        }
        if (this.a(matrixStack, "DISABLE", f13 + f7 + 6.0f, f8, f7, f6, f3, f4, n2)) {
            b.getItems().forEach(f2 -> f2.set(false));
        }
    }

    private boolean a(MatrixStack matrixStack, String string, float f2, float f3, float f4, float f5, float f6, float f7, int n2) {
        boolean bl = g.a(f6, f7, f2, f3, f4, f5);
        restance.utils.VertexHelper.a[11].a(matrixStack, string, (double)(f2 + (f4 - restance.utils.VertexHelper.a[11].a(string)) / 2.0f), (double)(f3 + 4.0f), bl ? -1 : -1862270977);
        return bl && GLFW.glfwGetMouseButton(g.getMainWindow().getHandle(), 0) == 1;
    }

    private void a(MatrixStack matrixStack, ItemStack itemStack, float f2, float f3, float f4) {
        RenderSystem.pushMatrix();
        RenderSystem.translatef(f2, f3, 0.0f);
        RenderSystem.scalef(f4, f4, 1.0f);
        g.getItemRenderer().renderItemAndEffectIntoGUI(itemStack, 0, 0);
        RenderSystem.popMatrix();
    }

    @Override
    @Native
    public void a(float f2, float f3, int n2) {
        float f4 = this.x + this.width / 2.2f + 25.0f;
        float f5 = (this.width - this.width / 2.2f - 40.0f) / 2.0f - 3.0f;
        float f6 = this.y + this.height - 30.0f;
        this.I.forEach(k2 -> k2.a(f2, f3, n2));
        if (g.a(f2, f3, this.x, this.y + 75.0f, this.width / 2.2f + 10.0f, this.height - 95.0f)) {
            for (restance.module.ModuleCategory.b.a.g g3 : this.s()) {
                if (!g.a(f2, f3, g3.getX(), g3.getY(), g3.getWidth(), 18.0f)) continue;
                g3.a(f2, f3, n2);
                if (n2 == 0) {
                    this.J.forEach(g2 -> g2.setSelected(false));
                    g3.setSelected(true);
                    this.selectedIndex = this.J.indexOf(g3);
                }
                return;
            }
        }
        if (this.selectedIndex != -1) {
            this.M.get(this.selectedIndex).a(f2, f3, n2);
            this.K.get(this.selectedIndex).a(f2, f3, n2);
            this.L.get(this.selectedIndex).a(f2, f3, n2);
        }
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        if (g.a((float)d2, (float)d3, this.x, this.y + 75.0f, this.width / 2.2f, this.height - 95.0f)) {
            this.df += (float)(d4 * 20.0);
            return true;
        }
        return false;
    }

    @Override
    public void a(int n2, int n3, int n4) {
        this.I.forEach(k2 -> k2.a(n2, n3, n4));
        if (this.selectedIndex != -1) {
            this.K.get(this.selectedIndex).a(n2, n3, n4);
            this.L.get(this.selectedIndex).a(n2, n3, n4);
        }
    }

    @Override
    public void a(char c2, int n2) {
        this.I.forEach(k2 -> k2.a(c2, n2));
        if (this.selectedIndex != -1) {
            if (this.K.get((int)this.selectedIndex).F && Character.isDigit(c2)) {
                this.K.get(this.selectedIndex).a(c2, n2);
            }
            if (this.L.get((int)this.selectedIndex).F && Character.isDigit(c2)) {
                this.L.get(this.selectedIndex).a(c2, n2);
            }
        }
    }

    private List<restance.module.ModuleCategory.b.a.g> s() {
        String string = this.I.get(0).g().trim().toLowerCase();
        ArrayList<restance.module.ModuleCategory.b.a.g> arrayList = new ArrayList<restance.module.ModuleCategory.b.a.g>();
        for (restance.module.ModuleCategory.b.a.g g2 : this.J) {
            String string2 = g2.b().getName().toLowerCase();
            if (!(string.equals("!вкл") ? (Boolean)g2.b().get() != false : (string.equals("!выкл") ? (Boolean)g2.b().get() == false : string.isEmpty() || string2.contains(string)))) continue;
            arrayList.add(g2);
        }
        return arrayList;
    }
}

