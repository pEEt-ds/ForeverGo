package app.gamenative.wow.product

import android.content.Context

/** The game's resolution, chosen in Settings. [AUTO] keeps the device profile's size; [DEFAULT] until one is picked. */
enum class RenderSize(val key: String, val label: String, val size: String?) {
    AUTO("auto", "Automatic", null),
    P450("450", "450p", "800x450"),
    P540("540", "540p", "960x540"),
    P600("600", "600p", "1066x600"),
    P720("720", "720p", "1280x720"),
    P900("900", "900p", "1600x900"),
    P1080("1080", "1080p", "1920x1080"),
    NATIVE("native", "Native", null),
    ;

    companion object {
        /** 720p until the player picks a size: the 1080p some profiles use is harder on the device than most expect. */
        val DEFAULT = P720

        fun fromKey(key: String?): RenderSize = entries.firstOrNull { it.key == key } ?: DEFAULT
    }
}

/** The chosen [RenderSize], saved in SharedPreferences. */
object RenderSizes {
    private const val PREFS = "wow_settings"
    private const val KEY = "render_size"

    @Volatile
    var selected: RenderSize = RenderSize.DEFAULT

    fun load(context: Context) {
        val key = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
        selected = if (key == null && app.gamenative.BuildConfig.APPLICATION_ID.endsWith(".s")) RenderSize.P540 else RenderSize.fromKey(key)
    }

    fun save(context: Context, size: RenderSize) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, size.key).apply()
        selected = size
    }
}
