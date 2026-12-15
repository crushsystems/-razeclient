/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.util.InputMappings;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.text.ITextComponent;
import restance.modules.render.Interface;
import restance.gui.GuiSettings;
import restance.gui.GuiColors;
import restance.utils.IClient;
import restance.utils.GlyphData;
import restance.utils.GameUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RenderHelper
extends Screen
implements d {
    private final List<restance.gui.PanelRenderer> G = new ArrayList<restance.gui.PanelRenderer>();
    private final b a;
    private final restance.gui.ScrollElement a;
    private final restance.gui.ScrollableList a;
    private boolean bz = false;
    private boolean bA;
    private boolean bB;
    private restance.utils.AnimationUtils X = new restance.utils.AnimationUtils(0.0f, 10.0f);
    private boolean bC;

    public a(ITextComponent iTextComponent) {
        super(iTextComponent);
        for (restance.module.ModuleCategory a2 : restance.module.ModuleCategory.values()) {
            this.G.add(new restance.gui.PanelRenderer(a2));
        }
        this.G.add(new restance.gui.GuiTheme.b());
        this.G.add(new restance.gui.ModuleRenderer());
        this.a = new b(0.0f, 0.0f, 119.0f, 24.0f);
        this.a = new restance.gui.ScrollElement(this.G);
        this.a = new restance.gui.ScrollableList();
    }

    @Override
    protected void init() {
        super.init();
        this.bC = false;
        this.X.setValue(0.0f);
    }

    @Override
    public void tick() {
        this.bN();
        super.tick();
    }

    @Override
    public void render(MatrixStack matrixStack, int n2, int n3, float f2) {
        this.X.E(this.bC ? 0.0f : 1.0f);
        Vector2f vector2f = e.a(n2, n3);
        n2 = (int)vector2f.getX();
        n3 = (int)vector2f.getY();
        restance.gui.MinecraftAccessor.gameRenderer.setupOverlayRendering(2.0f);
        this.bA = (Boolean)w.b.get();
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (this.a(b2)) continue;
            this.a(b2, g.getMainWindow().getScaledWidth(), g.getMainWindow().getScaledHeight(), (restance.module.ModuleCategory.values().length - 1) * 132, 125.0f, -10.0f, 295.0f);
            b2.a(matrixStack, n2, n3, this.X.getValue());
        }
        this.a.setX(((float)g.getMainWindow().getScaledWidth() - this.a.getWidth()) / 2.0f - 3.0f);
        this.a.setY((float)g.getMainWindow().getScaledHeight() / 2.0f + 150.0f);
        this.a.a(matrixStack, this.X.getValue());
        this.bO();
        this.a(matrixStack, n2, n3);
        this.a.b(matrixStack, n2, n3);
        this.a.b(matrixStack, n2, n3);
        restance.gui.MinecraftAccessor.gameRenderer.setupOverlayRendering();
        if (this.bC && this.X.isDone()) {
            this.closeScreen();
        }
    }

    private void bN() {
        KeyBinding[] keyBindingArray;
        for (KeyBinding keyBinding : keyBindingArray = new KeyBinding[]{restance.gui.MinecraftAccessor.gameSettings.keyBindForward, restance.gui.MinecraftAccessor.gameSettings.keyBindBack, restance.gui.MinecraftAccessor.gameSettings.keyBindLeft, restance.gui.MinecraftAccessor.gameSettings.keyBindRight, restance.gui.MinecraftAccessor.gameSettings.keyBindJump}) {
            int n2 = keyBinding.getDefault().getKeyCode();
            boolean bl = n2 >= 0 && InputMappings.isKeyDown(g.getMainWindow().getHandle(), n2);
            keyBinding.setPressed(bl);
        }
    }

    private boolean a(restance.gui.PanelRenderer b2) {
        return b2 instanceof restance.gui.GuiTheme.b && !this.bA || b2 instanceof restance.gui.ModuleRenderer && !this.bB;
    }

    private void a(restance.gui.PanelRenderer b2, int n2, int n3, float f2, float f3, float f4, float f5) {
        float f6 = (float)n3 / 2.0f - f5 / 2.0f + 0.5f;
        if (b2 instanceof restance.gui.GuiTheme.b) {
            b2.setX(10.0f);
            b2.setY(f6);
            return;
        }
        if (b2 instanceof restance.gui.ModuleRenderer) {
            b2.setX((float)n2 - b2.getWidth() - 10.0f);
            b2.setY(f6);
            return;
        }
        int n4 = restance.module.ModuleCategory.values().length;
        float f7 = (float)n4 * f3 + (float)(n4 - 1) * f4;
        float f8 = (float)n2 / 2.0f - f7 / 2.0f;
        b2.setX(f8 + (float)b2.a().ordinal() * (f3 + f4));
        b2.setY(f6);
    }

    private void a(MatrixStack matrixStack, int n2, int n3) {
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (b2 instanceof restance.gui.GuiTheme.b || b2 instanceof restance.gui.ModuleRenderer) continue;
            float f2 = b2.getY() + 28.0f;
            float f3 = f2 + b2.getHeight() - 28.0f;
            if ((float)n3 < f2 || (float)n3 > f3) continue;
            for (restance.module.ModuleCategory.b.c c2 : b2.g()) {
                float f4;
                float f5;
                if (!g.a(n2, n3, c2.getX(), c2.getY(), c2.getWidth(), c2.getHeight()) || !((f5 = (f4 = c2.getY()) + c2.getHeight()) > f2) || !(f4 < f3)) continue;
                String string = c2.a().getDescription();
                if (string != null && !string.isEmpty()) {
                    float f6;
                    float f7 = f6 = restance.utils.VertexHelper.c[20].a(string);
                    float f8 = ((float)g.getMainWindow().getScaledWidth() - f7) / 2.0f;
                    float f9 = 80.0f;
                    restance.utils.VertexHelper.c[20].a(matrixStack, string, (double)f8, (double)(f9 - 50.0f), restance.gui.GuiTheme.b.a(c.TOOLTIP));
                }
                return;
            }
        }
    }

    private void bO() {
        String string = this.a.getText().toLowerCase();
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (b2 instanceof restance.gui.GuiTheme.b) continue;
            if (string.isEmpty()) {
                b2.h(new ArrayList<restance.module.ModuleCategory.b.c>(b2.r()));
                continue;
            }
            List<restance.module.ModuleCategory.b.c> list = b2.r().stream().filter(c2 -> c2.a().getName().toLowerCase().contains(string)).collect(Collectors.toList());
            b2.h(list);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        Vector2f vector2f = e.a((int)d2, (int)d3);
        d2 = vector2f.getX();
        d3 = vector2f.getY();
        for (restance.gui.PanelRenderer b2 : this.G) {
            boolean bl;
            if (b2 instanceof restance.gui.GuiTheme.b && !this.bA || !g.a((float)d2, (float)d3, b2.getX(), b2.getY(), b2.getWidth(), b2.getHeight()) || !(bl = b2.mouseScrolled(d2, d3, d4))) continue;
            if (this.a.b(b2)) {
                this.a.bR();
            }
            if (this.a.isActive()) {
                this.a.close();
            }
            return true;
        }
        return super.mouseScrolled(d2, d3, d4);
    }

    @Override
    public boolean charTyped(char c2, int n2) {
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (b2 instanceof restance.gui.GuiTheme.b && !this.bA) continue;
            b2.a(c2, n2);
        }
        if (this.a.isFocused()) {
            this.a.a(c2);
            return true;
        }
        return super.charTyped(c2, n2);
    }

    @Override
    public boolean keyPressed(int n2, int n3, int n4) {
        if (this.a.isFocused()) {
            this.a.a(n2, n3, n4);
            return true;
        }
        if (this.a.b(n2)) {
            return true;
        }
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (b2 instanceof restance.gui.GuiTheme.b && !this.bA) continue;
            b2.a(n2, n3, n4);
        }
        if (n2 == 71 && (n4 & 2) != 0) {
            this.bz = true;
            return true;
        }
        if (n2 == 256) {
            this.bC = true;
            this.a.setText("");
            return true;
        }
        return super.keyPressed(n2, n3, n4);
    }

    @Override
    public boolean keyReleased(int n2, int n3, int n4) {
        if (n2 == 71 || n2 == 341 || n2 == 345) {
            this.bz = false;
        }
        return super.keyReleased(n2, n3, n4);
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n2) {
        Object object;
        Vector2f vector2f = e.a((int)d2, (int)d3);
        if (this.a.b((float)(d2 = (double)vector2f.getX()), (float)(d3 = (double)vector2f.getY()), n2)) {
            return true;
        }
        if (this.a.isActive() && this.a.a((float)d2, (float)d3, n2)) {
            return true;
        }
        if (n2 == 2 && (object = this.b((int)d2, (int)d3)) != null) {
            this.a.a((restance.module.ModuleCategory.b.c)object);
            return true;
        }
        object = this.G.iterator();
        while (object.hasNext()) {
            restance.gui.PanelRenderer object2 = (restance.gui.PanelRenderer)object.next();
            if (!(object2 instanceof restance.gui.GuiTheme.b)) continue;
            restance.gui.PanelRenderer b2 = (restance.gui.GuiTheme.b)object2;
            if (!this.bA || !g.a((float)d2, (float)d3, b2.getX(), b2.getY(), b2.getWidth(), b2.getHeight())) continue;
            ((restance.gui.GuiTheme.b)b2).a((float)d2, (float)d3, n2);
            return true;
        }
        if (this.a.d((float)d2, (float)d3)) {
            return true;
        }
        if (n2 == 1 && (object = this.a((int)d2, (int)d3)) != null && ((restance.module.ModuleCategory.b.c)object).a().stream().anyMatch(restance.module.ModuleCategory.b.a::isVisible)) {
            for (restance.gui.PanelRenderer b2 : this.G) {
                if (this.a(b2) || b2 instanceof restance.gui.GuiTheme.b) continue;
                for (restance.module.ModuleCategory.b.c c2 : b2.g()) {
                    if (c2 == object) continue;
                    c2.t(false);
                }
            }
        }
        for (restance.gui.PanelRenderer b3 : this.G) {
            if (this.a(b3)) continue;
            b3.a((float)d2, (float)d3, n2);
        }
        return super.mouseClicked(d2, d3, n2);
    }

    @Override
    public boolean mouseReleased(double d2, double d3, int n2) {
        Vector2f vector2f = e.a((int)d2, (int)d3);
        d2 = (int)vector2f.getX();
        d3 = (int)vector2f.getY();
        for (restance.gui.PanelRenderer b2 : this.G) {
            b2.b((float)d2, (float)d3, n2);
        }
        return super.mouseReleased(d2, d3, n2);
    }

    @Override
    public boolean mouseDragged(double d2, double d3, int n2, double d4, double d5) {
        Vector2f vector2f = e.a((int)d2, (int)d3);
        d2 = (int)vector2f.getX();
        d3 = (int)vector2f.getY();
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (this.a(b2) || !g.a((float)d2, (float)d3, b2.getX(), b2.getY(), b2.getWidth(), b2.getHeight()) || !b2.mouseDragged(d2, d3, n2, d4, d5)) continue;
            return true;
        }
        return super.mouseDragged(d2, d3, n2, d4, d5);
    }

    @Override
    public void onClose() {
        restance.command.Command().a().z("default");
        this.a.bR();
        this.a.close();
        this.a.setText("");
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (!(b2 instanceof restance.gui.GuiTheme.b)) continue;
            ((restance.gui.GuiTheme.b)b2).bY();
        }
        super.onClose();
    }

    private restance.module.ModuleCategory.b.c a(int n2, int n3) {
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (this.a(b2) || b2 instanceof restance.gui.GuiTheme.b) continue;
            float f2 = b2.getY() + 28.0f;
            float f3 = f2 + b2.getHeight() - 35.0f;
            if ((float)n3 < f2 || (float)n3 > f3) continue;
            for (restance.module.ModuleCategory.b.c c2 : b2.g()) {
                float f4;
                float f5;
                if (!g.a(n2, n3, c2.getX(), c2.getY(), c2.getWidth(), c2.getHeight()) || !((f5 = (f4 = c2.getY()) + c2.getHeight()) > f2) || !(f4 < f3)) continue;
                return c2;
            }
        }
        return null;
    }

    private restance.module.ModuleCategory.b.c b(int n2, int n3) {
        for (restance.gui.PanelRenderer b2 : this.G) {
            if (this.a(b2) || b2 instanceof restance.gui.GuiTheme.b) continue;
            float f2 = b2.getY() + 28.0f;
            float f3 = f2 + b2.getHeight() - 35.0f;
            if ((float)n3 < f2 || (float)n3 > f3) continue;
            for (restance.module.ModuleCategory.b.c c2 : b2.g()) {
                float f4;
                float f5;
                if (!g.a(n2, n3, c2.getX(), c2.getY(), c2.getWidth(), 15.0f) || !((f5 = (f4 = c2.getY()) + c2.getHeight()) > f2) || !(f4 < f3)) continue;
                return c2;
            }
        }
        return null;
    }

    public restance.gui.ScrollableList a() {
        return this.a;
    }
}

