/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import org.lwjgl.glfw.GLFW;
import restance.gui.GuiColors;
import restance.utils.Tessellator;
import restance.utils.RenderState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiSettings {
    private float x;
    private float y;
    private float width;
    private float height;
    private static final float de = -16.0f;
    private String text = "";
    private boolean focused = false;
    private boolean y = false;
    private boolean G = false;
    private long i = 0L;

    public b(float f2, float f3, float f4, float f5) {
        this.x = f2;
        this.y = f3;
        this.width = f4;
        this.height = f5;
    }

    public void a(MatrixStack matrixStack, float f2) {
        float f3;
        float f4;
        float f5 = this.x;
        float f6 = this.y + -16.0f;
        float f7 = this.width;
        float f8 = this.height;
        int n2 = restance.gui.GuiTheme.b.a(c.LOGO);
        int n3 = a.f(n2, 0.1f);
        int n4 = a.c(n3, restance.gui.GuiTheme.b.a(c.LOGO) / 255.0f * f2);
        e.a(f5, f6, f7 - 5.0f, f8 - 3.0f, 6.0f, n4);
        String string = this.text.isEmpty() && !this.focused ? "Поиск" : this.text;
        float f9 = f5 + 5.0f;
        float f10 = this.width - 10.0f;
        if (!this.text.isEmpty() && restance.utils.VertexHelper.a[15].a(string) > f10) {
            while (restance.utils.VertexHelper.a[15].a(string) > f10 && string.length() > 1) {
                string = string.substring(1);
            }
        }
        if ((f4 = this.text.isEmpty() && !this.focused ? f9 + restance.utils.VertexHelper.a[15].a("Поиск") : f9 + restance.utils.VertexHelper.a[15].a(string)) > (f3 = f5 + f7 - 5.0f)) {
            f4 = f3;
        }
        if (this.y) {
            long l2 = System.currentTimeMillis();
            if (this.i == 0L) {
                this.i = l2;
            }
            float f11 = (float)Math.sin((double)((float)((l2 - this.i) % 1000L) / 500.0f) * Math.PI) * 0.5f + 0.5f;
            float f12 = 4.0f;
            float f13 = f6 + f8 - 8.0f;
            e.a(matrixStack, f4 + 2.0f, f13 - 2.0f, f12, 0.5f, a.f(-1, (int)(f11 * 255.0f * f2)));
        } else {
            this.i = 0L;
        }
        float f14 = f6 + (f8 / 2.0f - 4.0f) - 2.2f;
        restance.utils.VertexHelper.k[14].a(matrixStack, string, (double)(f9 + 1.0f), (double)(f14 + 3.0f), this.text.isEmpty() && !this.focused ? a.e(restance.gui.GuiTheme.b.a(c.TEXT_INACTIVE), restance.gui.GuiTheme.b.a(c.TEXT_INACTIVE) * f2) : a.e(restance.gui.GuiTheme.b.a(c.TEXT), restance.gui.GuiTheme.b.a(c.TEXT) * f2));
    }

    public boolean d(float f2, float f3) {
        float f4 = this.x;
        float f5 = this.y + -16.0f;
        float f6 = this.width;
        float f7 = this.height;
        boolean bl = this.focused;
        boolean bl2 = this.focused = f2 >= f4 && f2 <= f4 + f6 - 1.0f && f3 >= f5 && f3 <= f5 + f7 - 1.0f;
        if (this.focused && !bl) {
            this.y = true;
            this.i = System.currentTimeMillis();
            this.G = false;
        } else if (!this.focused) {
            this.y = false;
            this.G = false;
        }
        return this.focused;
    }

    public void a(char c2) {
        if (this.focused && this.y) {
            if (this.G) {
                this.text = String.valueOf(c2);
                this.G = false;
            } else if (c2 >= ' ' && c2 <= '~' && this.text.length() < 30) {
                this.text = this.text + c2;
            }
        }
    }

    public void a(int n2, int n3, int n4) {
        if (this.focused && this.y) {
            if (n2 == 65 && (n4 & 2) != 0) {
                if (!this.text.isEmpty()) {
                    this.G = true;
                }
                return;
            }
            if (n2 == 67 && (n4 & 2) != 0) {
                if (this.G && !this.text.isEmpty()) {
                    GLFW.glfwSetClipboardString(GLFW.glfwGetCurrentContext(), this.text);
                }
                return;
            }
            if (n2 == 86 && (n4 & 2) != 0) {
                String string = GLFW.glfwGetClipboardString(GLFW.glfwGetCurrentContext());
                if (string != null && !string.isEmpty()) {
                    int n5;
                    if (this.G) {
                        this.text = "";
                        this.G = false;
                    }
                    if ((n5 = 30 - this.text.length()) > 0) {
                        this.text = this.text + string.substring(0, Math.min(n5, string.length()));
                    }
                }
                return;
            }
            if (n2 == 259 && !this.text.isEmpty()) {
                if (this.G) {
                    this.text = "";
                    this.G = false;
                } else {
                    this.text = this.text.substring(0, this.text.length() - 1);
                }
                return;
            }
            if (n2 == 257 || n2 == 256) {
                this.y = false;
                this.focused = false;
                this.G = false;
            }
        }
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public String getText() {
        return this.text;
    }

    public boolean isFocused() {
        return this.focused;
    }

    public boolean isActivated() {
        return this.y;
    }

    public boolean F() {
        return this.G;
    }

    public long b() {
        return this.i;
    }

    public void setX(float f2) {
        this.x = f2;
    }

    public void setY(float f2) {
        this.y = f2;
    }

    public void o(float f2) {
        this.width = f2;
    }

    public void p(float f2) {
        this.height = f2;
    }

    public void setText(String string) {
        this.text = string;
    }

    public void setFocused(boolean bl) {
        this.focused = bl;
    }

    public void v(boolean bl) {
        this.y = bl;
    }

    public void E(boolean bl) {
        this.G = bl;
    }

    public void d(long l2) {
        this.i = l2;
    }
}

