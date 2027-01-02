package com.mohammed.currencyapp

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

/**
 * يخزن اختيار المستخدم اليدوي بين النمط النهاري والليلي، ويطبقه فعلياً
 * عبر AppCompatDelegate.setDefaultNightMode. هذا تبديل يدوي مستقل عن إعداد
 * النظام (مو "اتبع نظام الجهاز") — المستخدم يختار بنفسه بزر بالتطبيق.
 * كذلك يخزن اختيار "لون التطبيق" (8 ألوان: أزرق غامق / ماروني / أخضر غامق /
 * رصاصي غامق / أخضر مزرق / ذهبي غامق / بنفسجي / برتقالي غامق).
 */
object ThemePreferences {
    private const val PREFS = "theme_prefs"
    private const val KEY_NIGHT = "is_night_mode"
    private const val KEY_COLOR = "app_color"

    const val COLOR_BLUE = AppPalette.BLUE
    const val COLOR_MAROON = AppPalette.MAROON
    const val COLOR_GREEN = AppPalette.GREEN
    const val COLOR_GRAPHITE = AppPalette.GRAPHITE
    const val COLOR_TEAL = AppPalette.TEAL
    const val COLOR_GOLD = AppPalette.GOLD
    const val COLOR_PURPLE = AppPalette.PURPLE
    const val COLOR_ORANGE = AppPalette.ORANGE

    /** يرجع true لو الوضع الليلي مفعّل حسب آخر اختيار محفوظ (النهاري افتراضياً). */
    fun isNightMode(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_NIGHT, false)
    }

    /** يرجع رقم لون التطبيق المختار (الافتراضي: الأزرق الغامق الحالي). */
    fun color(context: Context): Int {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_COLOR, COLOR_BLUE).coerceIn(COLOR_BLUE, COLOR_ORANGE)
    }

    fun setColor(context: Context, color: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putInt(KEY_COLOR, color.coerceIn(COLOR_BLUE, COLOR_ORANGE))
            .apply()
    }

    /** يُستدعى مرة وحدة بأقرب نقطة ممكنة (Application.onCreate) قبل أي Activity،
     * حتى يطبّق آخر اختيار محفوظ بدون أي وميض بالنمط الافتراضي أول. */
    fun applySavedMode(context: Context) {
        val mode = if (isNightMode(context)) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    /** يبدّل الوضع الحالي، يحفظه، ويطبّقه فوراً — يسبب إعادة إنشاء (recreate)
     * تلقائية لكل Activity مفتوحة حالياً لأن الثيم DayNight. */
    fun toggle(context: Context) {
        val newValue = !isNightMode(context)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_NIGHT, newValue)
            .apply()
        AppCompatDelegate.setDefaultNightMode(
            if (newValue) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        )
    }
}
