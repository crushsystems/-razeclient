/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import java.util.List;
import restance.module.ModuleCategory.b.a;
import restance.module.ModuleCategory.b.a.e;
import restance.module.ModuleCategory.b.a.f;
import restance.module.ModuleCategory.b.c;
import restance.modules.render.Interface;
import restance.utils.GlyphData;

public class ScrollElement {
    private final List<restance.gui.PanelRenderer> Q;

    public b(List<restance.gui.PanelRenderer> list) {
        this.Q = list;
    }

    public void b(MatrixStack matrixStack, int n2, int n3) {
        for (restance.gui.PanelRenderer b2 : this.Q) {
            if (this.a(b2)) continue;
            if (b2 instanceof restance.gui.GuiTheme.b) {
                restance.gui.GuiTheme.b b3 = (restance.gui.GuiTheme.b)b2;
                for (e e2 : b3.u()) {
                    f f2 = e2.a();
                    if (!f2.A() && !f2.d().isAlive()) continue;
                    f2.setX(e2.getX() + 110.0f);
                    f2.setY(e2.getY());
                    f2.a(matrixStack, n2, n3);
                }
                continue;
            }
            for (c c2 : b2.g()) {
                for (a a2 : c2.a()) {
                    e e3;
                    f f3;
                    if (!(a2 instanceof e) || !(f3 = (e3 = (e)a2).a()).A() && !f3.d().isAlive()) continue;
                    f3.setX(e3.getX() + e3.getWidth() - 7.0f);
                    f3.setY(e3.getY() - 3.0f);
                    f3.a(matrixStack, n2, n3);
                }
            }
        }
    }

    public boolean b(float f2, float f3, int n2) {
        Object object;
        restance.gui.GuiTheme.b b2;
        boolean bl = false;
        Object object2 = null;
        for (restance.gui.PanelRenderer b3 : this.Q) {
            if (this.a(b3)) continue;
            if (b3 instanceof restance.gui.GuiTheme.b) {
                b2 = (restance.gui.GuiTheme.b)b3;
                for (e e2 : b2.u()) {
                    object = e2.a();
                    if (!((f)object).A()) continue;
                    bl = true;
                    if (!((f)object).B()) continue;
                    object2 = object;
                }
                continue;
            }
            for (c c2 : b3.g()) {
                for (a a2 : c2.a()) {
                    e e3;
                    f f4;
                    if (!(a2 instanceof e) || !(f4 = (e3 = (e)a2).a()).A()) continue;
                    bl = true;
                    if (!f4.B()) continue;
                    object2 = f4;
                }
            }
        }
        if (object2 != null) {
            ((f)object2).d(f2, f3);
            return true;
        }
        for (restance.gui.PanelRenderer b3 : this.Q) {
            if (this.a(b3)) continue;
            if (b3 instanceof restance.gui.GuiTheme.b) {
                b2 = (restance.gui.GuiTheme.b)b3;
                for (e e4 : b2.u()) {
                    float f5;
                    float f6;
                    object = e4.a();
                    if (((f)object).A()) {
                        f6 = 93.0f + (((f)object).a().u ? 0.0f : -7.0f);
                        f5 = 100.0f + (((f)object).a().u ? 10.0f : -0.0f);
                        if (g.a(f2, f3, ((f)object).getX() + 7.0f, ((f)object).getY(), f6, f5)) {
                            ((f)object).d(f2, f3);
                            return true;
                        }
                    }
                    f6 = e4.getY();
                    f5 = b2.T();
                    float f7 = b2.U();
                    if (!e4.isVisible() || n2 != 0 || b2.a() != null && !b2.a().isCustom() || !g.a(f2, f3, e4.getX() + 2.5f, e4.getY() - 1.5f, e4.getWidth() - 5.5f, e4.getHeight()) || !(f6 < f7) || !(f6 + e4.getHeight() > f5)) continue;
                    for (e e5 : b2.u()) {
                        if (e5 == e4 || !e5.a().A()) continue;
                        e5.a().onClose();
                    }
                    ((f)object).w(!((f)object).A());
                    return true;
                }
                continue;
            }
            for (c c3 : b3.g()) {
                for (a a3 : c3.a()) {
                    float f8;
                    float f9;
                    if (!(a3 instanceof e)) continue;
                    e e6 = (e)a3;
                    f f10 = e6.a();
                    if (f10.A()) {
                        f9 = 93.0f + (f10.a().u ? 0.0f : -7.0f);
                        f8 = 100.0f + (f10.a().u ? 10.0f : -0.0f);
                        if (g.a(f2, f3, f10.getX() + 7.0f, f10.getY() - 2.0f, f9, f8 + 1.0f)) {
                            f10.d(f2, f3);
                            return true;
                        }
                    }
                    f9 = b3.getY() + 28.0f;
                    f8 = b3.getY() + 28.0f + b3.getHeight() - 35.0f;
                    float f11 = e6.getY();
                    if (!e6.isVisible() || n2 != 0 || !c3.isOpen() || !g.a(f2, f3, e6.getX(), e6.getY() - 1.0f, e6.getWidth(), e6.getHeight() - 7.0f) || !(f11 >= f9) || !(f11 + e6.getHeight() <= f8)) continue;
                    for (restance.gui.PanelRenderer b4 : this.Q) {
                        if (this.a(b4)) continue;
                        for (c c4 : b4.g()) {
                            for (a a4 : c4.a()) {
                                e e7;
                                if (!(a4 instanceof e) || (e7 = (e)a4) == e6 || !e7.a().A()) continue;
                                e7.a().onClose();
                            }
                        }
                    }
                    f10.w(!f10.A());
                    return true;
                }
            }
        }
        if (bl && (n2 == 1 || n2 == 2)) {
            this.bR();
            return true;
        }
        if (bl && n2 == 0) {
            this.bR();
            return true;
        }
        return false;
    }

    public void bR() {
        for (restance.gui.PanelRenderer b2 : this.Q) {
            if (this.a(b2)) continue;
            if (b2 instanceof restance.gui.GuiTheme.b) {
                restance.gui.GuiTheme.b b3 = (restance.gui.GuiTheme.b)b2;
                for (e e2 : b3.u()) {
                    f f2 = e2.a();
                    if (!f2.A()) continue;
                    f2.onClose();
                }
                continue;
            }
            for (c c2 : b2.g()) {
                for (a a2 : c2.a()) {
                    e e3;
                    f f3;
                    if (!(a2 instanceof e) || !(f3 = (e3 = (e)a2).a()).A()) continue;
                    f3.onClose();
                }
            }
        }
    }

    public boolean b(restance.gui.PanelRenderer b2) {
        if (b2 instanceof restance.gui.GuiTheme.b) {
            restance.gui.GuiTheme.b b3 = (restance.gui.GuiTheme.b)b2;
            for (e e2 : b3.u()) {
                if (!e2.a().A()) continue;
                return true;
            }
        } else {
            for (c c2 : b2.g()) {
                for (a a2 : c2.a()) {
                    e e3;
                    if (!(a2 instanceof e) || !(e3 = (e)a2).a().A()) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private boolean a(restance.gui.PanelRenderer b2) {
        return b2 instanceof restance.gui.GuiTheme.b && (Boolean)w.b.get() == false;
    }
}

