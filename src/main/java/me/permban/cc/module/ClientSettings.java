/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.screen.ChatScreen;
import restance.events.EventAttackh;
import restance.gui.ClickGui.a.a;
import restance.gui.GuiTheme.b;
import restance.gui.GuiColors;
import restance.utils.RenderState;

public class ClientSettings
implements a {
    public static restance.module.SettingBase$KeyValue cy = new restance.module.SettingBase$KeyValue("Ломание щита", false);
    public static restance.module.SettingBase$KeyValue cz = new restance.module.SettingBase$KeyValue("Просьба о наблюдении", false);
    public static restance.module.SettingBase$KeyValue cA = new restance.module.SettingBase$KeyValue("Пиар варпов", false);
    public static restance.module.SettingBase$KeyValue cB = new restance.module.SettingBase$KeyValue("Состояние модулей/настроек", true);
    public static restance.module.SettingBase$KeyValue cC = new restance.module.SettingBase$KeyValue("Низкая прочность предметов", true);
    public static restance.module.SettingBase$KeyValue cD = new restance.module.SettingBase$KeyValue("Закончились важные зелья", true);
    public static restance.module.SettingBase$KeyValue cu = new restance.module.SettingBase$KeyValue("Прозрачный фон", false);
    private final restance.utils.ChatFormatter o;
    private final restance.utils.AnimationUtils M = new restance.utils.AnimationUtils(0.0f, 10.0f);
    private final restance.utils.RenderHelper2 F = new restance.utils.RenderHelper2();
    private int cJ = 0;
    private boolean br = false;
    private static final Map<restance.module.ModuleCategory, String> B = new HashMap<restance.module.ModuleCategory, String>();
    private static final int cK = -1;
    private static final List<String> E;
    private static final String an = "Нажми, чтобы настроить";

    @Override
    public void h(ah.a a2) {
        MatrixStack matrixStack = a2.a();
        float f2 = this.o.getX();
        float f3 = this.o.getY();
        boolean bl = j.g.currentScreen instanceof ChatScreen;
        boolean bl2 = restance.utils.TitleUtils.bQ();
        if (bl && !this.br) {
            this.cJ = 0;
            this.F.reset();
        }
        this.br = bl;
        boolean bl3 = bl && !bl2;
        this.M.E(bl3 ? 1.0f : 0.0f);
        float f4 = this.M.getValue();
        if (f4 <= 0.01f) {
            this.o.o(0.0f);
            this.o.p(0.0f);
            return;
        }
        if (bl && this.F.a(1000L, true)) {
            this.cJ = (this.cJ + 1) % E.size();
        }
        String string = E.get(this.cJ);
        this.a(matrixStack, f3, string, f4);
    }

    private void a(MatrixStack matrixStack, float f2, String string, float f3) {
        float f4 = 15.0f;
        float f5 = 5.0f;
        float f6 = 6.0f;
        String string2 = an;
        float f7 = restance.utils.VertexHelper.k[12].a(string2);
        float f8 = f6 + f7 + f6;
        float f9 = ((float)g.getMainWindow().getScaledWidth() - f8) / 2.0f;
        int n2 = b.a(c.WINDOW_BG);
        int n3 = (Boolean)cu.get() != false ? restance.utils.MatrixHelper(n2, 0) : restance.utils.GLStateManager(n2, b.a(c.WINDOW_BG) / 255.0f * f3);
        int n4 = restance.utils.GLStateManager(-1, f3);
        e.a(f9, f2, f8, f4, f5, n3);
        float f10 = restance.utils.VertexHelper.k[12].getHeight();
        float f11 = f2 + (f4 - f10) / 2.0f;
        float f12 = f9 + f6;
        float f13 = f11 + 1.0f;
        restance.utils.VertexHelper.k[12].a(matrixStack, string2, (double)f12, (double)f13, n4);
        this.o.o(f8);
        this.o.p(f4);
    }

    public static String b(restance.module.Module b2) {
        restance.module.ModuleCategory a2 = b2.a();
        return B.getOrDefault((Object)a2, "d");
    }

    public j(restance.utils.ChatFormatter a2) {
        this.o = a2;
    }

    static {
        B.put(restance.module.ModuleCategory.Combat, "l");
        B.put(restance.module.ModuleCategory.Movement, "m");
        B.put(restance.module.ModuleCategory.Visuals, "b");
        B.put(restance.module.ModuleCategory.Player, "i");
        B.put(restance.module.ModuleCategory.Miscellaneous, "d");
        E = new ArrayList<String>();
        E.add("l");
        E.add("m");
        E.add("b");
        E.add("i");
        E.add("d");
    }
}

