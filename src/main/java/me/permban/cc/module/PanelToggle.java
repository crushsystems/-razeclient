/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.adl.nativeprotect.Native;
import com.google.common.hash.Hashing;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.minecraft.client.gui.screen.ConnectingScreen;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.ServerPinger;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.NativeImage;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.StringTextComponent;
import restance.gui.PanelSlider;
import restance.utils.VertexHelper;
import restance.utils.RenderState;
import restance.utils.GLHelper;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PanelToggle
extends Screen {
    private static final ResourceLocation q = new ResourceLocation("minecraft", "Restance/mainmenu/background.png");
    private float fade = 1.0f;
    private boolean bu = false;
    private Screen a;
    private long an = -1L;
    private final boolean bv;
    private final List<restance.gui.PanelButton> F = new ArrayList<restance.gui.PanelButton>();
    private String ap;
    private float cV;
    private float cW;
    private boolean loaded;
    private long lastClickTime;
    private String aq;
    private float cX = 0.0f;
    private long ao = -1L;
    private long lastFrameTime = -1L;
    private float cY = 0.0f;
    private long ap = -1L;
    private final Map<String, Float> L = new HashMap<String, Float>();
    private final Map<String, Long> M = new HashMap<String, Long>();
    private final restance.utils.AnimationUtils W = new restance.utils.AnimationUtils(0.0f, 8.0f, restance.utils.EasingFunction.g);
    private final Map<String, restance.utils.AnimationUtils> N = new HashMap<String, restance.utils.AnimationUtils>();
    private final Map<String, restance.utils.AnimationUtils> O = new HashMap<String, restance.utils.AnimationUtils>();
    private final Map<String, Long> P = new HashMap<String, Long>();
    private boolean bw = false;
    private String ar;
    private boolean bx = true;
    private boolean by = true;
    private long aq = System.currentTimeMillis();
    private float cZ = 0.0f;
    private long ar = -1L;
    private float da = 0.0f;
    private long as = -1L;
    private static final String[] h = new String[]{"leoaer", "rixando", "lucarde", "hengiro", "bevunho", "thionme", "andmurgo", "guivuson", "reilherpe", "ferano", "Alemurer", "cloonca", "Stepanh", "vanosik", "madboss", "wh1tolox", "roflPen", "Gentelman"};
    private static final String as = "Че то вроде слайм";
    private static final String at = "mc.slimeworld.fun";
    private static final String au = "ReallyWorld";
    private static final String av = "mc.reallyworld.ru";
    private final ServerData a;
    private final ServerData b;
    private final ServerPinger a;
    private ResourceLocation servers;
    private DynamicTexture a = new ServerData("Че то вроде слайм", "mc.slimeworld.fun", false);
    private String lastIconB64;
    private ResourceLocation servers1;
    private DynamicTexture b = new ServerData("ReallyWorld", "mc.reallyworld.ru", false);
    private String aw;

    public PanelToggle() {
        this(true);
    }

    public d(boolean bl) {
        super(new StringTextComponent("AltManager"));
        this.a = new ServerPinger();
        this.bv = bl;
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    @Native
    protected void init() {
        super.init();
        this.fade = this.bv ? 0.0f : 1.0f;
        this.bu = false;
        this.a = null;
        this.an = -1L;
        if (!this.loaded) {
            c.c(this.F);
            this.loaded = true;
            if (this.minecraft.session != null) {
                this.ap = this.minecraft.session.getUsername();
            }
        }
        this.servers = new ResourceLocation("servers/" + String.valueOf(Hashing.sha1().hashUnencodedChars(at)) + "/icon");
        this.a = (DynamicTexture)this.minecraft.getTextureManager().getTexture(this.servers);
        this.servers1 = new ResourceLocation("servers/" + String.valueOf(Hashing.sha1().hashUnencodedChars(av)) + "/icon");
        this.b = (DynamicTexture)this.minecraft.getTextureManager().getTexture(this.servers1);
        this.a(this.a, "ServerPinger-AltManager-1");
        this.a(this.b, "ServerPinger-AltManager-2");
    }

    private void a(ServerData serverData, String string) {
        if (serverData.pinged) {
            return;
        }
        serverData.pinged = true;
        serverData.pingToServer = -2L;
        new Thread(() -> {
            try {
                this.a.ping(serverData, () -> {});
            }
            catch (Exception exception) {
                // empty catch block
            }
        }, string).start();
    }

    private void a(ServerData serverData, ResourceLocation resourceLocation, DynamicTexture dynamicTexture, String string, a a2) {
        String string2 = serverData.getBase64EncodedIconData();
        if (!Objects.equals(string2, string)) {
            a2.ax = string2;
            if (string2 != null) {
                try {
                    NativeImage nativeImage = NativeImage.readBase64(string2);
                    DynamicTexture dynamicTexture2 = dynamicTexture;
                    if (dynamicTexture2 == null) {
                        dynamicTexture2 = new DynamicTexture(nativeImage);
                    } else {
                        dynamicTexture2.setTextureData(nativeImage);
                        dynamicTexture2.updateDynamicTexture();
                    }
                    this.minecraft.getTextureManager().loadTexture(resourceLocation, dynamicTexture2);
                    a2.texture = dynamicTexture2;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    public void k(String string) {
        if (string == null || string.trim().isEmpty()) {
            return;
        }
        restance.gui.PanelButton a2 = new restance.gui.PanelButton(string.trim());
        this.F.add(a2);
        a2.bE();
        c.d(this.F);
    }

    private void bH() {
        if (this.ap == null || this.ap.isEmpty()) {
            return;
        }
        for (restance.gui.PanelButton a2 : this.F) {
            if (!a2.ao.equals(this.ap)) continue;
            this.minecraft.session = new Session(a2.ao, "", "", "mojang");
            c.d(this.F);
            break;
        }
    }

    private void bI() {
        if (this.ap == null || this.ap.isEmpty()) {
            return;
        }
        Iterator<restance.gui.PanelButton> iterator2 = this.F.iterator();
        while (iterator2.hasNext()) {
            restance.gui.PanelButton a2 = iterator2.next();
            if (!a2.ao.equals(this.ap)) continue;
            iterator2.remove();
            this.ap = "";
            c.d(this.F);
            break;
        }
    }

    @Override
    public void render(MatrixStack matrixStack, int n2, int n3, float f2) {
        boolean bl;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        GlStateManager.disableDepthTest();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        long l2 = System.currentTimeMillis();
        float f8 = this.an < 0L ? 0.0f : Math.min((float)(l2 - this.an) / 1000.0f, 0.1f);
        this.an = l2;
        float f9 = 6.5f;
        if (this.bu) {
            this.fade = Math.max(this.fade - f8 * f9, 0.0f);
            if (this.fade <= 0.0f && this.a != null) {
                this.minecraft.displayGuiScreen(this.a);
                return;
            }
        } else {
            this.fade = Math.min(this.fade + f8 * f9, 1.0f);
        }
        long l3 = System.currentTimeMillis();
        float f10 = this.lastFrameTime < 0L ? 0.0f : Math.min((float)(l3 - this.lastFrameTime) / 1000.0f, 0.1f);
        this.lastFrameTime = l3;
        float f11 = this.fade;
        int n4 = (int)(255.0f * f11);
        int n5 = (int)(255.0f * this.fade) << 24 | 0x151418;
        d.fill(matrixStack, 0, 0, this.width, this.height, n5);
        RenderSystem.color4f(1.0f, 1.0f, 1.0f, this.fade);
        this.minecraft.getTextureManager().bindTexture(q);
        d.blit(matrixStack, 0, 0, 0.0f, 0.0f, this.width, this.height, this.width, this.height);
        RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
        a a2 = new a();
        a2.ax = this.lastIconB64;
        a2.texture = this.a;
        this.a(this.a, this.servers, this.a, this.lastIconB64, a2);
        this.lastIconB64 = a2.ax;
        this.a = a2.texture;
        a a3 = new a();
        a3.ax = this.aw;
        a3.texture = this.b;
        this.a(this.b, this.servers1, this.b, this.aw, a3);
        this.aw = a3.ax;
        this.b = a3.texture;
        int n6 = restance.utils.GLStateManager(103, 106, 114, (int)(0.85f * (float)n4));
        int n7 = restance.utils.GLStateManager(255, 255, 255, n4);
        int n8 = restance.utils.GLStateManager(103, 106, 114, (int)(0.15f * (float)n4));
        int n9 = (int)(0.15f * (float)n4);
        float f12 = 160.0f;
        float f13 = 28.0f;
        float f14 = 4.0f;
        float f15 = 6.0f;
        float f16 = 6.0f;
        float f17 = 18.0f;
        float f18 = f12 * 2.0f + f15;
        float f19 = Math.round(((float)this.width - f18) / 2.0f);
        float f20 = restance.utils.VertexHelper.b[16].getHeight();
        int n10 = 3;
        float f21 = restance.utils.VertexHelper.b[20].getHeight() + restance.utils.VertexHelper.b[14].getHeight() + 1.0f;
        float f22 = f20 + 5.0f + (float)n10 * (f13 + f16) - f16;
        float f23 = f20 + 5.0f + f13;
        float f24 = 20.0f;
        float f25 = f21 + 12.0f + f22 + 8.0f + f23 + 8.0f + f24;
        float f26 = restance.utils.VertexHelper.b[13].getHeight() * 2.0f + 10.0f;
        float f27 = Math.min(((float)this.height - f25) / 2.0f, (float)this.height - f25 - f26);
        f27 = Math.max(f27, 16.0f);
        boolean bl2 = this.bw || this.cY > 0.01f;
        restance.utils.VertexHelper.b[25].a(matrixStack, "AltManager", (double)f19, (double)(f27 - 6.0f), n7);
        restance.utils.VertexHelper.b[18].a(matrixStack, "Create or select account", (double)f19, (double)(f27 + restance.utils.VertexHelper.b[20].getHeight() + 1.0f), n6);
        float f28 = f27 + f21 + 12.0f;
        this.a(matrixStack, f19 - 3.0f, f28, "Accounts", n7, n4);
        float f29 = f28 + f20 + 5.0f;
        this.W.E(this.cV);
        float f30 = this.cW = this.W.getValue();
        int n11 = 0;
        float f31 = f19;
        float f32 = f19 + f12 + f15;
        int n12 = 3;
        float f33 = f29;
        float f34 = f29 + (float)n12 * (f13 + f16) - f16;
        f.b(0.0, f33, this.width, f34 - f33);
        for (restance.gui.PanelButton a4 : this.F) {
            int n13 = n11 % 2;
            int n14 = n11 / 2;
            f7 = n13 == 0 ? f31 : f32;
            f6 = f29 + (float)n14 * (f13 + f16) + f30 * (f13 + f16);
            if (f6 + f13 > f33 && f6 < f34) {
                boolean bl3;
                boolean bl4 = a4.ao.equals(this.ap);
                boolean bl5 = this.minecraft.session != null && a4.ao.equalsIgnoreCase(this.minecraft.session.getUsername());
                long l4 = System.currentTimeMillis();
                float f35 = this.L.getOrDefault(a4.ao, Float.valueOf(0.0f)).floatValue();
                long l5 = this.M.getOrDefault(a4.ao, l4);
                float f36 = Math.min((float)(l4 - l5) / 1000.0f, 0.05f);
                this.M.put(a4.ao, l4);
                boolean bl6 = bl3 = !bl2 && (float)n2 >= f7 && (float)n2 <= f7 + f12 && (float)n3 >= f6 && (float)n3 <= f6 + f13;
                f5 = bl2 ? Math.max(f35 - f36 * 10.0f, 0.0f) : (bl3 ? Math.min(f35 + f36 * 7.0f, 1.0f) : Math.max(f35 - f36 * 7.0f, 0.0f));
                this.L.put(a4.ao, Float.valueOf(f5));
                restance.utils.AnimationUtils a5 = this.N.computeIfAbsent(a4.ao, string -> new restance.utils.AnimationUtils(0.0f, 6.0f, restance.utils.EasingFunction.g));
                a5.E(bl4 ? 1.0f : 0.0f);
                float f37 = a5.getValue();
                int n15 = (int)(30.0f + 124.0f * f37 + 20.0f * f5 * (1.0f - f37));
                int n16 = (int)(30.0f + 162.0f * f37 + 20.0f * f5 * (1.0f - f37));
                int n17 = (int)(35.0f + 220.0f * f37 + 20.0f * f5 * (1.0f - f37));
                f4 = 0.55f + 0.15f * f37 + 0.1f * f5 * (1.0f - f37);
                e.a(f7, f6, f12, f13, f14 + 2.0f, restance.utils.GLStateManager(n15, n16, n17, 255), f4 * this.fade);
                f3 = f7 + 5.0f;
                float f38 = f6 + (f13 - f17) / 2.0f;
                this.minecraft.getTextureManager().bindTexture(a4.p);
                e.a(a4.p, null, f3, f38, f17, f17, 2.0f, this.fade);
                float f39 = f3 + f17 + 5.0f;
                int n18 = bl4 ? restance.utils.GLStateManager(255, 255, 255, n4) : restance.utils.GLStateManager((int)(140.0f + 115.0f * f5), (int)(140.0f + 115.0f * f5), (int)(140.0f + 115.0f * f5), n4);
                restance.utils.VertexHelper.b[16].a(matrixStack, a4.ao, (double)Math.round(f39), (double)((float)Math.round(f38) + 2.5f), n18);
                String string2 = new SimpleDateFormat("dd.MM.yyyy").format(new Date(a4.aj));
                int n19 = bl4 ? restance.utils.GLStateManager(255, 255, 255, n4) : n6;
                restance.utils.VertexHelper.b[13].a(matrixStack, string2, (double)Math.round(f39), (double)((float)Math.round(f38 + restance.utils.VertexHelper.b[14].getHeight() + 1.0f) + 6.5f), n19);
                float f40 = restance.utils.VertexHelper.m[16].a("F") + 10.0f;
                float f41 = f7 + f12 - f40 - 4.0f;
                float f42 = f6 + (f13 - restance.utils.VertexHelper.b[13].getHeight()) / 2.0f;
                boolean bl7 = (float)n2 >= f41 - 2.0f && (float)n2 <= f41 + f40 + 2.0f && (float)n3 >= f6 && (float)n3 <= f6 + f13;
                int n20 = bl5 ? 255 : 103;
                int n21 = restance.utils.GLStateManager(n20, n20, n20, n4);
                restance.utils.VertexHelper.m[16].a(matrixStack, "F", (double)Math.round(f41 + 5.0f), (double)Math.round(f42), n21);
            }
            ++n11;
        }
        f.end();
        int n22 = (int)Math.ceil((float)n11 / 2.0f);
        this.cV = MathHelper.clamp(this.cV, -((float)Math.max(0, n22 - n12)), 0.0f);
        this.cW = MathHelper.clamp(this.cW, -((float)Math.max(0, n22 - n12)), 0.0f);
        float f43 = f34 + 8.0f;
        this.a(matrixStack, f19 - 3.0f, f43, "Servers", n7, n4);
        float f44 = f43 + f20 + 5.0f;
        this.a(matrixStack, f31, f44, f12, f13, f14, f17, "__srv0", as, at, this.servers, this.a, bl2, n2, n3, this.fade, n4, n6);
        this.a(matrixStack, f32, f44, f12, f13, f14, f17, "__srv1", au, av, this.servers1, this.b, bl2, n2, n3, this.fade, n4, n6);
        float f45 = 20.0f;
        f7 = f18;
        f6 = f19;
        float f46 = f44 + f13 + 8.0f;
        long l6 = System.currentTimeMillis();
        if (this.ao < 0L) {
            this.ao = l6;
        }
        float f47 = Math.min((float)(l6 - this.ao) / 1000.0f, 0.05f);
        this.ao = l6;
        boolean bl8 = bl = !bl2 && (float)n2 >= f6 && (float)n2 <= f6 + f7 && (float)n3 >= f46 && (float)n3 <= f46 + f45;
        this.cX = bl2 ? Math.max(this.cX - f47 * 10.0f, 0.0f) : (bl ? Math.min(this.cX + f47 * 7.0f, 1.0f) : Math.max(this.cX - f47 * 7.0f, 0.0f));
        int n23 = (int)(30.0f + 20.0f * this.cX);
        int n24 = (int)(30.0f + 20.0f * this.cX);
        int n25 = (int)(35.0f + 20.0f * this.cX);
        e.a(f6, f46, f7, f45, f14 + 2.0f, restance.utils.GLStateManager(n23, n24, n25, 255), (0.55f + 0.1f * this.cX) * this.fade);
        float f48 = restance.utils.VertexHelper.b[16].a("+");
        f5 = restance.utils.VertexHelper.b[16].getHeight();
        int n26 = (int)(140.0f + 115.0f * this.cX);
        int n27 = restance.utils.GLStateManager(n26, n26, n26, n4);
        restance.utils.VertexHelper.b[16].a(matrixStack, "+", (double)Math.round(f6 + (f7 - f48) / 2.0f), (double)Math.round(f46 + (f45 - f5) / 2.0f), n27);
        String string3 = "Restance 2026. All rights reserved.";
        String string4 = "Before playing, please read the Rules of use.";
        float f49 = restance.utils.VertexHelper.b[13].getHeight();
        f4 = ((float)this.width - restance.utils.VertexHelper.b[13].a(string3)) / 2.0f;
        f3 = (float)this.height - f49 * 2.0f - 8.0f;
        restance.utils.VertexHelper.b[13].a(matrixStack, string3, (double)f4, (double)f3, n6);
        restance.utils.VertexHelper.b[13].a(matrixStack, string4, (double)(f4 - 12.0f), (double)(f3 + f49 + 2.0f), n6);
        if (this.bw || this.cY > 0.0f) {
            long l7 = System.currentTimeMillis();
            float f50 = this.ap < 0L ? 0.0f : Math.min((float)(l7 - this.ap) / 1000.0f, 0.1f);
            this.ap = l7;
            this.cY = this.bw ? Math.min(this.cY + f50 * 12.0f, 1.0f) : Math.max(this.cY - f50 * 12.0f, 0.0f);
            float f51 = this.cY * this.fade;
            if (f51 > 0.0f) {
                this.a(matrixStack, n2, n3, f51);
            }
        }
        super.render(matrixStack, n2, n3, f2);
    }

    private void a(Screen screen) {
        if (this.bu) {
            return;
        }
        this.bu = true;
        this.a = screen;
    }

    private void a(MatrixStack matrixStack, int n2, int n3, float f2) {
        e.a(new ResourceLocation("Restance/icons/mainmenu/black_background.png"), 0.0f, 0.0f, (float)this.width, (float)this.height, restance.utils.MatrixHelper(-1, (int)(130.0f * f2)));
        float f3 = 200.0f;
        float f4 = 95.0f;
        float f5 = ((float)this.width - f3) / 2.0f;
        float f6 = ((float)this.height - f4) / 2.0f + 10.0f;
        float f7 = 12.0f;
        float f8 = 8.0f;
        int n4 = (int)(255.0f * f2);
        e.a(f5, f6, f3, f4 - 5.0f, 7.0f, restance.utils.GLStateManager(21, 20, 24, n4));
        int n5 = restance.utils.GLStateManager(103, 106, 114, (int)(216.75f * f2));
        int n6 = restance.utils.GLStateManager(255, 255, 255, (int)(255.0f * f2));
        float f9 = f6 + f7;
        float f10 = restance.utils.VertexHelper.b[18].getHeight();
        restance.utils.VertexHelper.b[18].a(matrixStack, "Менеджер аккаунтов", (double)Math.round(f5 + f7), (double)Math.round(f9), n5);
        float f11 = f3 - f7 * 2.0f;
        float f12 = 21.0f;
        e.a(f5 + f7, f9 += f10 + f8, f11, f12, 5.0f, restance.utils.GLStateManager(103, 106, 114, 255), 0.1f * f2);
        e.b(f5 + f7, f9, f11, f12, 6.0f, restance.utils.GLStateManager(103, 106, 114, 255), 38.25f * f2);
        float f13 = f9 + (f12 - restance.utils.VertexHelper.b[18].getHeight()) / 2.0f;
        if (this.ar.isEmpty() && !this.bx) {
            restance.utils.VertexHelper.b[18].a(matrixStack, "Введите никнейм", (double)Math.round(f5 + f7 + 8.0f), (double)Math.round(f13), n5);
        } else {
            restance.utils.VertexHelper.b[18].a(matrixStack, this.ar, (double)Math.round(f5 + f7 + 8.0f), (double)((float)Math.round(f13) - 0.5f), n6);
        }
        f9 += f12 + f8;
        float f14 = (f11 - f8) / 2.0f;
        float f15 = 21.0f;
        long l2 = System.currentTimeMillis();
        if (this.ar < 0L) {
            this.ar = l2;
        }
        float f16 = Math.min((float)(l2 - this.ar) / 1000.0f, 0.05f);
        this.ar = l2;
        boolean bl = (float)n2 >= f5 + f7 && (float)n2 <= f5 + f7 + f14 && (float)n3 >= f9 && (float)n3 <= f9 + f15;
        this.cZ = bl ? Math.min(this.cZ + f16 * 10.0f, 1.0f) : Math.max(this.cZ - f16 * 10.0f, 0.0f);
        int n7 = (int)(154.0f + 66.0f * this.cZ);
        int n8 = (int)(192.0f + 38.0f * this.cZ);
        e.a(f5 + f7, f9, f14, f15, 5.0f, restance.utils.GLStateManager(n7, n8, 255, n4));
        float f17 = restance.utils.VertexHelper.b[18].a("Создать");
        restance.utils.VertexHelper.b[18].a(matrixStack, "Создать", (double)Math.round(f5 + f7 + (f14 - f17) / 2.0f), (double)Math.round(f9 + (f15 - restance.utils.VertexHelper.b[18].getHeight()) / 2.0f), restance.utils.GLStateManager(16, 17, 18, n4));
        float f18 = f5 + f7 + f14 + f8;
        long l3 = System.currentTimeMillis();
        if (this.as < 0L) {
            this.as = l3;
        }
        float f19 = Math.min((float)(l3 - this.as) / 1000.0f, 0.05f);
        this.as = l3;
        boolean bl2 = (float)n2 >= f18 && (float)n2 <= f18 + f14 && (float)n3 >= f9 && (float)n3 <= f9 + f15;
        this.da = bl2 ? Math.min(this.da + f19 * 10.0f, 1.0f) : Math.max(this.da - f19 * 10.0f, 0.0f);
        int n9 = (int)(25.0f + 20.0f * this.da);
        e.a(f18, f9, f14, f15, 5.0f, restance.utils.GLStateManager(n9, n9, n9 + 5, n4));
        e.b(f18, f9, f14, f15, 6.0f, restance.utils.GLStateManager(103, 106, 114, (int)(0.15f * (float)n4)), 125.0f);
        float f20 = restance.utils.VertexHelper.b[18].a("Сгенерировать");
        int n10 = (int)(103.0f + 57.0f * this.da);
        restance.utils.VertexHelper.b[18].a(matrixStack, "Сгенерировать", (double)Math.round(f18 + (f14 - f20) / 2.0f), (double)Math.round(f9 + (f15 - restance.utils.VertexHelper.b[18].getHeight()) / 2.0f), restance.utils.GLStateManager(n10, n10, n10, n4));
    }

    private void bJ() {
        this.bw = true;
        this.ar = "";
        this.bx = true;
        this.cZ = 0.0f;
        this.da = 0.0f;
        this.ap = -1L;
        this.L.clear();
        this.M.clear();
    }

    private void bK() {
        this.bw = false;
        this.ar = "";
    }

    private void bL() {
        Object object = this.ar.trim();
        if (((String)object).isEmpty()) {
            object = h[new Random().nextInt(h.length)] + new Random().nextInt(1500);
        }
        this.k((String)object);
        this.bK();
    }

    private void a(MatrixStack matrixStack, float f2, float f3, String string, int n2, int n3) {
        restance.utils.VertexHelper.b[18].a(matrixStack, string, (double)((float)Math.round(f2) + 3.0f), (double)Math.round(f3), n2);
    }

    private void a(MatrixStack matrixStack, float f2, float f3, float f4, float f5, float f6, float f7, String string, String string2, String string3, ResourceLocation resourceLocation, DynamicTexture dynamicTexture, boolean bl, int n2, int n3, float f8, int n4, int n5) {
        boolean bl2;
        long l2 = System.currentTimeMillis();
        float f9 = this.L.getOrDefault(string, Float.valueOf(0.0f)).floatValue();
        long l3 = this.M.getOrDefault(string, l2);
        float f10 = Math.min((float)(l2 - l3) / 1000.0f, 0.05f);
        this.M.put(string, l2);
        boolean bl3 = bl2 = !bl && (float)n2 >= f2 && (float)n2 <= f2 + f4 && (float)n3 >= f3 && (float)n3 <= f3 + f5;
        float f11 = bl ? Math.max(f9 - f10 * 10.0f, 0.0f) : (bl2 ? Math.min(f9 + f10 * 7.0f, 1.0f) : Math.max(f9 - f10 * 7.0f, 0.0f));
        this.L.put(string, Float.valueOf(f11));
        int n6 = (int)(30.0f + 20.0f * f11);
        int n7 = (int)(30.0f + 20.0f * f11);
        int n8 = (int)(35.0f + 20.0f * f11);
        e.a(f2, f3, f4, f5, f6 + 2.0f, restance.utils.GLStateManager(n6, n7, n8, 255), (0.55f + 0.1f * f11) * f8);
        float f12 = f2 + 5.0f;
        float f13 = f3 + (f5 - f7) / 2.0f;
        ResourceLocation resourceLocation2 = dynamicTexture != null ? resourceLocation : new ResourceLocation("textures/misc/unknown_server.png");
        e.a(matrixStack, resourceLocation2, f12, f13, f7, f7, 3.0f, f8);
        float f14 = f12 + f7 + 5.0f;
        int n9 = (int)(140.0f + 115.0f * f11);
        int n10 = restance.utils.GLStateManager(n9, n9, n9, n4);
        restance.utils.VertexHelper.b[16].a(matrixStack, string2, (double)Math.round(f14), (double)((float)Math.round(f13) + 2.0f), n10);
        restance.utils.VertexHelper.b[13].a(matrixStack, string3, (double)((float)Math.round(f14) + 0.5f), (double)((float)Math.round(f13 + restance.utils.VertexHelper.b[14].getHeight() + 1.0f) + 6.5f), n5);
    }

    private float[] b() {
        float f2 = 160.0f;
        float f3 = 28.0f;
        float f4 = 6.0f;
        float f5 = 6.0f;
        float f6 = f2 * 2.0f + f4;
        float f7 = Math.round(((float)this.width - f6) / 2.0f);
        float f8 = restance.utils.VertexHelper.b[16].getHeight();
        int n2 = 3;
        float f9 = restance.utils.VertexHelper.b[20].getHeight() + restance.utils.VertexHelper.b[14].getHeight() + 1.0f;
        float f10 = f8 + 5.0f + (float)n2 * (f3 + f5) - f5;
        float f11 = f8 + 5.0f + f3;
        float f12 = 20.0f;
        float f13 = f9 + 12.0f + f10 + 8.0f + f11 + 8.0f + f12;
        float f14 = restance.utils.VertexHelper.b[13].getHeight() * 2.0f + 10.0f;
        float f15 = Math.min(((float)this.height - f13) / 2.0f, (float)this.height - f13 - f14);
        f15 = Math.max(f15, 16.0f);
        float f16 = f15 + f9 + 12.0f;
        float f17 = f16 + f8 + 5.0f;
        float f18 = f17 + (float)n2 * (f3 + f5) - f5;
        float f19 = f18 + 8.0f + f8 + 5.0f;
        float f20 = f19 + f3 + 8.0f;
        return new float[]{f2, f3, f4, f5, f6, f7, f17, f19, f20};
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n2) {
        if (this.bw || this.cY > 0.01f) {
            if (!this.bw) {
                return true;
            }
            float f2 = 200.0f;
            float f3 = 95.0f;
            float f4 = ((float)this.width - f2) / 2.0f;
            float f5 = ((float)this.height - f3) / 2.0f;
            float f6 = 12.0f;
            float f7 = 8.0f;
            float f8 = restance.utils.VertexHelper.b[18].getHeight();
            float f9 = f2 - f6 * 2.0f;
            float f10 = 21.0f;
            float f11 = 21.0f;
            float f12 = (f9 - f7) / 2.0f;
            float f13 = f5 + f6 + f8 + f7;
            float f14 = f13 + f10 + f7;
            if (n2 == 0) {
                if (d2 >= (double)(f4 + f6) && d2 <= (double)(f4 + f6 + f12) && d3 >= (double)f14 && d3 <= (double)(f14 + f11)) {
                    this.bL();
                    return true;
                }
                float f15 = f4 + f6 + f12 + f7;
                if (d2 >= (double)f15 && d2 <= (double)(f15 + f12) && d3 >= (double)f14 && d3 <= (double)(f14 + f11)) {
                    this.ar = h[new Random().nextInt(h.length)] + new Random().nextInt(1500);
                    return true;
                }
                if (d2 >= (double)(f4 + f6) && d2 <= (double)(f4 + f2 - f6) && d3 >= (double)f13 && d3 <= (double)(f13 + f10)) {
                    this.bx = true;
                    return true;
                }
                if (d2 < (double)f4 || d2 > (double)(f4 + f2) || d3 < (double)f5 || d3 > (double)(f5 + f3)) {
                    this.bK();
                    return true;
                }
            }
            return true;
        }
        float[] fArray = this.b();
        float f16 = fArray[0];
        float f17 = fArray[1];
        float f18 = fArray[2];
        float f19 = fArray[3];
        float f20 = fArray[4];
        float f21 = fArray[5];
        float f22 = fArray[6];
        float f23 = fArray[7];
        float f24 = fArray[8];
        float f25 = f21;
        float f26 = f21 + f16 + f18;
        float f27 = this.cW;
        int n3 = 0;
        float f28 = f22;
        float f29 = f22 + 3.0f * (f17 + f19) - f19;
        for (restance.gui.PanelButton a2 : this.F) {
            boolean bl;
            int n4 = n3 % 2;
            int n5 = n3 / 2;
            float f30 = n4 == 0 ? f25 : f26;
            float f31 = f22 + (float)n5 * (f17 + f19) + f27 * (f17 + f19);
            if (f31 + f17 <= f28 || f31 >= f29) {
                ++n3;
                continue;
            }
            float f32 = restance.utils.VertexHelper.b[13].a("S") + 10.0f;
            float f33 = f30 + f16 - f32 - 4.0f;
            boolean bl2 = bl = d2 >= (double)(f33 - 2.0f) && d2 <= (double)(f33 + f32 + 2.0f) && d3 >= (double)f31 && d3 <= (double)(f31 + f17);
            if (n2 == 0 && bl) {
                String string = a2.ao;
                this.F.remove(a2);
                if (string.equals(this.ap)) {
                    this.ap = "";
                }
                c.d(this.F);
                this.N.remove(string);
                this.L.remove(string);
                this.M.remove(string);
                return true;
            }
            if (d2 >= (double)f30 && d2 <= (double)(f30 + f16) && d3 >= (double)f31 && d3 <= (double)(f31 + f17) && n2 == 0) {
                this.ap = a2.ao;
                this.bH();
            }
            ++n3;
        }
        float f34 = 20.0f;
        if (n2 == 0 && d2 >= (double)f25 && d2 <= (double)(f25 + f16) && d3 >= (double)f23 && d3 <= (double)(f23 + f17)) {
            this.minecraft.displayGuiScreen(new ConnectingScreen(this, this.minecraft, this.a));
            return true;
        }
        if (n2 == 0 && d2 >= (double)f26 && d2 <= (double)(f26 + f16) && d3 >= (double)f23 && d3 <= (double)(f23 + f17)) {
            this.minecraft.displayGuiScreen(new ConnectingScreen(this, this.minecraft, this.b));
            return true;
        }
        if (n2 == 0 && d2 >= (double)f21 && d2 <= (double)(f21 + f20) && d3 >= (double)f24 && d3 <= (double)(f24 + f34)) {
            this.bJ();
            return true;
        }
        return super.mouseClicked(d2, d3, n2);
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        if (this.bw || this.cY > 0.01f) {
            return true;
        }
        this.cV += (float)(d4 * 2.0);
        return super.mouseScrolled(d2, d3, d4);
    }

    @Override
    public boolean keyPressed(int n2, int n3, int n4) {
        if (this.bw) {
            if (n2 == 256) {
                this.bK();
                return true;
            }
            if (n2 == 257 || n2 == 335) {
                this.bL();
                return true;
            }
            if (n2 == 259 && !this.ar.isEmpty()) {
                this.ar = this.ar.substring(0, this.ar.length() - 1);
                return true;
            }
            return true;
        }
        if (n2 == 256) {
            this.a(new MainMenuScreen(true));
            return true;
        }
        if (n2 == 257 || n2 == 335) {
            this.bH();
            return true;
        }
        if (n2 == 261) {
            this.bI();
            return true;
        }
        return super.keyPressed(n2, n3, n4);
    }

    @Override
    public boolean charTyped(char c2, int n2) {
        if (this.bw && this.ar.length() < 32) {
            this.ar = this.ar + c2;
            return true;
        }
        return super.charTyped(c2, n2);
    }

    private static final class a {
        String ax;
        DynamicTexture texture;

        private a() {
        }
    }
}

