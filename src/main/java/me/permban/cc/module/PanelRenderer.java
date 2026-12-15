/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import restance.client.RestanceClient;
import restance.gui.GuiColors;
import restance.utils.GlyphData;
import restance.utils.RenderState;
import restance.utils.GLHelper;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PanelRenderer
implements restance.module.ModuleCategory.b.b {
    private restance.module.ModuleCategory a;
    protected float x;
    protected float y;
    float db = 0.0f;
    protected float width = 120.0f;
    protected float height = 275.0f;
    private List<restance.module.ModuleCategory.b.c> h = new ArrayList<restance.module.ModuleCategory.b.c>();
    private final List<restance.module.ModuleCategory.b.c> H = new ArrayList<restance.module.ModuleCategory.b.c>();
    private restance.utils.AnimationUtils Y = new restance.utils.AnimationUtils(0.0f, 7.5f, restance.utils.EasingFunction.d);
    private float cV;

    public PanelRenderer() {
    }

    private void b(restance.module.ModuleCategory a2) {
        this.a = a2;
        for (restance.module.Module b2 : restance.command.Command().a().g()) {
            if (b2.a() != a2) continue;
            restance.module.ModuleCategory.b.c c3 = new restance.module.ModuleCategory.b.c(b2);
            c3.a(this);
            this.H.add(c3);
        }
        this.H.sort(Comparator.comparing(c2 -> c2.a().getName(), String.CASE_INSENSITIVE_ORDER));
        this.h.addAll(this.H);
    }

    public b(restance.module.ModuleCategory a2) {
        this.b(a2);
    }

    @Override
    public void a(MatrixStack matrixStack, float f2, float f3, float f4) {
        this.Y.E(this.cV);
        float f5 = this.Y.getValue();
        int n2 = restance.gui.GuiTheme.b.a(c.LOGO);
        int n3 = restance.utils.MatrixHelper(n2, 0.1f);
        int n4 = restance.utils.GLStateManager(n3, restance.gui.GuiTheme.b.a(c.LOGO) / 255.0f * f4);
        e.a(this.x, this.y + 4.0f, this.width - 8.0f, this.height - 4.0f, 8.0f, n4);
        this.b(matrixStack, f4);
        this.a(matrixStack, f2, f3, f4, f5);
    }

    private void b(MatrixStack matrixStack, float f2) {
        String string = this.a.name().equals("Misc") ? "Misc" : this.a.name();
        String string2 = this.j();
        boolean bl = this.a == restance.module.ModuleCategory.Miscellaneous;
        boolean bl2 = this.a == restance.module.ModuleCategory.Visuals;
        boolean bl3 = this.a == restance.module.ModuleCategory.Movement;
        boolean bl4 = this.a == restance.module.ModuleCategory.Player;
        int n2 = 24;
        int n3 = 19;
        float f3 = bl2 ? restance.utils.VertexHelper.h[n2].a(string2) : (bl ? restance.utils.VertexHelper.o[n2].a(string2) : (bl3 || bl4 ? restance.utils.VertexHelper.t[n2].a(string2) : restance.utils.VertexHelper.j[n2].a(string2)));
        float f4 = 8.0f;
        float f5 = this.getX() + f4;
        float f6 = this.getY() + 12.0f + 1.0f;
        float f7 = this.getX() + this.getWidth() - 8.0f - f3 - f4;
        float f8 = f6 + 3.0f;
        int n4 = restance.utils.ShaderHelper(restance.gui.GuiTheme.b.a(c.LOGO), (int)(restance.gui.GuiTheme.b.a(c.LOGO) * f2));
        int n5 = restance.utils.ShaderHelper(restance.gui.GuiTheme.b.a(c.HEADER), (int)(restance.gui.GuiTheme.b.a(c.HEADER) * f2));
        restance.utils.VertexHelper.b[n3].a(matrixStack, string, (double)f5, (double)(f6 + 2.0f), n5);
        if (bl2) {
            restance.utils.VertexHelper.h[n2].a(matrixStack, string2, (double)f7, (double)f8, n4);
        } else if (bl) {
            restance.utils.VertexHelper.o[n2].a(matrixStack, string2, (double)f7, (double)f8, n4);
        } else if (bl3 || bl4) {
            restance.utils.VertexHelper.t[n2].a(matrixStack, string2, (double)f7, (double)f8, n4);
        } else {
            restance.utils.VertexHelper.j[n2].a(matrixStack, string2, (double)f7, (double)f8, n4);
        }
    }

    private String j() {
        return switch (this.a) {
            case restance.module.ModuleCategory.Combat -> "l";
            case restance.module.ModuleCategory.Movement -> "A";
            case restance.module.ModuleCategory.Visuals -> "o";
            case restance.module.ModuleCategory.Player -> "L";
            case restance.module.ModuleCategory.Miscellaneous -> "e";
            default -> "d";
        };
    }

    private void a(MatrixStack matrixStack, float f2, float f3, float f4, float f5) {
        float f6 = this.getHeight() - 34.5f;
        if (this.db > f6) {
            this.cV = MathHelper.clamp(this.cV, -this.db + f6, 0.0f);
            f5 = MathHelper.clamp(f5, -this.db + f6, 0.0f);
        } else {
            f5 = 0.0f;
            this.cV = 0.0f;
        }
        float f7 = this.getY() + 28.0f;
        float f8 = f7 + this.height - 28.0f;
        f.b(this.getX(), this.getY() + 28.0f, this.getWidth(), this.getHeight() - 28.66f);
        float f9 = 0.0f;
        for (restance.module.ModuleCategory.b.c c2 : this.h) {
            float f10;
            float f11;
            c2.setX(this.getX() + 8.0f);
            c2.setY(Math.round(this.getY() + 30.0f + f9 + f5));
            c2.o(this.getWidth() - 16.0f);
            c2.p(17.0f);
            if (c2.a().getValue() > 0.0f) {
                f11 = (float)c2.a().stream().mapToDouble(a2 -> a2.getHeight() * a2.v()).sum();
                f10 = 16.0f + f11 * c2.a().getValue();
                c2.p(f10);
            }
            if ((f10 = (f11 = c2.getY()) + c2.getHeight()) > f7 && f11 < f8) {
                c2.a(matrixStack, f2, f3, f4);
            }
            f9 += c2.getHeight() + 4.0f;
        }
        this.db = f9;
        f.end();
    }

    @Override
    public void a(float f2, float f3, int n2) {
        if (g.a(f2, f3, this.getX(), this.getY() + 28.0f, this.getWidth(), this.getHeight() - 35.0f)) {
            for (restance.module.ModuleCategory.b.c c2 : this.h) {
                float f4 = c2.getY();
                float f5 = f4 + c2.getHeight();
                if (!(f5 > this.getY() + 28.0f) || !(f4 < this.getY() + 28.0f + this.getHeight() - 35.0f) || !g.a(f2, f3, c2.getX(), c2.getY(), c2.getWidth(), c2.getHeight())) continue;
                c2.a(f2, f3, n2);
            }
        }
    }

    @Override
    public void b(float f2, float f3, int n2) {
        for (restance.module.ModuleCategory.b.c c2 : this.h) {
            c2.b(f2, f3, n2);
        }
    }

    @Override
    public boolean mouseDragged(double d2, double d3, int n2, double d4, double d5) {
        if (g.a((float)d2, (float)d3, this.getX(), this.getY() + 28.0f, this.getWidth(), this.getHeight() - 35.0f)) {
            float f2 = this.getY() + 28.0f;
            float f3 = f2 + this.getHeight() - 28.0f;
            for (restance.module.ModuleCategory.b.c c2 : this.h) {
                float f4 = c2.getY();
                float f5 = f4 + c2.getHeight();
                if (!(f5 > f2) || !(f4 < f3) || !c2.mouseDragged(d2, d3, n2, d4, d5)) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public void a(int n2, int n3, int n4) {
        for (restance.module.ModuleCategory.b.c c2 : this.h) {
            c2.a(n2, n3, n4);
        }
    }

    @Override
    public void a(char c2, int n2) {
        for (restance.module.ModuleCategory.b.c c3 : this.h) {
            c3.a(c2, n2);
        }
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        for (restance.module.ModuleCategory.b.c c2 : this.h) {
            if (!c2.mouseScrolled(d2, d3, d4)) continue;
            return true;
        }
        if (g.a((float)d2, (float)d3, this.getX(), this.getY(), this.getWidth(), this.getHeight())) {
            float f2 = this.getHeight() - 34.5f;
            boolean bl = this.db > f2;
            float f3 = this.cV;
            this.B((float)((double)this.S() + d4 * 20.0));
            this.cV = MathHelper.clamp(this.cV, -this.db + f2, 0.0f);
            return bl && this.cV != f3;
        }
        return false;
    }

    public restance.module.ModuleCategory a() {
        return this.a;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float R() {
        return this.db;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public List<restance.module.ModuleCategory.b.c> g() {
        return this.h;
    }

    public List<restance.module.ModuleCategory.b.c> r() {
        return this.H;
    }

    public restance.utils.AnimationUtils j() {
        return this.Y;
    }

    public float S() {
        return this.cV;
    }

    public void a(restance.module.ModuleCategory a2) {
        this.a = a2;
    }

    public void setX(float f2) {
        this.x = f2;
    }

    public void setY(float f2) {
        this.y = f2;
    }

    public void A(float f2) {
        this.db = f2;
    }

    public void o(float f2) {
        this.width = f2;
    }

    public void p(float f2) {
        this.height = f2;
    }

    public void h(List<restance.module.ModuleCategory.b.c> list) {
        this.h = list;
    }

    public void a(restance.utils.AnimationUtils a2) {
        this.Y = a2;
    }

    public void B(float f2) {
        this.cV = f2;
    }
}

