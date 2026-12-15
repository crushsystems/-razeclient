/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.minecraft.item.Items;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.ListNBT;
import restance.module.SettingBase.f;

public final class SettingRenderer {
    private static final List<f> N = new ArrayList<f>();
    private static final List<f> O = new ArrayList<f>();

    private static void c(f f2) {
        System.out.println("Добавлен предмет в Spooky тайм: " + f2.getName());
        N.add(f2);
    }

    private static void d(f f2) {
        O.add(f2);
    }

    public static String a(f f2) {
        String string;
        if (f2 == null) {
            return null;
        }
        if (restance.modules.player.AutoBuy.a != null && !restance.modules.player.AutoBuy.a.B.d("Холиворлд") && (string = f2.getName()).contains("Прогрузчик чанков")) {
            if (string.contains("[1x1]")) {
                return "Прогрузчик чанков 1x1";
            }
            if (string.contains("[3x3]")) {
                return "Прогрузчик чанков 3x3";
            }
            if (string.contains("[5x5]")) {
                return "Прогрузчик чанков 5x5";
            }
        }
        return f2.f() != null ? f2.f() : f2.getName();
    }

    private static void a(f f2, String string) {
        CompoundNBT compoundNBT = new CompoundNBT();
        if ((string = string.replaceAll("\\s+", "")).length() > 20) {
            compoundNBT.putUniqueId("Id", UUID.randomUUID());
            CompoundNBT compoundNBT2 = new CompoundNBT();
            ListNBT listNBT = new ListNBT();
            CompoundNBT compoundNBT3 = new CompoundNBT();
            compoundNBT3.putString("Value", string);
            listNBT.add(compoundNBT3);
            compoundNBT2.put("textures", listNBT);
            compoundNBT.put("Properties", compoundNBT2);
        } else {
            compoundNBT.putUniqueId("Id", UUID.randomUUID());
            compoundNBT.putString("Name", string);
        }
        f2.getItemStack().getOrCreateTag().put("SkullOwner", compoundNBT);
    }

    public static List<f> getItems() {
        if (restance.modules.player.AutoBuy.a != null && restance.modules.player.AutoBuy.a.B.d("Холиворлд")) {
            return Collections.unmodifiableList(O);
        }
        return Collections.unmodifiableList(N);
    }

    public static f b(String string) {
        if (string == null) {
            return null;
        }
        for (f f2 : b.getItems()) {
            if (!f2.getName().equalsIgnoreCase(string)) continue;
            return f2;
        }
        return null;
    }

    static {
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман Карателя", false).a(new String[]{"Несёт строгий приговор"}));
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман Крушителя", false).a(new String[]{"Легендарный символ"}));
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман Ярости", false).a(new String[]{"Чистая, дикая агрессия"}));
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман Мрака", false).a(new String[]{"Мрак сгущается рядом"}));
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман Демона", false).a(new String[]{"Печать разжигает ярость"}));
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман Тирана", false).a(new String[]{"Тиран подавляет слабых"}));
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман вихря", false).a(new String[]{"Вихарь не знает покоя"}));
        f f2 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Эрида", false).a(new String[]{"Холод Эриды"});
        b.a(f2, "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJ0aGVEZXZKYWRlIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzZlNGUyZjEwNDdmM2VjNmU5ZTQ1OTE4NDczOWUzM2I3YzFmYzYzYWQ4MjAyYmRhYjlmMDI0NTA4YWRkMjNlNWIiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==");
        b.c(f2);
        String string = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJTcGhlcmVBdGhlbmEiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTNmOWVlZGEzYmEyM2ZlMTQyM2M0MDM2ZTdkZDBhNzQ0NjFkZmY5NmJhZGM1YjJmMmI5ZmFhN2NjMTZmMzgyZiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9".replaceAll("\\s+", "");
        f f3 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Афины", false).a(new String[]{string});
        b.a(f3, string);
        b.c(f3);
        f f4 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Титана", false).a(new String[]{"Мощь Титанов крепка"});
        b.a(f4, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODFlOTY5ODQ1OGI3ODQxYzk2YWU0ZjI0ZWM4NGFlMDE3MjQxMDA2NDFjNTY0ZTJhN2IxODVmNDA2ZThlZDIzIn19fQ==");
        b.c(f4);
        f f5 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Ареса", false).a(new String[]{"Дух Ареса"});
        b.a(f5, "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzc3NDI1NSwKICAicHJvZmlsZUlkIiA6ICJhYWMxYjA2OWNkMjE0NWE2ODNlNzQxNzE4MDcxMGU4MiIsCiAgInByb2ZpbGVOYW1lIiA6ICJqdXNhbXUiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzE2YWRjNmJhZmNiNTdmZDcwN2RlZTdkZDZhNzM2ZmUxMjY3MTFkNTNhMWZkNmNlNzg5ZGE0MWIzYmUxM2YyYSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9");
        b.c(f5);
        f f6 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Бестии", false).a(new String[]{"Звериная дикая"});
        b.a(f6, "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0MzgzNDkzMCwKICAicHJvZmlsZUlkIiA6ICI1MzUzNWIxN2M0ZDY0NWQ0YWUwY2U2ZjM4Zjk0NTFjYSIsCiAgInByb2ZpbGVOYW1lIiA6ICJVYml2aXMiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTQxMWFjMTczODFiOWZjZTliYWIzYzcyYWZkYjdmMTk4NTcwZGFmNDczMmJkODExZDMxYzIyN2Q4MGZhMzliMSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9");
        b.c(f6);
        f f7 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Гидры", false).a(new String[]{"Живучесть тёмных глубин"});
        b.a(f7, "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODUzMjE4MywKICAicHJvZmlsZUlkIiA6ICI1OGZmZWI5NTMxNGQ0ODcwYTQwYjVjYjQyZDRlYTU5OCIsCiAgInByb2ZpbGVOYW1lIiA6ICJTa2luREJuZXQiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UzYzExOGQ2OTZkOTEwZTU0ZGUwMmNhNGQ4MDc1NDNmOWIxOGMwMDhjOTgzOGQyZmY2OTM3NzYyMmZiMWQzMiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9");
        b.c(f7);
        f f8 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Хаоса", false).a(new String[]{"Хаос искажает"});
        b.a(f8, "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODY0MTkwMCwKICAicHJvZmlsZUlkIiA6ICIxNzRjZmRiNGEzY2I0M2I1YmZjZGU0MjRjM2JiMmM2ZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJtYXJhZWwxOCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lN2E3YWU3Y2RjZjYxNmU4YjdhNDIyMWE2MjFiMjQzNTc1M2M2MGVkNmEyNThlYTA2MGRhZTMwMDJmZmU5ZTI4IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0=");
        b.c(f8);
        f f9 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера сатира", false).a(new String[]{"Шёпот Сатира"});
        b.a(f9, "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODYwODUyOCwKICAicHJvZmlsZUlkIiA6ICJkMTQ4NjFiM2UwZmM0Njk5OTFlMTcyNTllMzdiZjZhZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJyYXhpdG9jbCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS83NzFhOWE0OThiNGZhNWVjNDkzNjJmOWJjODhlZGE0ZjUyYjA0ZGU0OWQ3NWFhM2NhMzMyYTFmZWExYWEwZTU3IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0");
        b.c(f9);
        b.c(new f(Items.TRIPWIRE_HOOK.getDefaultInstance(), "Отмычка к Сферам", false).a(new String[]{"Этой отмычкой можно"}).a(new String[]{"Открыть хранилище"}).a(new String[]{"С Сферами"}));
        b.c(new f(Items.NETHERITE_SCRAP.getDefaultInstance(), "Трапка", false).a(new String[]{"Нерушимая клетка"}).a(new String[]{"15 секунд"}));
        b.c(new f(Items.SUGAR.getDefaultInstance(), "Явная пыль", false).a(new String[]{"Световая вспышка"}).a(new String[]{"Радиус: 10 блоков"}));
        b.c(new f(Items.ENDER_EYE.getDefaultInstance(), "Дезориентация", false).a(new String[]{"Звуковая волна"}).a(new String[]{"Радиус: 10 блоков"}));
        f f10 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Крабсбургер", false).a(new String[]{"Обменяй крабсбургер"}).a(new String[]{"/warp SpongeBob"});
        b.a(f10, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWFlNWQ2NTZjNjM1Mjc4MjJjMjE3ZjQyNjdkYTBiNzUyNmU2NTQyNTRiNDFlNDA3N2VhNjc3YmM3Nzg2M2M1YiJ9fX0=");
        b.c(f10);
        b.c(new f(Items.DRAGON_HEAD.getDefaultInstance(), "Голова Дракона", false));
        b.c(new f(Items.BEACON.getDefaultInstance(), "Маяк", false));
        b.c(new f(Items.SPAWNER.getDefaultInstance(), "Спавнер", false));
        b.c(new f(Items.WITHER_SKELETON_SKULL.getDefaultInstance(), "Череп визер скелета", false));
        f f11 = new f(Items.VILLAGER_SPAWN_EGG.getDefaultInstance(), "Яйцо жителя", false);
        f11.a("яйцо призыва крестьянина");
        b.c(f11);
        f f12 = new f(Items.ZOMBIE_VILLAGER_SPAWN_EGG.getDefaultInstance(), "Яйцо зомби-жителя", false);
        f12.a("яйцо призыва зомби-крестьянина");
        b.c(f12);
        b.c(new f(Items.NETHERITE_SWORD.getDefaultInstance(), "Меч", false));
        b.c(new f(Items.NETHERITE_PICKAXE.getDefaultInstance(), "Молот Тора", false).a(new String[]{"Молот Тора"}));
        b.c(new f(Items.GOLDEN_PICKAXE.getDefaultInstance(), "Божье Касание", false).a(new String[]{"Божье Касание"}).a(new String[]{"Может добыть спавнер"}));
        b.c(new f(Items.NETHERITE_AXE.getDefaultInstance(), "Топор", false));
        b.c(new f(Items.CROSSBOW.getDefaultInstance(), "Арбалет Крушителя", false).a(new String[]{"Арбалет Крушителя"}));
        b.c(new f(Items.TRIDENT.getDefaultInstance(), "Трезубец крушителя", false).a(new String[]{"Трезубец крушителя"}));
        b.c(new f(Items.NETHERITE_SWORD.getDefaultInstance(), "Полуночный меч", false).a(new String[]{"Полуночный меч"}));
        b.c(new f(Items.NETHERITE_HELMET.getDefaultInstance(), "Шлем Крушителя", false).a(new String[]{"Оригинальный предмет"}).a("protection", 5));
        b.c(new f(Items.NETHERITE_CHESTPLATE.getDefaultInstance(), "Нагрудник Крушителя", false).a(new String[]{"Оригинальный предмет"}).a("protection", 5));
        b.c(new f(Items.NETHERITE_LEGGINGS.getDefaultInstance(), "Поножи Крушителя", false).a(new String[]{"Оригинальный предмет"}).a("protection", 5));
        b.c(new f(Items.NETHERITE_BOOTS.getDefaultInstance(), "Ботинки Крушителя", false).a(new String[]{"Оригинальный предмет"}).a("protection", 5));
        b.c(new f(Items.POTION.getDefaultInstance(), "Зелье", false));
        b.c(new f(Items.SPLASH_POTION.getDefaultInstance(), "Святая Вода", false).a(new String[]{"Святая Вода"}));
        b.c(new f(Items.SPLASH_POTION.getDefaultInstance(), "Зелье Палладина", false).a(new String[]{"Прилив здоровья III"}).a(new String[]{"Невидимость III"}));
        b.c(new f(Items.SPLASH_POTION.getDefaultInstance(), "Зелье Радиации", false).a(new String[]{"Иссушение"}).a(new String[]{"Голод V"}));
        b.c(new f(Items.SPLASH_POTION.getDefaultInstance(), "Зелье Ассасина", false).a(new String[]{"Сила IV"}).a(new String[]{"Спешка"}));
        b.c(new f(Items.SPLASH_POTION.getDefaultInstance(), "Зелье Гнева", false).a(new String[]{"Сила V"}).a(new String[]{"Замедление IV"}));
        b.c(new f(Items.SPLASH_POTION.getDefaultInstance(), "Снотворное", false).a(new String[]{"Слепота"}).a(new String[]{"Иссушение III"}));
        b.c(new f(Items.SNOWBALL.getDefaultInstance(), "Хлопушка", false).a(new String[]{"Хлопушка"}));
        b.c(new f(Items.ARROW.getDefaultInstance(), "Мучительная стрела", false).a(new String[]{"Мучительная стрела"}));
        b.c(new f(Items.ARROW.getDefaultInstance(), "Кровавая стрела", false).a(new String[]{"Кровавая стрела"}));
        b.c(new f(Items.EMERALD_ORE.getDefaultInstance(), "Изумрудная руда", false));
        b.c(new f(Items.GUNPOWDER.getDefaultInstance(), "Порох", false));
        b.c(new f(Items.CREEPER_SPAWN_EGG.getDefaultInstance(), "Загадочное яйцо (Крипер)", false).a(new String[]{"Брутальный пиглин"}));
        b.c(new f(Items.WITCH_SPAWN_EGG.getDefaultInstance(), "Загадочное яйцо (Ведьма)", false).a(new String[]{"Брутальный пиглин"}));
        b.c(new f(Items.SPAWNER.getDefaultInstance(), "Загадочный спавнер", false).a(new String[]{"Брутальный пиглин"}));
        b.c(new f(Items.ELYTRA.getDefaultInstance(), "Элитры", false));
        b.c(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Тотем бессмертия", false));
        b.c(new f(Items.GOLDEN_APPLE.getDefaultInstance(), "Золотое яблоко", false));
        b.c(new f(Items.ENCHANTED_GOLDEN_APPLE.getDefaultInstance(), "Зачарованное золотое яблоко", false));
        b.c(new f(Items.GOLDEN_CARROT.getDefaultInstance(), "Золотая морковь", false));
        b.c(new f(Items.DIAMOND.getDefaultInstance(), "Алмаз", false));
        b.c(new f(Items.IRON_INGOT.getDefaultInstance(), "Железный слиток", false));
        b.c(new f(Items.GOLD_INGOT.getDefaultInstance(), "Золотой слиток", false));
        b.c(new f(Items.EMERALD.getDefaultInstance(), "Изумруд", false));
        b.c(new f(Items.NETHERITE_INGOT.getDefaultInstance(), "Незеритовый слиток", false));
        b.c(new f(Items.NETHERITE_SCRAP.getDefaultInstance(), "Незеритовый лом", false));
        b.c(new f(Items.IRON_BLOCK.getDefaultInstance(), "Железный блок", false));
        b.c(new f(Items.GOLD_BLOCK.getDefaultInstance(), "Золотой блок", false));
        b.c(new f(Items.DIAMOND_BLOCK.getDefaultInstance(), "Алмазный блок", false));
        b.c(new f(Items.EMERALD_BLOCK.getDefaultInstance(), "Изумрудный блок", false));
        b.c(new f(Items.ANCIENT_DEBRIS.getDefaultInstance(), "Древние обломки", false));
        b.c(new f(Items.BEACON.getDefaultInstance(), "Маяк (Обычный)", false));
        b.c(new f(Items.ENDER_PEARL.getDefaultInstance(), "Эндер-жемчуг", false));
        b.c(new f(Items.FIREWORK_ROCKET.getDefaultInstance(), "Фейерверк", false));
        b.c(new f(Items.CHORUS_FRUIT.getDefaultInstance(), "Хорус", false));
        b.c(new f(Items.STRUCTURE_BLOCK.getDefaultInstance(), "Прогрузчик чанков [1x1]", false).a("Прогрузчик чанков 1x1"));
        b.c(new f(Items.STRUCTURE_BLOCK.getDefaultInstance(), "Прогрузчик чанков [3x3]", false).a("Прогрузчик чанков 3x3"));
        b.c(new f(Items.STRUCTURE_BLOCK.getDefaultInstance(), "Прогрузчик чанков [5x5]", false).a("Прогрузчик чанков 5x5"));
        b.c(new f(Items.JIGSAW.getDefaultInstance(), "Блок дамагер", false).a(new String[]{"● Каст: Нанесение урона"}).a(new String[]{"● Радиус: 1,5 блока"}));
        b.c(new f(Items.SOUL_LANTERN.getDefaultInstance(), "Проклятая душа", false).a(new String[]{"Обменяй души на ценные"}).a(new String[]{"ресурсы у Собирателя душ"}).a(new String[]{"/warp soulcollector"}));
        b.c(new f(Items.PAPER.getDefaultInstance(), "Драконий скин", false).a(new String[]{"Используя этот предмет"}).a(new String[]{"Вы его расходуете"}).a(new String[]{"и получаете Драконий скин взамен"}).a(new String[]{"[ПКМ] чтобы использовать x1 скин"}).a(new String[]{"[SHIFT+ПКМ] чтобы использовать все скины"}).a(new String[]{"Предмет нужно держать в руке"}));
        b.c(new f(Items.SHULKER_BOX.getDefaultInstance(), "Шалкеровый ящик", false));
        b.c(new f(Items.DRAGON_EGG.getDefaultInstance(), "Яйцо дракона", false));
        b.d(new f(Items.EMERALD_ORE.getDefaultInstance(), "Изумрудная руда", false));
        b.d(new f(Items.GOLDEN_APPLE.getDefaultInstance(), "Золотое яблоко", false));
        b.d(new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера Цербера", false).a(new String[]{"Сфера Цербера"}).a(new String[]{"Спешка I"}).a(new String[]{"Урон V"}));
        b.d(new f(Items.NETHERITE_SWORD.getDefaultInstance(), "меч eternity", false).a("sharpness", 7).a(new String[]{"ᴇᴛᴇʀɴɪᴛʏ"}).a(new String[]{"Богач"}));
        b.d(new f(Items.NETHERITE_PICKAXE.getDefaultInstance(), "Кирка eternity", false).a(new String[]{"Кирка ᴇᴛᴇʀɴɪᴛʏ"}).a("efficiency", 10).a(new String[]{"Бур II"}));
        b.d(new f(Items.GOLDEN_HELMET.getDefaultInstance(), "Шлем солнца", false).a(new String[]{"Шлем солнца"}).a(new String[]{"Непробиваемый II"}).a("protection", 5).a("blast_protection", 5).a("projectile_protection", 5));
        b.d(new f(Items.NETHERITE_CHESTPLATE.getDefaultInstance(), "Нагрудник eternity", false).a(new String[]{"Непробиваемый I"}).a("protection", 5).a(new String[]{"ᴇᴛᴇʀɴɪᴛʏ"}).a("unbreaking", 4));
        b.d(new f(Items.NETHERITE_LEGGINGS.getDefaultInstance(), "Поножи eternity", false).a(new String[]{"Непробиваемый I"}).a("protection", 5).a(new String[]{"ᴇᴛᴇʀɴɪᴛʏ"}).a("unbreaking", 4));
        b.d(new f(Items.NETHERITE_BOOTS.getDefaultInstance(), "Ботинки eternity", false).a(new String[]{"Непробиваемый I"}).a("protection", 5).a(new String[]{"ᴇᴛᴇʀɴɪᴛʏ"}).a("unbreaking", 4));
        f f13 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "сфера на урон 3", false).a(new String[]{"Урон III"}).a(new String[]{"Броня II"});
        f13.a("Мифическая сфера");
        b.a(f13, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmFmZjJlYjQ5OGU1YzZhMDQ0ODRmMGM5Zjc4NWI0NDg0NzlhYjIxM2RmOTVlYzkxMTc2YTMwOGExMmFkZDcwIn19fQ==");
        b.d(f13);
        f f14 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Урон III + Броня II", false).a(new String[]{"ᴇᴛᴇʀɴɪᴛʏ"}).a(new String[]{"Скорость II"}).a(new String[]{"Броня II"}).a(new String[]{"Урон II"});
        f13.a("Сфера ᴇᴛᴇʀɴɪᴛʏ");
        b.a(f14, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGM5MzY1NjQyYzZlZGRjZmVkZjViNWUxNGUyYmM3MTI1N2Q5ZTRhMzM2M2QxMjNjNmYzM2M1NWNhZmJmNmQifX19==");
        b.d(f14);
        f f15 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера ARMORTALITY", false).a(new String[]{"Броня II"}).a(new String[]{"Урон II"}).a(new String[]{"Макс. здоровье II"});
        b.a(f15, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWE2MmI5ZGU2YTI2Yjg2ODY5Y2EyMmVhNDBmMWJkZTgwYTA0MzBhNTQ1NDdiZWNjZThmZGE4NzA3Nzc3MjU4ZiJ9fX0=");
        b.d(f15);
        f f16 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера IMMORTALITY", false).a(new String[]{"Урон III"}).a(new String[]{"Скорость II"});
        b.a(f16, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODNlZDRjZTIzOTMzZTY2ZTA0ZGYxNjA3MDY0NGY3NTk5ZWViNTUzMDdmN2VhZmU4ZDkyZjQwZmIzNTIwODYzYyJ9fX0=");
        b.d(f16);
        f f17 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Скор II + Броня III", false).a(new String[]{"Мифическая сфера"}).a(new String[]{"Скорость II"}).a(new String[]{"Броня III"});
        b.a(f17, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmFmZjJlYjQ5OGU1YzZhMDQ0ODRmMGM5Zjc4NWI0NDg0NzlhYjIxM2RmOTVlYzkxMTc2YTMwOGExMmFkZDcwIn19fQ==");
        b.d(f17);
        f f18 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Урон II + Броня III", false).a(new String[]{"Мифическая сфера"}).a(new String[]{"Урон II"}).a(new String[]{"Броня III"});
        b.a(f18, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmFmZjJlYjQ5OGU1YzZhMDQ0ODRmMGM5Zjc4NWI0NDg0NzlhYjIxM2RmOTVlYzkxMTc2YTMwOGExMmFkZDcwIn19fQ==");
        b.d(f18);
        b.d(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман eternity", false).a(new String[]{"ᴇᴛᴇʀɴɪᴛʏ"}).a(new String[]{"Скорость II"}).a(new String[]{"Броня II"}).a(new String[]{"Урон II"}));
        b.d(new f(Items.TOTEM_OF_UNDYING.getDefaultInstance(), "Талисман STINGER", false).a(new String[]{"Талисман STINGER"}).a(new String[]{"Скорость I"}).a(new String[]{"Броня II"}).a(new String[]{"Урон II"}));
        f f19 = new f(Items.PLAYER_HEAD.getDefaultInstance(), "Сфера STINGER", false).a(new String[]{"ᴇᴛᴇʀɴɪᴛʏ"}).a(new String[]{"Скорость I"}).a(new String[]{"Урон II"}).a(new String[]{"Броня II"});
        b.a(f19, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGM5MzY1NjQyYzZlZGRjZmVkZjViNWUxNGUyYmM3MTI1N2Q5ZTRhMzM2M2QxMjNjNmYzM2M1NWNhZmJmNmQifX19");
        b.d(f19);
        b.d(new f(Items.ORANGE_DYE.getDefaultInstance(), "Руна Бессмертие", false).a(new String[]{"Бессмертие"}).a(new String[]{"после активации тотема"}));
    }
}

