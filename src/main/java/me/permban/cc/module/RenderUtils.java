/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.adl.nativeprotect.Native;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.platform.GlStateManager;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import net.minecraft.util.text.StringTextComponent;
import restance.gui.FontUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RenderUtils
extends Screen {
    private long lastClickTime = 0L;
    private static final long av = 250L;
    private boolean isScrolling = false;
    private int lastMouseY = 0;
    private int cP = 0;
    private final int cQ = 200;
    private Button a;
    private Button deleteButton;
    private static List<a> T = new ArrayList<a>();
    private static final List<a> U = new ArrayList<a>();
    private TextFieldWidget a;
    private a a = null;
    private static TextFieldWidget searchField;
    private final int cR = 45;
    private final int cS = 20;
    private int cT = 0xFFFFFF;
    private static final ResourceLocation t;
    private static final File c;

    public RenderUtils() {
        super(new StringTextComponent("Account Manager"));
        this.ce();
        this.cd();
    }

    @Override
    @Native
    public void init() {
        searchField = new TextFieldWidget(this.font, this.width / 2 - 100, 20, 200, 20, new StringTextComponent(""));
        searchField.setResponder(this::m);
        this.children.add(searchField);
        int n2 = 100;
        int n3 = 20;
        int n4 = this.height - 35;
        this.a = this.addButton(new Button(this.width / 2 - (n2 + 5) * 2, n4, n2, n3, new StringTextComponent("Login"), button -> this.bZ()));
        this.deleteButton = this.addButton(new Button(this.width / 2 - (n2 + 5), n4, n2, n3, new StringTextComponent("Delete"), button -> this.ca()));
        this.addButton(new Button(this.width / 2, n4, n2, n3, new StringTextComponent("Add Account"), button -> Minecraft.getInstance().displayGuiScreen(new c())));
        this.addButton(new Button(this.width / 2 + (n2 + 5), n4, n2, n3, new StringTextComponent("Отмена"), button -> Minecraft.getInstance().displayGuiScreen(new MainMenuScreen())));
        this.a = new TextFieldWidget(this.font, this.width / 2 - 150, 100, 300, 20, new StringTextComponent("Username"));
        this.a.setVisible(false);
        this.a.setMaxStringLength(16);
        this.children.add(this.a);
        T = new ArrayList<a>(U);
    }

    public void k(String string) {
        if (!this.l(string)) {
            return;
        }
        for (a a2 : U) {
            if (!a2.username.equalsIgnoreCase(string)) continue;
            return;
        }
        U.add(new a(string));
        this.cb();
    }

    @Override
    @Native
    public void render(MatrixStack matrixStack, int n2, int n3, float f2) {
        this.renderBackground(matrixStack);
        super.render(matrixStack, n2, n3, f2);
        this.a.active = this.a != null;
        this.deleteButton.active = this.a != null;
        String string = Minecraft.getInstance().getSession().getUsername();
        String string2 = "Account Management (" + string + ")";
        this.font.drawString(matrixStack, string2, (float)this.width / 2.0f - (float)this.font.getStringWidth(string2) / 2.0f, 8.0f, 0xFFFFFF);
        int n4 = 300;
        int n5 = this.width / 2 - n4 / 2;
        int n6 = 45;
        int n7 = 10;
        int n8 = this.cP / 20;
        int n9 = Math.min(T.size(), n8 + n7);
        int n10 = this.height - 35 - 20;
        restance.gui.RenderUtils.fill(matrixStack, n5, n6, n5 + n4, n6 + 200, Integer.MIN_VALUE);
        if (!T.isEmpty()) {
            for (int i2 = n8; i2 < n9; ++i2) {
                int n11;
                int n12;
                Object object;
                int n13 = n6 + (i2 - n8) * 20 - this.cP % 20;
                if (n13 + 20 <= n10) {
                    object = T.get(i2);
                    String string3 = ((a)object).username;
                    if (this.a != null && string3.equals(this.a.username)) {
                        restance.gui.RenderUtils.fill(matrixStack, n5, n13, n5 + n4, n13 + 20, new Color(124, 124, 125, 255).getRGB());
                        restance.gui.RenderUtils.fill(matrixStack, n5 + 1, n13 + 1, n5 + n4 - 1, n13 + 20 - 1, new Color(0, 0, 0, 255).getRGB());
                    }
                    Minecraft.getInstance().getTextureManager().bindTexture(t);
                    GlStateManager.enableBlend();
                    restance.gui.RenderUtils.drawScaledCustomSizeModalRect(n5 + 2, n13 + 2, 8.0f, 8.0f, 8.0f, 8.0f, 16.0f, 16.0f, 64.0f, 64.0f);
                    GlStateManager.disableBlend();
                    n12 = string3.equals(string) ? 65280 : 0xFFFFFF;
                    restance.gui.RenderUtils.drawString(matrixStack, this.font, string3, n5 + 21, n13 + 6, n12);
                }
                if (T.size() > n7) {
                    int n14 = 200 * n7 / T.size();
                    int n15 = n6 + this.cP * (200 - n14) / (T.size() * 20 - 200);
                    restance.gui.RenderUtils.fill(matrixStack, n5 + n4 + 2, n15, n5 + n4 + 6, n15 + n14, -1);
                }
                object = "Find Account...";
                int n16 = this.width / 2 - this.font.getStringWidth((String)object) / 2 - 60;
                n12 = 26;
                if (!searchField.isFocused()) {
                    this.font.drawString(matrixStack, (String)object, n16, n12, 0xCCCCCC);
                }
                if ((n11 = 40000 / (T.size() * 20)) < 200) {
                    restance.gui.RenderUtils.fill(matrixStack, n5 + n4 + 2, n6, n5 + n4 + 6, n6 + 200, -16777216);
                    restance.gui.RenderUtils.fill(matrixStack, n5 + n4 + 2, n6 + this.cP * 200 / (T.size() * 20), n5 + n4 + 6, n6 + this.cP * 200 / (T.size() * 20) + n11, -1);
                }
                if (n2 < n5 || n2 >= n5 + n4 || n3 < n13 || n3 >= n13 + 20) continue;
                restance.gui.RenderUtils.fill(matrixStack, n5 + 2, n13 + 2, n5 + 18, n13 + 18, new Color(0, 0, 0, 100).getRGB());
            }
        } else {
            String string4 = "Accounts not found!";
            this.font.drawString(matrixStack, string4, (float)this.width / 2.0f - (float)this.font.getStringWidth(string4) / 2.0f, n6 + 20, 0xFFFFFF);
        }
        searchField.render(matrixStack, n2, n3, f2);
        if (this.a.getVisible()) {
            this.a.render(matrixStack, n2, n3, f2);
        }
    }

    @Native
    public static void drawScaledCustomSizeModalRect(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = 1.0f / f10;
        float f13 = 1.0f / f11;
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuffer();
        bufferBuilder.begin(7, DefaultVertexFormats.POSITION_TEX);
        bufferBuilder.pos(f2, f3 + f9, 0.0).tex(f4 * f12, (f5 + f7) * f13).endVertex();
        bufferBuilder.pos(f2 + f8, f3 + f9, 0.0).tex((f4 + f6) * f12, (f5 + f7) * f13).endVertex();
        bufferBuilder.pos(f2 + f8, f3, 0.0).tex((f4 + f6) * f12, f5 * f13).endVertex();
        bufferBuilder.pos(f2, f3, 0.0).tex(f4 * f12, f5 * f13).endVertex();
        tessellator.draw();
    }

    @Override
    @Native
    public boolean mouseClicked(double d2, double d3, int n2) {
        int n3 = 300;
        int n4 = this.width / 2 - n3 / 2;
        int n5 = 10;
        int n6 = this.cP / 20;
        int n7 = Math.min(T.size(), n6 + n5);
        int n8 = this.height - 35 - 20;
        if (n2 == 0) {
            long l2 = System.currentTimeMillis();
            for (int i2 = n6; i2 < n7; ++i2) {
                int n9 = 45 + (i2 - n6) * 20 - this.cP % 20;
                if (n9 + 20 > n8 || !(d2 >= (double)n4) || !(d2 < (double)(n4 + n3)) || !(d3 >= (double)n9) || !(d3 < (double)(n9 + 20))) continue;
                this.a = T.get(i2);
                this.cT = 0xFFFF00;
                if (l2 - this.lastClickTime < 250L) {
                    this.bZ();
                }
                this.lastClickTime = l2;
                return true;
            }
        }
        return super.mouseClicked(d2, d3, n2);
    }

    @Override
    @Native
    public boolean mouseReleased(double d2, double d3, int n2) {
        if (this.isScrolling) {
            this.isScrolling = false;
            return true;
        }
        return super.mouseReleased(d2, d3, n2);
    }

    @Override
    public boolean mouseDragged(double d2, double d3, int n2, double d4, double d5) {
        if (this.isScrolling) {
            int n3 = (int)d3 - this.lastMouseY;
            this.cP -= n3;
            this.cP = Math.max(0, Math.min(this.cP, T.size() * 20 - 200));
            this.lastMouseY = (int)d3;
            return true;
        }
        return super.mouseDragged(d2, d3, n2, d4, d5);
    }

    private void m(String string) {
        if (string.isEmpty()) {
            T = new ArrayList<a>(U);
        } else {
            T.clear();
            for (a a2 : U) {
                if (!a2.username.toLowerCase().contains(string.toLowerCase())) continue;
                T.add(a2);
            }
        }
    }

    private void bZ() {
        if (this.a != null) {
            Minecraft.getInstance().session = new Session(this.a.username, "", "", "mojang");
            this.cT = 65280;
        }
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        if (this.a(d2, d3)) {
            this.cP -= (int)d4 * 20;
            int n2 = Math.max(0, T.size() * 20 - 200);
            this.cP = Math.max(0, Math.min(this.cP, n2));
            return true;
        }
        return super.mouseScrolled(d2, d3, d4);
    }

    private boolean a(double d2, double d3) {
        int n2 = 300;
        int n3 = this.width / 2 - n2 / 2;
        int n4 = 45;
        return d2 >= (double)n3 && d2 < (double)(n3 + n2) && d3 >= (double)n4 && d3 < (double)(n4 + 200);
    }

    private void ca() {
        if (this.a != null) {
            U.remove(this.a);
            this.cb();
            this.a = null;
        }
    }

    private boolean l(String string) {
        if (string.length() < 3 || string.length() > 16) {
            return false;
        }
        return string.matches("[a-zA-Z0-9_]+");
    }

    private void cb() {
        try (PrintWriter printWriter = new PrintWriter("accounts.txt");){
            HashSet<String> hashSet = new HashSet<String>();
            for (a a2 : U) {
                if (!hashSet.add(a2.username.toLowerCase()) || !this.l(a2.username)) continue;
                printWriter.println(a2.username);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void cc() {
        if (U == null || U.isEmpty()) {
            return;
        }
        a a2 = U.get(U.size() - 1);
        if (!this.l(a2.username)) {
            return;
        }
        try (PrintWriter printWriter = new PrintWriter("last_account.txt");){
            printWriter.println(a2.username);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void cd() {
        try (BufferedReader bufferedReader = Files.newBufferedReader(c.toPath(), StandardCharsets.UTF_8);){
            String string;
            String string2 = null;
            while ((string = bufferedReader.readLine()) != null) {
                string2 = string.trim();
            }
            if (string2 != null) {
                Minecraft.getInstance().session = new Session(string2, "", "", "mojang");
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void ce() {
        File file = new File("accounts.txt");
        if (file.exists()) {
            try (Scanner scanner = new Scanner(file);){
                U.clear();
                HashSet<String> hashSet = new HashSet<String>();
                while (scanner.hasNextLine()) {
                    String string = scanner.nextLine();
                    if (!hashSet.add(string.toLowerCase()) || !this.l(string)) continue;
                    U.add(new a(string));
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (searchField != null) {
            this.m(searchField.getText());
        }
    }

    @Override
    public void onClose() {
        this.cb();
        super.onClose();
    }

    static {
        t = new ResourceLocation("textures/entity/steve.png");
        c = new File("last_account.txt");
    }

    private static class a {
        String username;

        a(String string) {
            this.username = string;
        }
    }
}

