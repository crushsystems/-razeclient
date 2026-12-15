/*
 * Decompiled with CFR 0.152.
 */
package restance.gui;

public final class GuiColors
extends Enum<c> {
    public static final /* enum */ c MAIN = new c("Основной");
    public static final /* enum */ c MODULE_VISUAL = new c("Визуальные модули");
    public static final /* enum */ c TEXT = new c("Текст");
    public static final /* enum */ c TEXT_INACTIVE = new c("Неактивный текст");
    public static final /* enum */ c HEADER = new c("Текст заголовков");
    public static final /* enum */ c PREMIUM = new c("Премиум текст");
    public static final /* enum */ c SLIDER = new c("Слайдер");
    public static final /* enum */ c SLIDER_CIRCLE = new c("Круг слайдера");
    public static final /* enum */ c SLIDER_WINDOW = new c("Окно слайдера");
    public static final /* enum */ c INDICATOR = new c("Индикатор");
    public static final /* enum */ c INDICATOR_INACTIVE = new c("Неактивный индикатор");
    public static final /* enum */ c BUTTON = new c("Кнопка");
    public static final /* enum */ c BUTTON_INACTIVE = new c("Неактивная кнопка");
    public static final /* enum */ c OUTLINE = new c("Обводка");
    public static final /* enum */ c SEPARATOR = new c("Разделитель");
    public static final /* enum */ c SCROLL_BAR = new c("Скролл бар");
    public static final /* enum */ c FIELD = new c("Поле");
    public static final /* enum */ c FIELD_INACTIVE = new c("Неактивное поле");
    public static final /* enum */ c LOGO = new c("Лого");
    public static final /* enum */ c LOGO_TEXT = new c("Текст в лого");
    public static final /* enum */ c TOOLTIP_BG = new c("Фон в подсказках");
    public static final /* enum */ c TOOLTIP = new c("Текст в подсказках");
    public static final /* enum */ c WINDOW_BG = new c("Фон окон");
    public static final /* enum */ c WINDOW_TEXT = new c("Текст окон");
    private final String aC;
    private static final /* synthetic */ c[] $VALUES;

    public static c[] values() {
        return (c[])$VALUES.clone();
    }

    public static c valueOf(String string) {
        return Enum.valueOf(c.class, string);
    }

    private c(String string2) {
        this.aC = string2;
    }

    public String getDisplayName() {
        return this.aC;
    }

    private static /* synthetic */ c[] a() {
        return new c[]{MAIN, MODULE_VISUAL, TEXT, TEXT_INACTIVE, HEADER, PREMIUM, SLIDER, SLIDER_CIRCLE, SLIDER_WINDOW, INDICATOR, INDICATOR_INACTIVE, BUTTON, BUTTON_INACTIVE, OUTLINE, SEPARATOR, SCROLL_BAR, FIELD, FIELD_INACTIVE, LOGO, LOGO_TEXT, TOOLTIP_BG, TOOLTIP, WINDOW_BG, WINDOW_TEXT};
    }

    static {
        $VALUES = c.a();
    }
}

