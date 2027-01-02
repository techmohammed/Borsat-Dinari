package com.mohammed.currencyapp

import android.content.Context

/**
 * وحدات عرض المعادن: متري (غرام / طن متري) أو عالمي (أونصة تروي / طن قصير).
 * الأسعار تنحفظ دائماً بالمتري (الكاش والسجل)، والتحويل فقط وقت العرض.
 */
object MetalUnits {
    private const val PREFS = "metal_units_preferences"
    private const val KEY = "international"

    const val GRAMS_PER_TROY_OZ = 31.1034768
    const val TONNES_PER_SHORT_TON = 0.90718474

    fun isInternational(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(KEY, false)

    fun setInternational(context: Context, value: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(KEY, value).apply()
    }

    private fun perTon(key: String) =
        key == "METAL_COPPER" || key == "METAL_ALUMINUM" || key == "METAL_NICKEL"

    /** معامل ضرب السعر المتري (أو الفرق) للوحدة المختارة. */
    fun factor(context: Context, key: String): Double = when {
        !isInternational(context) -> 1.0
        perTon(key) -> TONNES_PER_SHORT_TON
        else -> GRAMS_PER_TROY_OZ
    }

    fun unitLabel(context: Context, key: String): String {
        val intl = isInternational(context)
        return context.getString(
            if (perTon(key)) { if (intl) R.string.metal_unit_short_ton else R.string.metal_unit_ton }
            else { if (intl) R.string.metal_unit_troy_oz else R.string.metal_unit_gram }
        )
    }

    /** يحوّل نص سعر متري مثل "$ 1,234.50" للوحدة المختارة. */
    fun convert(context: Context, key: String, priceText: String): String {
        val f = factor(context, key)
        if (f == 1.0) return priceText
        val value = priceText.filter { it.isDigit() || it == '.' }.toDoubleOrNull() ?: return priceText
        return "$ " + PricesJson.raw(value * f)
    }
}
