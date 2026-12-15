/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.darkmagician6.eventapi.EventManager;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
import net.minecraft.client.entity.player.ClientPlayerEntity;
import net.minecraft.client.gui.AbstractGui;
import net.minecraft.client.gui.IngameGui;
import net.minecraft.client.settings.AttackIndicatorStatus;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HandSide;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Vector4f;
import net.optifine.CustomItems;
import other.bot.Bot;
import other.bot.BotManager;
import restance.client.RestanceClient;
import restance.events.EventPush;
import restance.modules.render.Interface;
import restance.gui.GuiTheme.b;
import restance.gui.GuiColors;
import restance.utils.IClient;
import restance.utils.RenderState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class HudConfig
implements d {
    public static final int cz = 182;
    public static final int cA = 22;
    public static final int cB = 20;
    public static final int cC = 2;
    public static final int cD = 2;
    private static final float cw = 0.72f;
    private static final float cD = 6.0f;
    private static final float cF = 6.0f;
    private static final float cG = 0.75f;
    private static final float cH = 21.0f;
    private static final int cE = 13;
    private static final restance.utils.AnimationUtils E = new restance.utils.AnimationUtils(0.0f, 14.0f, restance.utils.EasingFunction.g);

    private f() {
    }

    public static boolean bC() {
        try {
            restance.module.Module b2 = a.a().a().a(w.class);
            return b2 != null && b2.isEnabled() && w.t.a("Хотбар") != null && w.t.a("Хотбар") != false;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static int h(int n2) {
        return n2 - 22 - 2;
    }

    public static int i(int n2) {
        int n3 = f.h(n2);
        float f2 = 11.52f;
        return n3 + Math.round((22.0f - f2) / 2.0f);
    }

    public static float a(int n2, float f2) {
        return (float)n2 / 2.0f - 91.0f + f2 * 20.0f;
    }

    public static int d(int n2, int n3) {
        return Math.round(f.a(n2, (float)n3) + 2.0f);
    }

    private static float t(float f2) {
        return f2 >= 7.5f ? 22.0f : 21.0f;
    }

    private static int a(float f2, int n2) {
        if (E.isAlive()) {
            return MathHelper.clamp(Math.round(f2), 0, 8);
        }
        return n2;
    }

    private static Vector4f a(int n2) {
        if (n2 == 0) {
            return new Vector4f(6.0f, 6.0f, 0.0f, 0.0f);
        }
        if (n2 == 8) {
            return new Vector4f(0.0f, 0.0f, 6.0f, 6.0f);
        }
        return new Vector4f(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(MatrixStack matrixStack, float f2) {
        HandSide handSide;
        float f3;
        float f4;
        float f5;
        float f6;
        ClientPlayerEntity clientPlayerEntity = Minecraft.player;
        Bot bot = null;
        for (Bot bot2 : BotManager.allBots) {
            if (f.g.renderViewEntity != bot2.connection.bot) continue;
            bot = bot2;
            break;
        }
        if (bot != null ? bot.connection.bot == null : clientPlayerEntity == null) {
            return;
        }
        AbstractClientPlayerEntity abstractClientPlayerEntity = bot != null ? bot.connection.bot : clientPlayerEntity;
        int n2 = g.getMainWindow().getScaledWidth();
        int n3 = g.getMainWindow().getScaledHeight();
        int n4 = n2 / 2;
        int n5 = n4 - 91;
        int n6 = f.h(n3);
        int n7 = f.i(n3) - 2;
        int n8 = b.a(c.LOGO);
        int n9 = restance.utils.MatrixHelper(n8, 0.1f);
        int n10 = restance.utils.GLStateManager(b.a(c.SEPARATOR), b.a(c.SEPARATOR) / 255.0f * 0.2f);
        int n11 = restance.utils.VertexHelper(255, 255, 255, 180);
        int n12 = bot != null ? bot.connection.bot.inventory.currentItem : clientPlayerEntity.inventory.currentItem;
        e.cQ();
        e.cS();
        try {
            int n13;
            e.a((float)n5, (float)n6, 182.0f, 22.0f, 6.0f, n9);
            for (n13 = 1; n13 < 9; ++n13) {
                float f7 = n5 + n13 * 20;
                e.a(matrixStack, f7, (float)n6 + 0.5f, 0.75f, 21.0f, n10);
            }
            n13 = restance.utils.VertexHelper(255, 255, 255, 30);
            for (int i2 = 0; i2 < 9; ++i2) {
                ItemStack itemStack;
                ItemStack itemStack2 = itemStack = bot != null ? bot.connection.bot.inventory.mainInventory.get(i2) : clientPlayerEntity.inventory.mainInventory.get(i2);
                if (!itemStack.isEmpty()) continue;
                String string = String.valueOf(i2 + 1);
                float f8 = f.a(n2, (float)i2);
                f6 = restance.utils.VertexHelper.b[18].a(string);
                f5 = restance.utils.VertexHelper.b[18].getHeight();
                f4 = f8 + (20.0f - f6) / 2.0f;
                f3 = (float)n6 + (22.0f - f5) / 2.0f;
                restance.utils.VertexHelper.b[18].a(matrixStack, string, (double)(f4 + 0.5f), (double)f3, n13);
            }
            E.E(n12);
            float f9 = E.getValue();
            float f10 = f.a(n2, f9);
            float f11 = f.t(f9);
            int n14 = f.a(f9, n12);
            e.a(f10, (float)n6, f11, 22.0f, f.a(n14), restance.utils.GLStateManager(n8, 0.18f));
        }
        finally {
            e.cT();
            e.cR();
        }
        RenderSystem.enableRescaleNormal();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        IngameGui ingameGui = f.g.ingameGUI;
        EventManager.call(new h_0(matrixStack, f2));
        CustomItems.setRenderOffHand(false);
        for (int i3 = 0; i3 < 9; ++i3) {
            ItemStack itemStack = bot != null ? bot.connection.bot.inventory.mainInventory.get(i3) : clientPlayerEntity.inventory.mainInventory.get(i3);
            int n15 = f.d(n2, i3);
            f.a(ingameGui, matrixStack, n15, n7, f2, abstractClientPlayerEntity, itemStack);
            if (itemStack.isEmpty() || itemStack.getCount() <= 1) continue;
            String string = String.valueOf(itemStack.getCount());
            f6 = restance.utils.VertexHelper.b[10].a(string);
            f5 = 11.52f;
            f4 = f.a(n2, (float)i3);
            f3 = (float)((int)f4) + (20.0f - f6) / 2.0f;
            float f12 = (float)(n6 + 22) - restance.utils.VertexHelper.b[10].getHeight() - 1.0f;
            restance.utils.VertexHelper.b[10].a(matrixStack, string, (double)(f3 + 6.0f), (double)f12, n11);
        }
        ItemStack itemStack = bot != null ? bot.connection.bot.getHeldItemOffhand() : clientPlayerEntity.getHeldItemOffhand();
        HandSide handSide2 = handSide = bot != null ? bot.connection.bot.getPrimaryHand().opposite() : clientPlayerEntity.getPrimaryHand().opposite();
        if (!itemStack.isEmpty()) {
            CustomItems.setRenderOffHand(true);
            if (handSide == HandSide.LEFT) {
                f.a(ingameGui, matrixStack, n4 - 91 - 26, n7, f2, abstractClientPlayerEntity, itemStack);
            } else {
                f.a(ingameGui, matrixStack, n4 + 91 + 10, n7, f2, abstractClientPlayerEntity, itemStack);
            }
            CustomItems.setRenderOffHand(false);
        }
        if (f.g.gameSettings.attackIndicator == AttackIndicatorStatus.HOTBAR) {
            float f13;
            float f14 = f13 = bot != null ? bot.connection.bot.getCooledAttackStrength(0.0f) : clientPlayerEntity.getCooledAttackStrength(0.0f);
            if (f13 < 1.0f) {
                int n16 = n7 + 4;
                int n17 = n4 + 91 + 6;
                if (handSide == HandSide.RIGHT) {
                    n17 = n4 - 91 - 22;
                }
                g.getTextureManager().bindTexture(AbstractGui.GUI_ICONS_LOCATION);
                int n18 = (int)(f13 * 19.0f);
                RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
                ingameGui.blit(matrixStack, n17, n16, 0, 94, 18, 18);
                ingameGui.blit(matrixStack, n17, n16 + 18 - n18, 18, 112 - n18, 18, n18);
            }
        }
        RenderSystem.disableRescaleNormal();
        RenderSystem.disableBlend();
    }

    public static void a(IngameGui ingameGui, MatrixStack matrixStack, int n2, int n3, float f2, PlayerEntity playerEntity, ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return;
        }
        float f3 = (float)itemStack.getAnimationsToGo() - f2;
        float f4 = (float)n2 + 10.0f;
        float f5 = (float)n3 + 8.0f;
        RenderSystem.pushMatrix();
        RenderSystem.translatef(f4, f5, 0.0f);
        if (f3 > 0.0f) {
            float f6 = 1.0f + f3 / 5.0f;
            RenderSystem.scalef(1.0f / f6, (f6 + 1.0f) / 2.0f, 1.0f);
        }
        RenderSystem.scalef(0.72f, 0.72f, 1.0f);
        RenderSystem.translatef(-f4, -f5, 0.0f);
        ingameGui.itemRenderer.renderItemAndEffectIntoGUI(playerEntity, itemStack, n2, n3);
        String string = itemStack.getCount() > 1 ? "" : null;
        ingameGui.itemRenderer.renderItemOverlayIntoGUI(f.g.fontRenderer, itemStack, n2, n3, string);
        RenderSystem.popMatrix();
    }
}

