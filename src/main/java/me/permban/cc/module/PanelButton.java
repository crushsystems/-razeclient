/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.util.ResourceLocation;

public class PanelButton {
    public String ao = "";
    public long aj;
    public ResourceLocation p;

    public a(String string) {
        this(string, System.currentTimeMillis());
    }

    public a(String string, long l2) {
        this.ao = string;
        this.aj = l2;
        UUID uUID = UUID.nameUUIDFromBytes(("OfflinePlayer:" + string).getBytes(StandardCharsets.UTF_8));
        this.p = DefaultPlayerSkin.getDefaultSkin(uUID);
    }

    public void bE() {
        UUID uUID = UUID.nameUUIDFromBytes(("OfflinePlayer:" + this.ao).getBytes(StandardCharsets.UTF_8));
        restance.utils.ColorManager.a.a(() -> {
            UUID uUID2;
            try {
                uUID2 = a.a(this.ao);
            }
            catch (IOException iOException) {
                uUID2 = uUID;
            }
            UUID uUID3 = uUID2;
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft == null) {
                return;
            }
            minecraft.execute(() -> minecraft.getSkinManager().loadProfileTextures(new GameProfile(uUID3, this.ao), (type, resourceLocation, minecraftProfileTexture) -> {
                if (type == MinecraftProfileTexture.Type.SKIN) {
                    this.p = resourceLocation;
                }
            }, false));
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static UUID a(String string) throws IOException {
        try (InputStreamReader inputStreamReader = new InputStreamReader(new URL("https://api.mojang.com/users/profiles/minecraft/" + string).openStream(), StandardCharsets.UTF_8);){
            JsonObject jsonObject = new Gson().fromJson((Reader)inputStreamReader, JsonObject.class);
            if (jsonObject == null || !jsonObject.has("id")) {
                UUID uUID = UUID.nameUUIDFromBytes(("OfflinePlayer:" + string).getBytes(StandardCharsets.UTF_8));
                return uUID;
            }
            String string2 = jsonObject.get("id").getAsString();
            String string3 = string2.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5");
            UUID uUID = UUID.fromString(string3);
            return uUID;
        }
        catch (Throwable throwable3) {
            return UUID.nameUUIDFromBytes(("OfflinePlayer:" + string).getBytes(StandardCharsets.UTF_8));
        }
    }
}

