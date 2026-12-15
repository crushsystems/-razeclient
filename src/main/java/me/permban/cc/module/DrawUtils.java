/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.adl.nativeprotect.Native;
import com.mojang.blaze3d.matrix.MatrixStack;
import java.lang.constant.Constable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Vector4f;
import net.minecraft.util.text.StringTextComponent;
import org.lwjgl.glfw.GLFW;
import restance.utils.EasingFunction;
import restance.utils.CircleRenderer;
import restance.utils.Tessellator;
import restance.utils.RenderState;
import restance.utils.GLHelper;

public class DrawUtils
extends Screen {
    private boolean bI = false;
    private boolean bJ = false;
    private float dy;
    private float dz;
    private final float dA = 8.0f;
    private final float dB = 8.0f;
    private String l = "";
    private String aD = "";
    private boolean bK = false;
    private boolean bL = false;
    private boolean G = false;
    private boolean bM = false;
    private long aw = 0L;
    private final Map<String, Long> S = new LinkedHashMap<String, Long>();
    private final Map<String, ResourceLocation> T = new HashMap<String, ResourceLocation>();
    private final Map<String, Boolean> U = new HashMap<String, Boolean>();
    private String aE = null;
    private static final ResourceLocation u = new ResourceLocation("minecraft:textures/entity/steve.png");
    private final SimpleDateFormat a = new SimpleDateFormat("dd.MM.yyyy HH:mm");
    private static final int cU = 16;
    private float cV = 0.0f;
    private float ds = 0.0f;
    private float db = 0.0f;
    private final restance.utils.AnimationUtils ai = new restance.utils.AnimationUtils(0.0f, 7.0f, c.m);
    private static float dC = 0.0f;
    private final restance.utils.MessageBuilder b = new restance.utils.MessageBuilder();

    public DrawUtils() {
        super(new StringTextComponent("Аккаунты"));
        this.cg();
        this.cV = dC;
        this.ds = dC;
        this.ai.setValue(dC);
    }

    @Native
    private void cf() {
        int n2 = this.S.size();
        int n3 = (int)Math.ceil((double)n2 / 2.0);
        float f2 = 64.0f;
        float f3 = 10.0f;
        float f4 = (float)n3 * (f2 + f3);
        float f5 = 222.0f;
        float f6 = Math.min(0.0f, -f4 + f5);
        dC = this.cV = MathHelper.clamp(f6, -f4 + f5, 0.0f);
    }

    private void cg() {
        if (this.b.getData() == null) {
            this.b.init();
        }
        this.S.clear();
        this.S.putAll(this.b.e());
        this.U.clear();
        this.U.putAll(this.b.f());
        this.aE = this.b.n();
        this.ci();
    }

    private void ch() {
        for (Map.Entry<String, Long> entry : this.S.entrySet()) {
            if (this.b.e().containsKey(entry.getKey())) continue;
            this.b.k(entry.getKey());
        }
        for (Map.Entry<String, Constable> entry : this.U.entrySet()) {
            this.b.a(entry.getKey(), (Boolean)entry.getValue());
        }
        if (this.aE != null) {
            this.b.q(this.aE);
        } else {
            this.b.q(null);
        }
    }

    @Native
    private void ci() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.S.entrySet().stream().filter(entry -> this.U.getOrDefault(entry.getKey(), false)).forEach(entry -> linkedHashMap.put((String)entry.getKey(), (Long)entry.getValue()));
        this.S.entrySet().stream().filter(entry -> this.U.getOrDefault(entry.getKey(), false) == false).forEach(entry -> linkedHashMap.put((String)entry.getKey(), (Long)entry.getValue()));
        this.S.clear();
        this.S.putAll(linkedHashMap);
        this.ch();
    }

    @Override
    @Native
    public void render(MatrixStack matrixStack, int n2, int n3, float f2) {
        int n4 = (int)restance.utils.IClient.g.getMainWindow().getGuiScaleFactor();
        restance.utils.IClient.g.gameRenderer.setupOverlayRendering(2.0f);
        float f3 = (float)n4 / 2.0f;
        int n5 = (int)((float)n2 * f3);
        int n6 = (int)((float)n3 * f3);
        this.b(n5, n6);
        this.c(matrixStack, n5, n6);
        this.d(matrixStack, n5, n6);
        this.e(matrixStack, n5, n6);
        this.f(matrixStack, n5, n6);
        this.h(matrixStack, n5, n6);
        this.g(matrixStack, n5, n6);
        super.render(matrixStack, n5, n6, f2);
        restance.utils.IClient.g.gameRenderer.setupOverlayRendering();
    }

    @Native
    private void b(int n2, int n3) {
        int n4 = restance.utils.IClient.g.getMainWindow().getScaledWidth();
        int n5 = restance.utils.IClient.g.getMainWindow().getScaledHeight();
        int n6 = (int)((float)n4 * 1.05f);
        int n7 = (int)((float)n5 * 1.05f);
        float f2 = (float)n2 / (float)n4 * 2.0f - 1.0f;
        float f3 = (float)n3 / (float)n5 * 2.0f - 1.0f;
        float f4 = (float)(n6 - n4) / 2.0f;
        float f5 = (float)(n7 - n5) / 2.0f;
        float f6 = MathHelper.clamp(f2 * 3.0f, -f4, f4);
        float f7 = MathHelper.clamp(f3 * 3.0f, -f5, f5);
        e.a(new ResourceLocation("Restance/icons/mainmenu/background.png"), f6 - (float)(n6 - n4) / 2.0f, f7 - (float)(n7 - n5) / 2.0f, (float)n6, (float)n7, -1);
        float f8 = 2.0f;
        float f9 = MathHelper.clamp(f2 * f8, -f4, f4);
        float f10 = MathHelper.clamp(f3 * f8, -f5, f5);
        e.a(new ResourceLocation("Restance/icons/mainmenu/black_background.png"), f9 - (float)(n6 - n4) / 2.0f, f10 - (float)(n7 - n5) / 2.0f, (float)n6, (float)n7, restance.utils.MatrixHelper(-1, 200));
        float f11 = MathHelper.clamp(f2 * f8, -f4, f4);
        float f12 = MathHelper.clamp(f3 * f8, -f5, f5);
        e.a(new ResourceLocation("Restance/icons/mainmenu/blue_background.png"), f11 - (float)(n6 - n4) / 2.0f, f12 - (float)(n7 - n5) / 2.0f, (float)n6, (float)n7, -1);
    }

    @Native
    private void c(MatrixStack matrixStack, int n2, int n3) {
        float f2 = (float)(restance.utils.IClient.g.getMainWindow().getScaledWidth() - 172) / 2.0f;
        float f3 = 4.0f;
        float f4 = 172.0f;
        float f5 = 24.0f;
        boolean bl = (float)n2 >= f2 && (float)n2 <= f2 + f4 && (float)n3 >= f3 && (float)n3 <= f3 + f5;
        e.a(f2, f3, f4, f5, 4.0f, bl ? restance.utils.BufferBuilder(33, 33, 33) : restance.utils.BufferBuilder(22, 22, 22));
        String string = this.l.isEmpty() && !this.bK ? "Search" : this.l;
        int n4 = this.l.isEmpty() && !this.bK ? restance.utils.GLStateManager(120, 120, 120, 255) : -1;
        restance.utils.VertexHelper.b[17].a(matrixStack, string, (double)(f2 + 5.0f), (double)(f3 + (f5 - restance.utils.VertexHelper.b[17].getHeight()) / 2.0f), n4);
        if (this.bK) {
            boolean bl2;
            long l2 = System.currentTimeMillis();
            if (this.aw == 0L) {
                this.aw = l2;
            }
            boolean bl3 = bl2 = (l2 - this.aw) % 1000L < 500L;
            if (bl2) {
                float f6 = restance.utils.VertexHelper.b[17].a(this.l);
                e.a(matrixStack, f2 + 5.0f + f6, f3 + f5 - 8.0f, 5.0f, 0.5f, -1);
            }
        } else {
            this.G = false;
        }
    }

    @Native
    private void d(MatrixStack matrixStack, int n2, int n3) {
        float f2 = restance.utils.IClient.g.getMainWindow().getScaledWidth();
        float f3 = restance.utils.IClient.g.getMainWindow().getScaledHeight();
        float f4 = (f2 - 380.0f) / 2.0f;
        float f5 = (f3 - 232.0f) / 2.0f;
        e.a(f4, f5 + 35.0f, 380.0f, 232.0f, 8.0f, restance.utils.BufferBuilder(9, 9, 9), restance.utils.BufferBuilder(8, 8, 8), restance.utils.BufferBuilder(31, 31, 31), restance.utils.BufferBuilder(12, 12, 12), 1.0f);
        restance.utils.VertexHelper.c[28].a(matrixStack, "Аккаунты", (double)(f4 + 190.0f - restance.utils.VertexHelper.c[28].a("Аккаунты") / 2.0f), (double)f5, -1);
        String string = this.aE == null ? "Нажмите на любой, для входа в аккаунт" : "Нажмите на любой, для входа в аккаунт (Текущий: " + this.aE + ")";
        restance.utils.VertexHelper.b[18].a(matrixStack, string, (double)(f4 + 190.0f - restance.utils.VertexHelper.b[18].a(string) / 2.0f), (double)(f5 + restance.utils.VertexHelper.c[28].getHeight() + 9.0f), restance.utils.GLStateManager(255, 255, 255, 120));
        this.ai.setSpeed(1.2f);
        this.ai.E(this.cV);
        this.ds = this.ai.getValue();
        ArrayList<Map.Entry<String, Long>> arrayList = new ArrayList<Map.Entry<String, Long>>();
        for (Map.Entry<String, Long> entry : this.S.entrySet()) {
            if (!this.bI && !this.l.isEmpty() && !entry.getKey().toLowerCase().contains(this.l.toLowerCase())) continue;
            arrayList.add(entry);
        }
        int n4 = arrayList.size();
        int n5 = (int)Math.ceil((double)n4 / 2.0);
        float f6 = 64.0f;
        float f7 = 10.0f;
        this.db = (float)n5 * (f6 + f7);
        float f8 = 222.0f;
        if (this.db > f8) {
            this.cV = MathHelper.clamp(this.cV, -this.db + f8, 0.0f);
            this.ds = MathHelper.clamp(this.ds, -this.db + f8, 0.0f);
        } else {
            this.ds = 0.0f;
            this.cV = 0.0f;
        }
        f.b(f4, f5 + 35.0f, 380.0, 232.0);
        float f9 = f4 + 10.0f;
        float f10 = f5 + 45.0f;
        int n6 = 0;
        int n7 = 0;
        for (Map.Entry entry : arrayList) {
            String string2 = (String)entry.getKey();
            long l2 = (Long)entry.getValue();
            float f11 = 170.0f;
            float f12 = 20.0f;
            float f13 = f9 + (float)n7 * (f11 + f12);
            float f14 = f10 + (float)n6 * (64.0f + f12 - 10.0f) + this.ds;
            String string3 = this.a.format(new Date(l2));
            e.a(f13, f14, f11, 64.0f, 10.0f, restance.utils.BufferBuilder(22, 22, 22));
            e.a(f13 + 124.0f, f14, 46.0f, 18.0f, new Vector4f(0.0f, 7.0f, 7.0f, 0.0f), restance.utils.BufferBuilder(37, 138, 238));
            float f15 = f13 + 132.5f;
            float f16 = f14 + 5.5f;
            float f17 = 7.0f;
            float f18 = 7.0f;
            boolean bl = (double)n2 >= (double)f15 && (double)n2 <= (double)(f15 + f17) && (double)n3 >= (double)f16 && (double)n3 <= (double)(f16 + f18);
            int n8 = bl ? restance.utils.BufferBuilder(134, 201, 244) : -1;
            e.a(new ResourceLocation("Restance/icons/alts/close.png"), f15, f16, f17, f18, n8);
            float f19 = f13 + 144.0f;
            float f20 = f14 + 5.0f;
            float f21 = 8.0f;
            float f22 = 8.0f;
            boolean bl2 = (double)n2 >= (double)f19 && (double)n2 <= (double)(f19 + f21) && (double)n3 >= (double)f20 && (double)n3 <= (double)(f20 + f22);
            int n9 = bl2 ? restance.utils.BufferBuilder(134, 201, 244) : -1;
            e.a(new ResourceLocation("Restance/icons/alts/copy.png"), f19, f20, f21, f22, n9);
            float f23 = f13 + 156.0f;
            float f24 = f14 + 5.0f;
            float f25 = 9.0f;
            float f26 = 9.0f;
            boolean bl3 = (double)n2 >= (double)f23 && (double)n2 <= (double)(f23 + f25) && (double)n3 >= (double)(f24 - 3.0f) && (double)n3 <= (double)(f24 - 3.0f + f26);
            boolean bl4 = this.U.getOrDefault(string2, false);
            int n10 = bl4 ? restance.utils.BufferBuilder(255, 255, 0) : (bl3 ? restance.utils.BufferBuilder(134, 201, 244) : -1);
            e.a(new ResourceLocation("Restance/icons/alts/star.png"), f23 + 1.0f, f24, 7.5f, 7.5f, n10);
            e.a(this.b(string2), null, f13 + 8.0f, f14 + 8.0f, 48.0f, 48.0f, 10.0f, 1.0f);
            restance.utils.VertexHelper.b[16].a(matrixStack, string2, (double)(f13 + 61.0f), (double)(f14 + 23.0f), restance.utils.GLStateManager(255, 255, 255, 200));
            restance.utils.VertexHelper.b[14].a(matrixStack, "Дата создания", (double)(f13 + 61.0f), (double)(f14 + 32.0f), restance.utils.GLStateManager(255, 255, 255, 120));
            restance.utils.VertexHelper.b[14].a(matrixStack, string3, (double)(f13 + 61.0f), (double)(f14 + 40.0f), restance.utils.GLStateManager(255, 255, 255, 120));
            ++n7;
            if (!(f13 + f11 + f12 > f4 + 380.0f - 10.0f)) continue;
            n7 = 0;
            ++n6;
        }
        this.db = (int)Math.ceil((double)arrayList.size() / 2.0) * 74;
        f.end();
    }

    @Native
    private void e(MatrixStack matrixStack, int n2, int n3) {
        float f2 = (float)(restance.utils.IClient.g.getMainWindow().getScaledWidth() - 380) / 2.0f;
        float f3 = (float)(restance.utils.IClient.g.getMainWindow().getScaledHeight() - 230) / 2.0f;
        float f4 = 13.0f;
        float f5 = 84.0f;
        float f6 = 26.0f;
        float f7 = f5 * 4.0f + f4 * 3.0f;
        float f8 = f2 + (380.0f - f7) / 2.0f;
        float f9 = f3 + 35.0f + 230.0f + 10.0f;
        String[] stringArray = new String[]{"Добавить", "Очистить", "Рандомный", "Закрыть"};
        for (int i2 = 0; i2 < 4; ++i2) {
            float f10 = f8 + (float)i2 * (f5 + f4);
            boolean bl = (float)n2 >= f10 && (float)n2 <= f10 + f5 && (float)n3 >= f9 && (float)n3 <= f9 + f6;
            int n4 = bl ? restance.utils.GLStateManager(255, 255, 255, 200) : restance.utils.GLStateManager(255, 255, 255, 120);
            e.a(f10, f9, f5, f6, 6.0f, restance.utils.BufferBuilder(9, 9, 9), restance.utils.BufferBuilder(8, 8, 8), restance.utils.BufferBuilder(31, 31, 31), restance.utils.BufferBuilder(12, 12, 12), 1.0f);
            restance.utils.VertexHelper.b[26].a(matrixStack, stringArray[i2], (double)(f10 + (f5 - restance.utils.VertexHelper.b[26].a(stringArray[i2])) / 2.0f), (double)(f9 + (f6 - restance.utils.VertexHelper.b[26].getHeight()) / 2.0f - 1.5f), n4);
        }
    }

    @Native
    private void f(MatrixStack matrixStack, int n2, int n3) {
        float f2;
        if (!this.bI) {
            return;
        }
        float f3 = 180.0f;
        float f4 = 90.0f;
        float f5 = ((float)restance.utils.IClient.g.getMainWindow().getScaledWidth() - f3) / 2.0f;
        float f6 = ((float)restance.utils.IClient.g.getMainWindow().getScaledHeight() - f4) / 2.0f;
        e.a(new ResourceLocation("Restance/icons/mainmenu/black_background.png"), 0.0f, 0.0f, (float)restance.utils.IClient.g.getMainWindow().getScaledWidth(), (float)restance.utils.IClient.g.getMainWindow().getScaledHeight(), restance.utils.MatrixHelper(-1, 240));
        e.a(f5, f6 + 35.0f, f3, f4, 8.0f, restance.utils.BufferBuilder(11, 11, 11), restance.utils.BufferBuilder(10, 10, 10), restance.utils.BufferBuilder(31, 31, 32), restance.utils.BufferBuilder(12, 12, 12), 1.0f);
        restance.utils.VertexHelper.a[21].a(matrixStack, "Напишите желаемый ник", (double)(f5 + (f3 - restance.utils.VertexHelper.a[21].a("Напишите желаемый ник")) / 2.0f), (double)(f6 + 49.5f), -1);
        float f7 = f5 + 4.0f;
        float f8 = f6 + 66.5f;
        float f9 = 172.0f;
        float f10 = 24.0f;
        boolean bl = (float)n2 >= f7 && (float)n2 <= f7 + f9 && (float)n3 >= f8 && (float)n3 <= f8 + f10;
        e.a(f7, f8, f9, f10, 4.0f, bl ? restance.utils.BufferBuilder(33, 33, 33) : restance.utils.BufferBuilder(22, 22, 22));
        String string = this.aD.isEmpty() && !this.bL ? "Никнейм" : this.aD;
        int n4 = this.aD.isEmpty() && !this.bL ? restance.utils.GLStateManager(255, 255, 255, 120) : -1;
        restance.utils.VertexHelper.b[17].a(matrixStack, string, (double)(f7 + 5.0f), (double)(f8 + 9.5f), n4);
        if (this.bL) {
            boolean bl2;
            long l2 = System.currentTimeMillis();
            if (this.aw == 0L) {
                this.aw = l2;
            }
            boolean bl3 = bl2 = (l2 - this.aw) % 1000L < 500L;
            if (bl2) {
                f2 = restance.utils.VertexHelper.b[17].a(this.aD);
                e.a(matrixStack, f7 + 5.0f + f2, f8 + 15.0f, 5.0f, 0.5f, -1);
            }
        } else {
            this.bM = false;
        }
        this.dy = f5 + f3 - 8.0f - 7.0f;
        this.dz = f6 + 41.0f;
        e.a(new ResourceLocation("Restance/icons/alts/close.png"), this.dy, this.dz, 8.0f, 8.0f, -1);
        float f11 = 120.0f;
        float f12 = 22.0f;
        float f13 = f5 + (f3 - f11) / 2.0f;
        f2 = f6 + 97.5f;
        boolean bl4 = (float)n2 >= f13 && (float)n2 <= f13 + f11 && (float)n3 >= f2 && (float)n3 <= f2 + f12;
        e.a(f13, f2, f11, f12, 5.0f, restance.utils.BufferBuilder(8, 8, 8), restance.utils.BufferBuilder(7, 7, 7), restance.utils.BufferBuilder(29, 29, 29), restance.utils.BufferBuilder(10, 10, 10), 1.0f);
        String string2 = "Добавить";
        n4 = bl4 ? restance.utils.GLStateManager(255, 255, 255, 200) : restance.utils.GLStateManager(255, 255, 255, 120);
        float f14 = restance.utils.VertexHelper.a[24].a(string2);
        float f15 = restance.utils.VertexHelper.a[24].getHeight();
        restance.utils.VertexHelper.a[24].a(matrixStack, string2, (double)(f13 + (f11 - f14) / 2.0f), (double)(f2 + (f12 - f15) / 2.0f - 2.0f), n4);
        if (bl4 && GLFW.glfwGetMouseButton(restance.utils.IClient.g.getMainWindow().getHandle(), 0) == 1 && !this.aD.trim().isEmpty()) {
            String string3 = this.aD.trim();
            this.S.put(string3, System.currentTimeMillis());
            this.b.k(string3);
            this.ci();
            this.cf();
            this.aD = "";
            this.bL = false;
            this.bM = false;
            this.bI = false;
        }
    }

    @Native
    private void g(MatrixStack matrixStack, int n2, int n3) {
        float f2 = 4.0f;
        float f3 = 4.0f;
        float f4 = 32.0f;
        float f5 = 32.0f;
        boolean bl = (float)n2 >= f2 && (float)n2 <= f2 + f4 && (float)n3 >= f3 && (float)n3 <= f3 + f5;
        int n4 = bl ? restance.utils.BufferBuilder(134, 201, 244) : -1;
        e.a(new ResourceLocation("Restance/icons/alts/microsoft.png"), f2, f3, f4, f5, n4);
    }

    @Native
    private void h(MatrixStack matrixStack, int n2, int n3) {
        if (!this.bJ) {
            return;
        }
        float f2 = 180.0f;
        float f3 = 60.0f;
        float f4 = ((float)restance.utils.IClient.g.getMainWindow().getScaledWidth() - f2) / 2.0f;
        float f5 = ((float)restance.utils.IClient.g.getMainWindow().getScaledHeight() - f3) / 2.0f + 20.0f;
        e.a(new ResourceLocation("Restance/icons/mainmenu/black_background.png"), 0.0f, 0.0f, (float)restance.utils.IClient.g.getMainWindow().getScaledWidth(), (float)restance.utils.IClient.g.getMainWindow().getScaledHeight(), restance.utils.MatrixHelper(-1, 240));
        e.a(f4, f5, f2, f3, 8.0f, restance.utils.BufferBuilder(11, 11, 11), restance.utils.BufferBuilder(10, 10, 10), restance.utils.BufferBuilder(31, 31, 31), restance.utils.BufferBuilder(12, 12, 12), 1.0f);
        String string = "Подтвердить";
        restance.utils.VertexHelper.a[22].a(matrixStack, string, (double)(f4 + (f2 - restance.utils.VertexHelper.a[22].a(string)) / 2.0f), (double)(f5 + 14.5f), -1);
        this.dy = f4 + f2 - 8.0f - 7.0f;
        this.dz = f5 + 6.0f;
        e.a(new ResourceLocation("Restance/icons/alts/close.png"), this.dy, this.dz, 8.0f, 8.0f, -1);
        float f6 = 60.0f;
        float f7 = 23.0f;
        float f8 = 20.0f;
        float f9 = f5 + f3 - f7 - 4.0f;
        float f10 = f4 + (f2 - f6 * 2.0f - f8) / 2.0f;
        float f11 = f10 + f6 + f8;
        boolean bl = (float)n2 >= f10 && (float)n2 <= f10 + f6 && (float)n3 >= f9 && (float)n3 <= f9 + f7;
        boolean bl2 = (float)n2 >= f11 && (float)n2 <= f11 + f6 && (float)n3 >= f9 && (float)n3 <= f9 + f7;
        e.a(f10, f9, f6, f7, 5.0f, restance.utils.BufferBuilder(8, 8, 8), restance.utils.BufferBuilder(7, 7, 7), restance.utils.BufferBuilder(29, 29, 29), restance.utils.BufferBuilder(10, 10, 10), 1.0f);
        restance.utils.VertexHelper.a[24].a(matrixStack, "Ок", (double)(f10 + (f6 - restance.utils.VertexHelper.a[24].a("Ок")) / 2.0f), (double)(f9 + (f7 - restance.utils.VertexHelper.a[24].getHeight()) / 2.0f - 1.5f), bl ? restance.utils.GLStateManager(255, 255, 255, 200) : restance.utils.GLStateManager(255, 255, 255, 120));
        e.a(f11, f9, f6, f7, 5.0f, restance.utils.BufferBuilder(8, 8, 8), restance.utils.BufferBuilder(7, 7, 7), restance.utils.BufferBuilder(29, 29, 29), restance.utils.BufferBuilder(10, 10, 10), 1.0f);
        restance.utils.VertexHelper.a[24].a(matrixStack, "Отмена", (double)(f11 + (f6 - restance.utils.VertexHelper.a[24].a("Отмена")) / 2.0f), (double)(f9 + (f7 - restance.utils.VertexHelper.a[24].getHeight()) / 2.0f - 1.5f), bl2 ? restance.utils.GLStateManager(255, 255, 255, 200) : restance.utils.GLStateManager(255, 255, 255, 120));
    }

    private ResourceLocation b(String string) {
        if (this.T.containsKey(string)) {
            return this.T.get(string);
        }
        try {
            ResourceLocation resourceLocation = AbstractClientPlayerEntity.getLocationSkin(string);
            AbstractClientPlayerEntity.getDownloadImageSkin(resourceLocation, string);
            this.T.put(string, resourceLocation);
            return resourceLocation;
        }
        catch (Exception exception) {
            this.T.put(string, u);
            return u;
        }
    }

    @Override
    @Native
    public boolean mouseClicked(double d2, double d3, int n2) {
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        int n3 = (int)restance.utils.IClient.g.getMainWindow().getGuiScaleFactor();
        double d16 = (double)n3 / 2.0;
        double d17 = d2 * d16;
        double d18 = d3 * d16;
        if (n2 != 0) {
            return super.mouseClicked(d17, d18, n2);
        }
        double d19 = (double)restance.utils.IClient.g.getMainWindow().getFramebufferWidth() / 2.0;
        double d20 = (double)restance.utils.IClient.g.getMainWindow().getFramebufferHeight() / 2.0;
        double d21 = (d19 - 172.0) / 2.0;
        double d22 = 4.0;
        double d23 = 172.0;
        double d24 = 24.0;
        if (!this.bI && !this.bJ) {
            if (d17 >= d21 && d17 <= d21 + d23 && d18 >= d22 && d18 <= d22 + d24) {
                this.bK = true;
                this.bL = false;
                this.aw = System.currentTimeMillis();
                this.G = false;
                return true;
            }
            this.bK = false;
            this.G = false;
        }
        if (this.bJ) {
            double d25 = 180.0;
            double d26 = 60.0;
            double d27 = (d19 - d25) / 2.0;
            double d28 = (d20 - d26) / 2.0 + 20.0;
            if (d17 >= (double)this.dy * d16 && d17 <= (double)this.dy * d16 + 8.0 * d16 && d18 >= (double)this.dz * d16 && d18 <= (double)this.dz * d16 + 8.0 * d16) {
                this.bJ = false;
                return true;
            }
            double d29 = 60.0;
            double d30 = 23.0;
            double d31 = 20.0;
            double d32 = d28 + d26 - d30 - 4.0;
            double d33 = d27 + (d25 - d29 * 2.0 - d31) / 2.0;
            double d34 = d33 + d29 + d31;
            if (d17 >= d33 && d17 <= d33 + d29 && d18 >= d32 && d18 <= d32 + d30) {
                ArrayList<String> arrayList = new ArrayList<String>(this.S.keySet());
                for (String string2 : arrayList) {
                    this.b.m(string2);
                }
                this.S.clear();
                this.T.clear();
                this.U.clear();
                this.aE = null;
                this.bJ = false;
                return true;
            }
            if (d17 >= d34 && d17 <= d34 + d29 && d18 >= d32 && d18 <= d32 + d30) {
                this.bJ = false;
                return true;
            }
            return true;
        }
        if (this.bI) {
            if (d17 >= (double)this.dy * d16 && d17 <= (double)this.dy * d16 + 8.0 * d16 && d18 >= (double)this.dz * d16 && d18 <= (double)this.dz * d16 + 8.0 * d16) {
                this.bI = false;
                this.aD = "";
                this.bL = false;
                this.bM = false;
                return true;
            }
            double d35 = 180.0;
            double d36 = (d19 - d35) / 2.0;
            double d37 = (d20 - 90.0) / 2.0;
            double d38 = d36 + 4.0;
            double d39 = d37 + 66.5;
            if (d17 >= d38 && d17 <= d38 + 172.0 && d18 >= d39 && d18 <= d39 + 24.0) {
                this.bL = true;
                this.bK = false;
                this.aw = System.currentTimeMillis();
                this.bM = false;
                return true;
            }
            this.bL = false;
            this.bM = false;
            return true;
        }
        double d40 = (d19 - 380.0) / 2.0;
        double d41 = (d20 - 230.0) / 2.0;
        double d42 = d41 + 35.0;
        double d43 = 380.0;
        double d44 = 232.0;
        boolean bl = d17 >= d40 && d17 <= d40 + d43 && d18 >= d42 && d18 <= d42 + d44;
        double d45 = d40 + 10.0;
        double d46 = d41 + 45.0;
        int n4 = 0;
        int n5 = 0;
        Iterator<Map.Entry<String, Long>> iterator2 = this.S.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry<String, Long> entry = iterator2.next();
            String string3 = entry.getKey();
            d15 = 170.0;
            d14 = 20.0;
            d13 = d45 + (double)n5 * (d15 + d14);
            d12 = 64.0;
            d11 = d46 + (double)n4 * (d12 + (d14 - 10.0)) + (double)this.ds;
            if (bl) {
                d10 = d13 + 132.5;
                d9 = d11 + 5.5;
                d8 = 7.0;
                d7 = 7.0;
                if (d17 >= d10 && d17 <= d10 + d8 && d18 >= d9 && d18 <= d9 + d7) {
                    iterator2.remove();
                    this.T.remove(string3);
                    this.U.remove(string3);
                    this.b.m(string3);
                    if (Objects.equals(this.aE, string3)) {
                        this.aE = null;
                    }
                    this.ci();
                    return true;
                }
                d6 = d13 + 144.0;
                d5 = d11 + 5.0;
                d4 = 8.0;
                double d47 = 8.0;
                if (d17 >= d6 && d17 <= d6 + d4 && d18 >= d5 && d18 <= d5 + d47) {
                    restance.utils.IClient.g.keyboardListener.setClipboardString(string3);
                    return true;
                }
                double d48 = d13 + 156.0;
                double d49 = d11 + 7.0;
                double d50 = 9.0;
                double d51 = 9.0;
                if (d17 >= d48 && d17 <= d48 + d50 && d18 >= d49 - 3.0 && d18 <= d49 - 3.0 + d51) {
                    boolean bl2 = this.U.getOrDefault(string3, false) == false;
                    this.U.put(string3, bl2);
                    this.b.a(string3, bl2);
                    this.ci();
                    return true;
                }
                if (d17 >= d13 && d17 <= d13 + d15 && d18 >= d11 && d18 <= d11 + d12) {
                    this.aE = string3;
                    restance.utils.IClient.g.session.setUsername(this.aE);
                    this.b.q(this.aE);
                    return true;
                }
            }
            ++n5;
            if (!(d13 + d15 + d14 > d40 + 380.0 - 10.0)) continue;
            n5 = 0;
            ++n4;
        }
        double d52 = 13.0;
        d15 = 84.0;
        d14 = 26.0;
        d13 = d15 * 4.0 + d52 * 3.0;
        d12 = d40 + (380.0 - d13) / 2.0;
        d11 = d41 + 35.0 + 230.0 + 10.0;
        if (d17 >= d12 && d17 <= d12 + d15 && d18 >= d11 && d18 <= d11 + d14) {
            this.bI = true;
            this.bL = true;
            this.aw = System.currentTimeMillis();
            this.aD = "";
            this.bM = false;
            return true;
        }
        d10 = 4.0;
        d9 = 4.0;
        d8 = 32.0;
        d7 = 32.0;
        if (d17 >= d10 && d17 <= d10 + d8 && d18 >= d9 && d18 <= d9 + d7) {
            d.a(string -> {
                if (string == null) {
                    return;
                }
                d.d d2 = d.a(string);
                if (d2.ca()) {
                    restance.utils.IClient.g.execute(() -> {
                        if (d2.username != null && !d2.username.isEmpty()) {
                            if (!this.S.containsKey(d2.username)) {
                                this.S.put(d2.username, System.currentTimeMillis());
                                this.b.k(d2.username);
                                this.ci();
                            }
                            try {
                                restance.utils.IClient.g.session = new Session(d2.username, d2.bt, d2.br, "mojang");
                                this.aE = d2.username;
                                this.b.q(d2.username);
                            }
                            catch (Exception exception) {
                                exception.printStackTrace();
                            }
                        }
                    });
                }
            });
            return true;
        }
        d6 = d12 + (d15 + d52);
        if (d17 >= d6 && d17 <= d6 + d15 && d18 >= d11 && d18 <= d11 + d14) {
            if (!this.S.isEmpty()) {
                this.bJ = true;
            }
            return true;
        }
        d5 = d12 + 2.0 * (d15 + d52);
        if (d17 >= d5 && d17 <= d5 + d15 && d18 >= d11 && d18 <= d11 + d14) {
            return true;
        }
        d4 = d12 + 3.0 * (d15 + d52);
        if (d17 >= d4 && d17 <= d4 + d15 && d18 >= d11 && d18 <= d11 + d14) {
            dC = this.cV;
            restance.utils.IClient.g.displayGuiScreen(new MainMenuScreen());
            return true;
        }
        return super.mouseClicked(d17, d18, n2);
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        boolean bl;
        if (this.bI) {
            return super.mouseScrolled(d2, d3, d4);
        }
        float f2 = restance.utils.IClient.g.getMainWindow().getScaledWidth();
        float f3 = restance.utils.IClient.g.getMainWindow().getScaledHeight();
        float f4 = (f2 - 380.0f) / 2.0f;
        float f5 = (f3 - 232.0f) / 2.0f;
        boolean bl2 = bl = d2 >= (double)f4 && d2 <= (double)(f4 + 380.0f) && d3 >= (double)(f5 + 35.0f) && d3 <= (double)(f5 + 35.0f + 232.0f);
        if (bl) {
            float f6 = 222.0f;
            boolean bl3 = this.db > f6;
            float f7 = this.cV;
            this.cV += (float)(d4 * 60.0);
            this.cV = MathHelper.clamp(this.cV, -this.db + f6, 0.0f);
            return bl3 && this.cV != f7;
        }
        return false;
    }

    @Override
    public boolean charTyped(char c2, int n2) {
        if (!Character.toString(c2).matches("[a-zA-Z0-9_]")) {
            return true;
        }
        if (this.bI && this.bL) {
            if (this.bM) {
                this.aD = String.valueOf(c2);
                this.bM = false;
            } else if (this.aD.length() < 16) {
                this.aD = this.aD + c2;
            }
            return true;
        }
        if (this.bK && !this.bJ) {
            if (this.G) {
                this.l = String.valueOf(c2);
                this.G = false;
            } else if (this.l.length() < 16) {
                this.l = this.l + c2;
            }
            return true;
        }
        return super.charTyped(c2, n2);
    }

    @Override
    public boolean keyPressed(int n2, int n3, int n4) {
        boolean bl;
        float f2 = restance.utils.IClient.g.getMainWindow().getScaledWidth();
        float f3 = restance.utils.IClient.g.getMainWindow().getScaledHeight();
        float f4 = (f2 - 380.0f) / 2.0f;
        float f5 = (f3 - 232.0f) / 2.0f;
        double d2 = restance.utils.IClient.g.mouseHelper.getMouseX() * (double)restance.utils.IClient.g.getMainWindow().getScaledWidth() / (double)restance.utils.IClient.g.getMainWindow().getWidth();
        double d3 = restance.utils.IClient.g.mouseHelper.getMouseY() * (double)restance.utils.IClient.g.getMainWindow().getScaledHeight() / (double)restance.utils.IClient.g.getMainWindow().getHeight();
        boolean bl2 = bl = d2 >= (double)f4 && d2 <= (double)(f4 + 380.0f) && d3 >= (double)(f5 + 35.0f) && d3 <= (double)(f5 + 35.0f + 232.0f);
        if (bl && n2 == 86 && (n4 & 2) != 0 && !this.bI && !this.bJ) {
            String string = restance.utils.IClient.g.keyboardListener.getClipboardString();
            if (!string.isEmpty()) {
                String string2 = string.trim();
                if (!(string2 = string2.substring(0, Math.min(string2.length(), 16))).isEmpty() && !this.S.containsKey(string2)) {
                    this.S.put(string2, System.currentTimeMillis());
                    this.b.k(string2);
                    this.ci();
                    this.cf();
                }
            }
            return true;
        }
        if (this.bI && this.bL) {
            if (n2 == 259) {
                if (this.bM) {
                    this.aD = "";
                    this.bM = false;
                } else if (!this.aD.isEmpty()) {
                    this.aD = this.aD.substring(0, this.aD.length() - 1);
                }
                return true;
            }
            if (n2 == 257 && !this.aD.trim().isEmpty()) {
                String string = this.aD.trim();
                this.S.put(string, System.currentTimeMillis());
                this.b.k(string);
                this.ci();
                this.aD = "";
                this.bL = false;
                this.bM = false;
                this.bI = false;
                return true;
            }
            if (n2 == 65 && (n4 & 2) != 0) {
                if (!this.aD.isEmpty()) {
                    this.bM = true;
                }
                return true;
            }
            if (n2 == 67 && (n4 & 2) != 0) {
                if (this.bM && !this.aD.isEmpty()) {
                    restance.utils.IClient.g.keyboardListener.setClipboardString(this.aD);
                }
                return true;
            }
            if (n2 == 86 && (n4 & 2) != 0) {
                String string = restance.utils.IClient.g.keyboardListener.getClipboardString();
                if (!string.isEmpty()) {
                    string = string.substring(0, Math.min(string.length(), 16));
                    if (this.bM) {
                        this.aD = string;
                        this.bM = false;
                    } else {
                        int n5 = 16 - this.aD.length();
                        if (n5 > 0) {
                            this.aD = this.aD + string.substring(0, Math.min(string.length(), n5));
                        }
                    }
                }
                return true;
            }
        } else if (this.bK && !this.bJ) {
            if (n2 == 259) {
                if (this.G) {
                    this.l = "";
                    this.G = false;
                } else if (!this.l.isEmpty()) {
                    this.l = this.l.substring(0, this.l.length() - 1);
                }
                return true;
            }
            if (n2 == 65 && (n4 & 2) != 0) {
                if (!this.l.isEmpty()) {
                    this.G = true;
                }
                return true;
            }
            if (n2 == 67 && (n4 & 2) != 0) {
                if (this.G && !this.l.isEmpty()) {
                    restance.utils.IClient.g.keyboardListener.setClipboardString(this.l);
                }
                return true;
            }
            if (n2 == 86 && (n4 & 2) != 0) {
                String string = restance.utils.IClient.g.keyboardListener.getClipboardString();
                if (!string.isEmpty()) {
                    string = string.substring(0, Math.min(string.length(), 16));
                    if (this.G) {
                        this.l = string;
                        this.G = false;
                    } else {
                        int n6 = 16 - this.l.length();
                        if (n6 > 0) {
                            this.l = this.l + string.substring(0, Math.min(string.length(), n6));
                        }
                    }
                }
                return true;
            }
            if (n2 == 256) {
                this.l = "";
                this.bK = false;
                this.G = false;
                return true;
            }
        }
        if (n2 == 256) {
            if (this.bJ) {
                this.bJ = false;
                return true;
            }
            if (this.bI) {
                this.bI = false;
                this.aD = "";
                this.bL = false;
                this.bM = false;
                return true;
            }
            restance.utils.IClient.g.displayGuiScreen(new MainMenuScreen());
            return true;
        }
        return super.keyPressed(n2, n3, n4);
    }
}

