/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.util.ResourceLocation;
import restance.module.ModuleCategory.b.a.b;
import restance.module.ModuleCategory.b.c;
import restance.module.Module;
import restance.utils.IClient;
import restance.utils.GlyphData;
import restance.utils.RenderState;

public class GuiConfig
implements d {
    private final restance.module.ModuleCategory.b.a a;
    private final restance.utils.AnimationUtils Z = new restance.utils.AnimationUtils(0.0f, 6.0f, restance.utils.EasingFunction.e);
    private final restance.utils.AnimationUtils aa = new restance.utils.AnimationUtils(0.0f, 6.0f, restance.utils.EasingFunction.b);
    private final restance.utils.AnimationUtils ab = new restance.utils.AnimationUtils(0.0f, 5.0f, restance.utils.EasingFunction.b);
    private final restance.utils.AnimationUtils ac = new restance.utils.AnimationUtils(0.0f, 10.0f, restance.utils.EasingFunction.b);
    private final restance.utils.AnimationUtils ad = new restance.utils.AnimationUtils(0.0f, 10.0f, restance.utils.EasingFunction.b);
    private float x;
    private float y;
    private final float dc = 70.0f;
    private final float dd = 18.0f;
    private boolean bD = false;
    public boolean bE = false;

    public a(restance.module.ModuleCategory.b.a a2) {
        this.a = a2;
        this.x = a2.getX() + a2.getWidth();
        this.y = a2.getY() + 4.0f;
        boolean bl = a2 instanceof c ? ((c)a2).a().u() : ((b)a2).a().u();
        this.aa.setValue(bl ? 0.0f : 1.0f);
    }

    public void render(MatrixStack matrixStack) {
        b.a a2 = this.a instanceof c ? ((c)this.a).a().a() : ((b)this.a).a().a();
        this.ab.setSpeed(5.0f);
        this.ab.a(restance.utils.EasingFunction.b);
        this.ab.E(a2 == Module$BindMode.HOLD ? 1.0f : 0.0f);
        float f2 = this.ab.getValue();
        if (this.bE && (double)this.Z.getValue() <= 0.01) {
            if (this.a instanceof c) {
                ((c)this.a).u(false);
            } else {
                ((b)this.a).u(false);
            }
            this.bE = false;
            this.bD = false;
        }
        this.Z.setSpeed(6.0f);
        this.Z.a(restance.utils.EasingFunction.e);
        this.Z.E(this.bE ? 0.0f : ((this.a instanceof c ? ((c)this.a).z() : ((b)this.a).z()) ? 1.0f : 0.0f));
        if (this.Z.getValue() <= 0.0f) {
            return;
        }
        e.b(this.x + 35.0f, this.y + 9.0f, this.Z.getValue());
        int n2 = restance.gui.GuiTheme.b.a(restance.gui.GuiColors.LOGO);
        int n3 = restance.utils.MatrixHelper(n2, 0.1f);
        int n4 = restance.utils.GLStateManager(n3, restance.gui.GuiTheme.b.a(restance.gui.GuiColors.LOGO) / 255.0f * this.Z.getValue());
        e.a(this.x, this.y, 70.0f, 18.0f, 5.0f, n4);
        restance.utils.VertexHelper.b[14].a(matrixStack, "Бинд", (double)(this.x + 5.0f), (double)(this.y + 7.0f), restance.gui.GuiTheme.b.a(restance.gui.GuiColors.TEXT));
        float f3 = (float)restance.gui.GuiConfig.g.mouseHelper.getMouseX() * (float)g.getMainWindow().getScaledWidth() / (float)g.getMainWindow().getWidth();
        float f4 = (float)restance.gui.GuiConfig.g.mouseHelper.getMouseY() * (float)g.getMainWindow().getScaledHeight() / (float)g.getMainWindow().getHeight();
        boolean bl = g.a(f3, f4, this.x + 23.5f, this.y + 4.0f, 9.0f, 8.0f);
        this.ac.setSpeed(10.0f);
        this.ac.a(restance.utils.EasingFunction.b);
        float f5 = this.ad.getValue();
        if (bl && f5 <= 0.0f) {
            this.ac.E(1.0f);
        } else {
            this.ac.E(0.0f);
        }
        float f6 = this.ac.getValue();
        boolean bl2 = this.a instanceof c ? ((c)this.a).a().u() : ((b)this.a).a().u();
        this.aa.setSpeed(6.0f);
        this.aa.a(restance.utils.EasingFunction.b);
        this.aa.E(bl2 ? 0.0f : 1.0f);
        float f7 = this.aa.getValue();
        int n5 = restance.utils.GLStateManager(restance.gui.GuiTheme.b.a(restance.gui.GuiColors.INDICATOR_INACTIVE), restance.gui.GuiTheme.b.a(restance.gui.GuiColors.INDICATOR), f7);
        boolean bl3 = g.a(f3, f4, this.x + 34.0f, this.y + 5.0f, 8.0f, 8.0f);
        this.ad.setSpeed(10.0f);
        this.ad.a(restance.utils.EasingFunction.b);
        if (bl3 && f6 <= 0.0f) {
            this.ad.E(1.0f);
        } else {
            this.ad.E(0.0f);
        }
        float f8 = this.ad.getValue();
        if (f8 > 0.0f) {
            float f9 = restance.utils.VertexHelper.b[12].a("Сбросить") + 4.0f;
            e.a(this.x + 33.0f, this.y - 4.5f, f9, 9.0f, 1.0f, restance.gui.GuiTheme.b.a(restance.gui.GuiColors.TOOLTIP_BG), f8);
            int n6 = restance.gui.GuiTheme.b.a(restance.gui.GuiColors.TEXT);
            int n7 = restance.utils.MatrixHelper(n6, (int)(f8 * 255.0f));
            restance.utils.VertexHelper.b[12].a(matrixStack, "Сбросить", (double)(this.x + 35.0f), (double)(this.y - 1.0f), n7);
        }
        e.a(new ResourceLocation("Restance/icons/gui/bin.png"), this.x + 30.0f, this.y + 5.0f, 8.0f, 8.0f, restance.gui.GuiTheme.b.a(restance.gui.GuiColors.INDICATOR));
        int n8 = this.a instanceof c ? ((c)this.a).a().l() : ((b)this.a).a().l();
        e.a(this.x + 43.0f, this.y + 4.0f, 23.0f, 10.0f, 3.0f, restance.gui.GuiTheme.b.a(restance.gui.GuiColors.BUTTON));
        float f10 = this.x + 42.5f + (23.0f - restance.utils.VertexHelper.b[12].a(this.bD ? "..." : (n8 == -100 ? "Нету" : restance.utils.KeyBindUtils.getKey(n8)))) / 2.0f;
        float f11 = this.y + 4.0f + (10.0f - restance.utils.VertexHelper.b[12].getHeight()) / 2.0f + 1.0f;
        restance.utils.VertexHelper.k[12].a(matrixStack, this.bD ? "..." : (n8 == -100 ? "Нету" : restance.utils.KeyBindUtils.getKey(n8)), (double)(f10 + 0.5f), (double)f11, restance.gui.GuiTheme.b.a(restance.gui.GuiColors.TEXT));
        int n9 = restance.gui.GuiTheme.b.a(restance.gui.GuiColors.BUTTON_INACTIVE);
        int n10 = restance.gui.GuiTheme.b.a(restance.gui.GuiColors.BUTTON);
        int n11 = restance.utils.GLStateManager(n9, n10, f2);
        float f12 = this.x + 3.5f + (30.0f - restance.utils.VertexHelper.b[12].a("Toggle")) / 2.0f;
        float f13 = this.y + 16.0f + (10.0f - restance.utils.VertexHelper.b[12].getHeight()) / 2.0f + 1.0f;
        int n12 = restance.gui.GuiTheme.b.a(restance.gui.GuiColors.TEXT_INACTIVE);
        int n13 = restance.gui.GuiTheme.b.a(restance.gui.GuiColors.TEXT);
        int n14 = restance.utils.GLStateManager(n12, n13, f2);
        int n15 = restance.utils.GLStateManager(n10, n9, f2);
        float f14 = this.x + 35.5f + (30.0f - restance.utils.VertexHelper.b[12].a("Hold")) / 2.0f;
        float f15 = this.y + 16.0f + (10.0f - restance.utils.VertexHelper.b[12].getHeight()) / 2.0f + 1.0f;
        int n16 = restance.utils.GLStateManager(n13, n12, f2);
        e.cZ();
        if (this.bD) {
            e.a(new ResourceLocation("Restance/icons/mainmenu/black_background.png"), 0.0f, 0.0f, (float)g.getMainWindow().getScaledWidth(), (float)g.getMainWindow().getScaledHeight(), restance.utils.MatrixHelper(-1, 160));
            restance.utils.VertexHelper.b[30].a(matrixStack, "Нажмите на любую кнопку", (double)(((float)g.getMainWindow().getScaledWidth() - restance.utils.VertexHelper.b[32].a("Нажмите на любую кнопку")) / 2.0f), (double)(((float)g.getMainWindow().getScaledHeight() - restance.utils.VertexHelper.b[32].getHeight()) / 2.0f - 4.0f), -1);
        }
    }

    public boolean a(float f2, float f3, int n2) {
        boolean bl;
        boolean bl2 = bl = this.a instanceof c ? ((c)this.a).z() : ((b)this.a).z();
        if (!bl || (double)this.Z.getValue() < 0.1) {
            return false;
        }
        if (this.bD) {
            if (g.a(f2, f3, this.x + 34.0f, this.y + 5.0f, 8.0f, 8.0f) && n2 == 0) {
                if (this.a instanceof c) {
                    ((c)this.a).a().o(-100);
                } else {
                    ((b)this.a).a().o(-100);
                }
                this.bD = false;
                return true;
            }
            if (g.a(f2, f3, this.x + 43.0f, this.y + 4.0f, 23.0f, 10.0f) && n2 == 0) {
                this.bD = false;
                return true;
            }
            if (n2 == 0 || n2 == 1) {
                return true;
            }
            if (n2 >= 1) {
                if (this.a instanceof c) {
                    ((c)this.a).a().o(n2);
                } else {
                    ((b)this.a).a().o(n2);
                }
                this.bD = false;
                return true;
            }
            return true;
        }
        if (g.a(f2, f3, this.x, this.y, 70.0f, 18.0f)) {
            if (g.a(f2, f3, this.x + 43.0f, this.y + 4.0f, 23.0f, 10.0f) && n2 == 0) {
                this.bD = true;
                return true;
            }
            if (g.a(f2, f3, this.x + 34.0f, this.y + 5.0f, 8.0f, 8.0f) && n2 == 0) {
                if (this.a instanceof c) {
                    ((c)this.a).a().o(-100);
                } else {
                    ((b)this.a).a().o(-100);
                }
                return true;
            }
            return true;
        }
        this.bE = true;
        return true;
    }

    public void w(int n2) {
        if (this.bD) {
            if (n2 == 256 || n2 == 261) {
                if (this.a instanceof c) {
                    ((c)this.a).a().o(-100);
                } else if (this.a instanceof b) {
                    ((b)this.a).a().o(-100);
                }
            } else if (n2 != -1 && n2 != 0 && n2 != 1) {
                if (this.a instanceof c) {
                    ((c)this.a).a().o(n2);
                } else if (this.a instanceof b) {
                    ((b)this.a).a().o(n2);
                }
            }
            this.bD = false;
        } else if (n2 == 256) {
            this.bE = true;
        }
    }

    public void f(float f2, float f3) {
        float f4 = this.a instanceof b ? -4.0f : 0.0f;
        this.x = f2;
        this.y = f3 + f4;
    }

    public boolean isClosed() {
        return this.Z.getValue() <= 0.01f;
    }

    public restance.module.ModuleCategory.b.a a() {
        return this.a;
    }
}

