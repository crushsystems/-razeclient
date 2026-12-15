/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.List;
import net.minecraft.client.Minecraft;
import restance.gui.PanelButton;

public class PanelSlider {
    private static final File a = new File(Minecraft.getInstance().gameDir, "restance");
    private static final File b = new File(a, "alts.txt");

    public static void c(List<a> list) {
        try {
            if (!a.exists()) {
                a.mkdirs();
            }
            if (!b.exists()) {
                b.createNewFile();
                return;
            }
            c.e(list);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void d(List<a> list) {
        try {
            if (!a.exists()) {
                a.mkdirs();
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (a a2 : list) {
                stringBuilder.append(a2.ao).append(":").append(a2.aj).append("\n");
            }
            Files.write(b.toPath(), stringBuilder.toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void e(List<a> list) {
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(b), StandardCharsets.UTF_8));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                String string2;
                String[] stringArray;
                if (string.isEmpty() || !string.contains(":") || (stringArray = string.split(":")).length < 2 || (string2 = stringArray[0].trim()).isEmpty()) continue;
                long l2 = System.currentTimeMillis();
                try {
                    l2 = Long.parseLong(stringArray[1].trim());
                }
                catch (Exception exception) {
                    // empty catch block
                }
                list.add(new a(string2, l2));
            }
            c.f(list);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void f(List<a> list) {
        if (list.isEmpty()) {
            return;
        }
        new Thread(() -> {
            for (a a2 : list) {
                try {
                    Thread.sleep(450L);
                }
                catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    return;
                }
                a2.bE();
            }
        }, "AltManager-SkinLoader").start();
    }
}

