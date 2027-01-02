package com.mohammed.currencyapp

import android.content.Context

/**
 * ألوان هوية التطبيق ("لون التطبيق" من الإعدادات): أزرق غامق (الافتراضي)،
 * ماروني، أخضر غامق، رصاصي غامق، أخضر مزرق (بانتون)، ذهبي غامق، بنفسجي،
 * برتقالي غامق — ولكل واحد نسخة نهاري ونسخة ليلي.
 *
 * المصدر الوحيد للألوان بالكود. أما الـXML فيستخدم خصائص الثيم (appBrand,
 * appHeader, ...) اللي تنطبق على كل شاشة عبر ThemeOverlay داخل ScaledActivity.
 */
object AppPalette {
    const val BLUE = 0
    const val MAROON = 1
    const val GREEN = 2
    const val GRAPHITE = 3
    const val TEAL = 4
    const val GOLD = 5
    const val PURPLE = 6
    const val ORANGE = 7

    data class Colors(
        val brand: Int,          // لون الهوية: أزرار وإطارات الحاسبة والمستندات
        val header: Int,         // شريط العنوان والشريط السفلي والمستطيلات الداكنة
        val bright: Int,         // العناصر المحددة: دائرة التبويب النشط، المفاتيح، الأزرار
        val pressed: Int,        // لون ضغط أزرار الحاسبة
        val accent: Int,         // accentBlue: روابط وعناوين ونصوص مميزة
        val pill: Int,           // pillBg: خلفية نتيجة الحاسبة وشارة التحديث
        val currencyCard: Int,   // currencyCard: صف السعر المستقر
        val background: Int,     // خلفية الصفحات
        val darkCard: Int,       // بطاقات أزرار الرئيسية
        val newsCard: Int,       // بطاقات الأخبار
        val link: Int,           // "عرض الكل" فوق الخلفية الداكنة
        val link2: Int,          // رابط فتح الخبر
        val underline: Int,      // خط التبويب النشط
        val navInactive: Int,    // أيقونات ونصوص الشريط السفلي غير النشطة
        val onDarkText: Int,     // نص فاتح فوق الخلفية الداكنة
        val onDarkMuted: Int,    // نص ثانوي فاتح فوق الخلفية الداكنة
        val imageFrame: Int,     // إطار صورة الخبر قبل تحميلها
        val codeChip: Int,       // خلفية شريحة رمز العملة
        val pickerHighlight: Int,// تحديد التقويم
        val resultText: Int,     // لون نص نتيجة الحاسبة
        val socialStart: Int,    // تدرج خلفية صفحة التواصل
        val socialEnd: Int,
        val widgetStart: Int,    // تدرج خلفية الودجت
        val widgetEnd: Int,
        val widgetFlat: Int      // بطاقة الودجت المستقرّة
    )

    private fun c(v: Long): Int = v.toInt()

    private val BlueLight = Colors(
        brand = c(0xFF003078), header = c(0xFF011B39), bright = c(0xFF1769E0),
        pressed = c(0xFF4E83C2), accent = c(0xFF003078), pill = c(0xFFE4ECF8),
        currencyCard = c(0xFFF1F7FD), background = c(0xFFF5F5F5),
        darkCard = c(0xFF092E5A), newsCard = c(0xFF082F60),
        link = c(0xFF87B8FF), link2 = c(0xFF3684F5), underline = c(0xFF3E8BFF),
        navInactive = c(0xFFBCCBE2), onDarkText = c(0xFFE5EEFC), onDarkMuted = c(0xFFB9CBE4),
        imageFrame = c(0xFF315D8A), codeChip = c(0x223684F5), pickerHighlight = c(0x33003078),
        resultText = c(0xFF003078), socialStart = c(0xFF050B33), socialEnd = c(0xFF0B2A8C),
        widgetStart = c(0xFF0B4A94), widgetEnd = c(0xFF00204A), widgetFlat = c(0xFFF1F7FD)
    )
    private val BlueDark = BlueLight.copy(
        accent = c(0xFF7FA8F0), pill = c(0xFF22304A), currencyCard = c(0xFF202F43),
        background = c(0xFF121212), codeChip = c(0x337FA8F0), pickerHighlight = c(0x337FA8F0),
        resultText = c(0xFFFFFFFF)
    )

    private val MaroonLight = Colors(
        brand = c(0xFF6B1220), header = c(0xFF2B0810), bright = c(0xFFA62639),
        pressed = c(0xFFB85A6B), accent = c(0xFF6B1220), pill = c(0xFFF7E7EA),
        currencyCard = c(0xFFFAF1F3), background = c(0xFFF9F5F5),
        darkCard = c(0xFF3A0D16), newsCard = c(0xFF42101A),
        link = c(0xFFF3B5BF), link2 = c(0xFFF08A9B), underline = c(0xFFF28FA0),
        navInactive = c(0xFFE3C3C9), onDarkText = c(0xFFF7E3E7), onDarkMuted = c(0xFFDDB8BF),
        imageFrame = c(0xFF6E3242), codeChip = c(0x226B1220), pickerHighlight = c(0x336B1220),
        resultText = c(0xFF6B1220), socialStart = c(0xFF2B040B), socialEnd = c(0xFF8A1F35),
        widgetStart = c(0xFF8A1F35), widgetEnd = c(0xFF3A0A15), widgetFlat = c(0xFFFAF1F3)
    )
    private val MaroonDark = MaroonLight.copy(
        accent = c(0xFFF0A0AC), pill = c(0xFF3A2026), currencyCard = c(0xFF332327),
        background = c(0xFF141112), codeChip = c(0x33F0A0AC), pickerHighlight = c(0x33F0A0AC),
        resultText = c(0xFFFFFFFF)
    )

    private val GreenLight = Colors(
        brand = c(0xFF14532D), header = c(0xFF082A16), bright = c(0xFF1B7F46),
        pressed = c(0xFF4E9A6D), accent = c(0xFF14532D), pill = c(0xFFE3F3E9),
        currencyCard = c(0xFFF0F8F2), background = c(0xFFF4F8F5),
        darkCard = c(0xFF0B3A1F), newsCard = c(0xFF0D4224),
        link = c(0xFFA9E7C1), link2 = c(0xFF57C183), underline = c(0xFF62C98D),
        navInactive = c(0xFFC0DFC8), onDarkText = c(0xFFE3F5E8), onDarkMuted = c(0xFFB5D5BE),
        imageFrame = c(0xFF2F6247), codeChip = c(0x2214532D), pickerHighlight = c(0x3314532D),
        resultText = c(0xFF14532D), socialStart = c(0xFF04160B), socialEnd = c(0xFF1E6B3E),
        widgetStart = c(0xFF1E6B3E), widgetEnd = c(0xFF0A2E1A), widgetFlat = c(0xFFF0F8F2)
    )
    private val GreenDark = GreenLight.copy(
        accent = c(0xFF8ED8A8), pill = c(0xFF1E3A2A), currencyCard = c(0xFF1F3328),
        background = c(0xFF101512), codeChip = c(0x338ED8A8), pickerHighlight = c(0x338ED8A8),
        resultText = c(0xFFFFFFFF)
    )

    private val GraphiteLight = Colors(
        brand = c(0xFF37424F), header = c(0xFF1C232B), bright = c(0xFF4C5F73),
        pressed = c(0xFF7B8A9A), accent = c(0xFF37424F), pill = c(0xFFE7EAEE),
        currencyCard = c(0xFFF2F4F6), background = c(0xFFF5F6F7),
        darkCard = c(0xFF232A32), newsCard = c(0xFF262E37),
        link = c(0xFFC7D5E4), link2 = c(0xFF8FA9C4), underline = c(0xFF9AB0C7),
        navInactive = c(0xFFC6CFD8), onDarkText = c(0xFFE6EBF0), onDarkMuted = c(0xFFBAC5D0),
        imageFrame = c(0xFF4A5664), codeChip = c(0x2237424F), pickerHighlight = c(0x3337424F),
        resultText = c(0xFF37424F), socialStart = c(0xFF0E1318), socialEnd = c(0xFF495766),
        widgetStart = c(0xFF495766), widgetEnd = c(0xFF1F262E), widgetFlat = c(0xFFF2F4F6)
    )
    private val GraphiteDark = GraphiteLight.copy(
        accent = c(0xFFB9C4D0), pill = c(0xFF2E353D), currencyCard = c(0xFF2A3037),
        background = c(0xFF121416), codeChip = c(0x33B9C4D0), pickerHighlight = c(0x33B9C4D0),
        resultText = c(0xFFFFFFFF)
    )

    private val TealLight = Colors(
        brand = c(0xFF0B4F55), header = c(0xFF042A2E), bright = c(0xFF128A94),
        pressed = c(0xFF4E9499), accent = c(0xFF0B4F55), pill = c(0xFFE2F2F3),
        currencyCard = c(0xFFEFF7F8), background = c(0xFFF3F7F8),
        darkCard = c(0xFF073337), newsCard = c(0xFF09393E),
        link = c(0xFFA5E0E5), link2 = c(0xFF4FBAC2), underline = c(0xFF5BC2CA),
        navInactive = c(0xFFBCD9DC), onDarkText = c(0xFFE2F4F6), onDarkMuted = c(0xFFB2D1D5),
        imageFrame = c(0xFF2F6266), codeChip = c(0x220B4F55), pickerHighlight = c(0x330B4F55),
        resultText = c(0xFF0B4F55), socialStart = c(0xFF021214), socialEnd = c(0xFF14656D),
        widgetStart = c(0xFF14656D), widgetEnd = c(0xFF062E32), widgetFlat = c(0xFFEFF7F8)
    )
    private val TealDark = TealLight.copy(
        accent = c(0xFF86D3D9), pill = c(0xFF1B3A3C), currencyCard = c(0xFF1D3234),
        background = c(0xFF0F1414), codeChip = c(0x3386D3D9), pickerHighlight = c(0x3386D3D9),
        resultText = c(0xFFFFFFFF)
    )

    private val GoldLight = Colors(
        brand = c(0xFF7A5800), header = c(0xFF3A2900), bright = c(0xFFB8860B),
        pressed = c(0xFFD4AE55), accent = c(0xFF7A5800), pill = c(0xFFF7EEDB),
        currencyCard = c(0xFFFAF5E8), background = c(0xFFF9F6EE),
        darkCard = c(0xFF4A3500), newsCard = c(0xFF523B00),
        link = c(0xFFF3D893), link2 = c(0xFFE5B740), underline = c(0xFFE9BE4F),
        navInactive = c(0xFFE3D5B2), onDarkText = c(0xFFF7EEDB), onDarkMuted = c(0xFFDBCBA6),
        imageFrame = c(0xFF6E5A24), codeChip = c(0x227A5800), pickerHighlight = c(0x337A5800),
        resultText = c(0xFF7A5800), socialStart = c(0xFF1E1400), socialEnd = c(0xFF8A6A10),
        widgetStart = c(0xFF8A6A10), widgetEnd = c(0xFF3A2900), widgetFlat = c(0xFFFAF5E8)
    )
    private val GoldDark = GoldLight.copy(
        accent = c(0xFFF0CB6E), pill = c(0xFF3A3220), currencyCard = c(0xFF332D1F),
        background = c(0xFF14120E), codeChip = c(0x33F0CB6E), pickerHighlight = c(0x33F0CB6E),
        resultText = c(0xFFFFFFFF)
    )

    private val PurpleLight = Colors(
        brand = c(0xFF4A247A), header = c(0xFF24103D), bright = c(0xFF7B48C4),
        pressed = c(0xFF9C7BC8), accent = c(0xFF4A247A), pill = c(0xFFEEE5F8),
        currencyCard = c(0xFFF5EFFB), background = c(0xFFF7F4FA),
        darkCard = c(0xFF2E174D), newsCard = c(0xFF341B57),
        link = c(0xFFD2B5F3), link2 = c(0xFFB185EE), underline = c(0xFFB98FF0),
        navInactive = c(0xFFD8C6E8), onDarkText = c(0xFFF1E6FA), onDarkMuted = c(0xFFCDB7E0),
        imageFrame = c(0xFF5A3E7A), codeChip = c(0x224A247A), pickerHighlight = c(0x334A247A),
        resultText = c(0xFF4A247A), socialStart = c(0xFF140626), socialEnd = c(0xFF5A2E96),
        widgetStart = c(0xFF5A2E96), widgetEnd = c(0xFF2A1245), widgetFlat = c(0xFFF5EFFB)
    )
    private val PurpleDark = PurpleLight.copy(
        accent = c(0xFFC9A5F2), pill = c(0xFF322545), currencyCard = c(0xFF2C2238),
        background = c(0xFF131016), codeChip = c(0x33C9A5F2), pickerHighlight = c(0x33C9A5F2),
        resultText = c(0xFFFFFFFF)
    )

    private val OrangeLight = Colors(
        brand = c(0xFF8A3D05), header = c(0xFF3E1A02), bright = c(0xFFD2681A),
        pressed = c(0xFFDC915C), accent = c(0xFF8A3D05), pill = c(0xFFFBEBDD),
        currencyCard = c(0xFFFDF4EC), background = c(0xFFFAF5F0),
        darkCard = c(0xFF52240A), newsCard = c(0xFF5C290B),
        link = c(0xFFF6C193), link2 = c(0xFFF09A4E), underline = c(0xFFF2A35C),
        navInactive = c(0xFFE8CDB6), onDarkText = c(0xFFFBEADC), onDarkMuted = c(0xFFE0C3A9),
        imageFrame = c(0xFF754C2C), codeChip = c(0x228A3D05), pickerHighlight = c(0x338A3D05),
        resultText = c(0xFF8A3D05), socialStart = c(0xFF210C00), socialEnd = c(0xFF9A4A0E),
        widgetStart = c(0xFF9A4A0E), widgetEnd = c(0xFF45200A), widgetFlat = c(0xFFFDF4EC)
    )
    private val OrangeDark = OrangeLight.copy(
        accent = c(0xFFF6B27A), pill = c(0xFF3D2A1C), currencyCard = c(0xFF35261B),
        background = c(0xFF15110E), codeChip = c(0x33F6B27A), pickerHighlight = c(0x33F6B27A),
        resultText = c(0xFFFFFFFF)
    )

    /** ألوان الهوية المختارة حسب النمط الحالي (نهاري/ليلي). */
    fun of(context: Context): Colors {
        val id = ThemePreferences.color(context)
        val night = ThemePreferences.isNightMode(context)
        return when (id) {
            MAROON -> if (night) MaroonDark else MaroonLight
            GREEN -> if (night) GreenDark else GreenLight
            GRAPHITE -> if (night) GraphiteDark else GraphiteLight
            TEAL -> if (night) TealDark else TealLight
            GOLD -> if (night) GoldDark else GoldLight
            PURPLE -> if (night) PurpleDark else PurpleLight
            ORANGE -> if (night) OrangeDark else OrangeLight
            else -> if (night) BlueDark else BlueLight
        }
    }

    /** ألوان الهوية النهارية دائماً (للودجت ونماذجها الفاتحة). */
    fun light(context: Context): Colors = when (ThemePreferences.color(context)) {
        MAROON -> MaroonLight
        GREEN -> GreenLight
        GRAPHITE -> GraphiteLight
        TEAL -> TealLight
        GOLD -> GoldLight
        PURPLE -> PurpleLight
        ORANGE -> OrangeLight
        else -> BlueLight
    }

    /** لون الدائرة المعروض بخيار "لون التطبيق" (هوية كل خيار). */
    fun swatch(colorId: Int): Int = when (colorId) {
        MAROON -> MaroonLight.brand
        GREEN -> GreenLight.brand
        GRAPHITE -> GraphiteLight.brand
        TEAL -> TealLight.brand
        GOLD -> GoldLight.brand
        PURPLE -> PurpleLight.brand
        ORANGE -> OrangeLight.brand
        else -> BlueLight.brand
    }

    fun alpha(color: Int, alpha: Int): Int = (color and 0x00FFFFFF) or (alpha shl 24)

    /** ستايل الثيم المطابق للون المختار (يعرّف خصائص appBrand... إلخ). */
    fun overlayRes(context: Context): Int = when (ThemePreferences.color(context)) {
        MAROON -> R.style.ThemeOverlay_AppPalette_Maroon
        GREEN -> R.style.ThemeOverlay_AppPalette_Green
        GRAPHITE -> R.style.ThemeOverlay_AppPalette_Graphite
        TEAL -> R.style.ThemeOverlay_AppPalette_Teal
        GOLD -> R.style.ThemeOverlay_AppPalette_Gold
        PURPLE -> R.style.ThemeOverlay_AppPalette_Purple
        ORANGE -> R.style.ThemeOverlay_AppPalette_Orange
        else -> R.style.ThemeOverlay_AppPalette_Blue
    }

    private fun suffix(context: Context): String = when (ThemePreferences.color(context)) {
        MAROON -> "maroon"
        GREEN -> "green"
        GRAPHITE -> "graphite"
        TEAL -> "teal"
        GOLD -> "gold"
        PURPLE -> "purple"
        ORANGE -> "orange"
        else -> "blue"
    }

    private fun widgetRes(context: Context, base: String): Int {
        val name = "bg_${base}_${suffix(context)}"
        return context.resources.getIdentifier(name, "drawable", context.packageName)
            .takeIf { it != 0 } ?: R.drawable.bg_widget_panel
    }

    fun widgetPanelRes(context: Context): Int = widgetRes(context, "widget_panel")
    fun widgetFlatRes(context: Context): Int = widgetRes(context, "widget_card_flat")
    fun calcWidgetRootRes(context: Context): Int = widgetRes(context, "calculator_widget_root")
    fun calcWidgetToolbarRes(context: Context): Int = widgetRes(context, "calculator_widget_toolbar")
    fun calcWidgetKeyRes(context: Context): Int = widgetRes(context, "calculator_widget_key")
    fun calcWidgetInputRes(context: Context): Int = widgetRes(context, "widget_calc_input")
    fun calcWidgetArrowRes(context: Context): Int = widgetRes(context, "widget_calc_arrow")
    fun calcWidgetSwapRes(context: Context): Int = widgetRes(context, "widget_calc_swap")
    fun calcWidgetResultRes(context: Context): Int = widgetRes(context, "widget_calc_result")
}
