/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import restance.gui.RenderUtils;
import restance.gui.GLUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FontUtils
extends Screen {
    private TextFieldWidget a;
    private Button a;
    private Button b;
    private int cV = 200;
    private int cW = 20;
    private int cX = 50;
    private int cY = 150;
    String aF = Minecraft.getInstance().getSession().getUsername();
    a a = new a();

    public FontUtils() {
        super(new StringTextComponent("Add New Account"));
    }

    @Override
    public void init(Minecraft minecraft, int n2, int n3) {
        super.init(minecraft, n2, n3);
        int n4 = this.width / 2 - this.cV / 2;
        int n5 = this.height / 2 - 60;
        int n6 = n5 + 25;
        this.a = new d(this, this.font, n4, n5, this.cV, 20, (ITextComponent)new StringTextComponent("Account"));
        this.a.setMaxStringLength(16);
        this.addButton(this.a);
        this.a = new Button(n4, n6, this.cY, this.cW, new StringTextComponent("Login"), button -> {
            String string = this.a.getText().trim();
            if (!string.isEmpty()) {
                this.a.k(string);
                Minecraft.getInstance().displayGuiScreen(new a());
            }
        });
        this.addButton(this.a);
        this.b = new Button(n4 + this.cY, n6, this.cX, this.cW, new StringTextComponent("Random"), button -> {
            Random random = new Random();
            String string = "Restance" + (100 + random.nextInt(899));
            this.a.setText(string);
        });
        this.addButton(this.b);
        Button button2 = new Button(n4, n6 + 25, this.cV, this.cW, new StringTextComponent("Отмена"), button -> Minecraft.getInstance().displayGuiScreen(new a()));
        this.addButton(button2);
    }

    @Override
    public void tick() {
        super.tick();
        this.a.tick();
        this.a.active = this.a.getText().trim().length() >= 3;
    }

    @Override
    public boolean keyPressed(int n2, int n3, int n4) {
        if (this.a.isFocused() && Screen.hasControlDown() && n2 == 86) {
            String string = Minecraft.getInstance().keyboardListener.getClipboardString();
            if (string != null) {
                string = string.replaceAll("[^a-zA-Z0-9_]", "");
                this.a.writeText(string);
            }
            return true;
        }
        return super.keyPressed(n2, n3, n4);
    }

    @Override
    public void render(MatrixStack matrixStack, int n2, int n3, float f2) {
        this.renderDirtBackground(0);
        super.render(matrixStack, n2, n3, f2);
        this.a.render(matrixStack, n2, n3, f2);
        this.a.render(matrixStack, n2, n3, f2);
        this.b.render(matrixStack, n2, n3, f2);
        if (this.a.getText().isEmpty()) {
            c.drawString(matrixStack, this.font, "Enter name...", this.width / 2 - this.cV / 2, this.height / 2 - 75, 0xCCCCCC);
        }
        if (!this.a.getText().isEmpty()) {
            c.drawString(matrixStack, this.font, "Enter name", this.width / 2 - this.cV / 2, this.height / 2 - 75, 0xCCCCCC);
        }
        if (this.a(this.a, n2, n3)) {
            if (!this.a.active) {
                this.renderTooltip(matrixStack, new StringTextComponent("Enter at least 3 characters"), n2, n3);
            } else {
                this.renderTooltip(matrixStack, new StringTextComponent("Click to login"), n2, n3);
            }
        }
        if (this.a(this.b, n2, n3)) {
            this.renderTooltip(matrixStack, new StringTextComponent("Click to generate a random username"), n2, n3);
        }
        c.drawCenteredString(matrixStack, this.font, "Login account info", this.width / 2, 10, 0xFFFFFF);
    }

    private boolean a(Button button, int n2, int n3) {
        int n4 = button.x;
        int n5 = button.y;
        int n6 = button.x + button.getWidth();
        int n7 = button.y + button.getHeightRealms();
        return n2 >= n4 && n3 >= n5 && n2 < n6 && n3 < n7;
    }
}

