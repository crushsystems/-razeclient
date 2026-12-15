/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import restance.module.ModuleCategory.b.a.b;
import restance.module.ModuleCategory.b.c;
import restance.utils.IClient;

public class ScrollableList
implements d {
    private restance.gui.GuiConfig a;
    private restance.module.ModuleCategory.b.a b;

    public void b(MatrixStack matrixStack, int n2, int n3) {
        if (this.a != null && this.b != null) {
            this.a.f(this.b.getX() + this.b.getWidth(), this.b.getY() + 4.0f);
            this.a.render(matrixStack);
            if (this.a.bE && this.a.isClosed()) {
                this.a = null;
                this.b = null;
            }
        }
    }

    public boolean a(float f2, float f3, int n2) {
        if (this.a != null) {
            return this.a.a(f2, f3, n2);
        }
        return false;
    }

    public boolean b(int n2) {
        if (this.a != null) {
            this.a.w(n2);
            return true;
        }
        return false;
    }

    public void close() {
        if (this.a != null) {
            this.a.bE = true;
        }
    }

    public boolean isActive() {
        return this.a != null && this.b != null && !this.a.isClosed();
    }

    public void a(c c2) {
        if (c2 == null) {
            return;
        }
        c2.u(true);
        if (this.a != null && this.b == c2) {
            this.a.bE = false;
            return;
        }
        this.b = c2;
        this.a = new restance.gui.GuiConfig(this.b);
    }

    public void a(b b2) {
        if (b2 == null) {
            return;
        }
        b2.u(true);
        if (this.a != null && this.b == b2) {
            this.a.bE = false;
            return;
        }
        this.b = b2;
        this.a = new restance.gui.GuiConfig(this.b);
    }
}

