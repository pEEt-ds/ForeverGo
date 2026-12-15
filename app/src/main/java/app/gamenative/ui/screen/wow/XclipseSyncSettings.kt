package app.gamenative.ui.screen.wow

import android.content.Context

/** Independent experiments: no global device settings, no game-data changes. */
internal enum class XclipseSyncMode(
    val key: String,
    val label: String,
    val description: String,
    val forcePresentSync: Boolean = false,
    val lowQueue: Boolean = false,
    val strictShaders: Boolean = false,
    val softwareWsi: Boolean = false,
) {
    BALANCED("balanced", "Balanced sync", "Wait for presentation and limit queued DXGI frames to two.", forcePresentSync = true, lowQueue = true),
    ORIGINAL("original", "Original performance", "Restores the previous rendering path."),
    SHADER("shader", "Strict GPU sync (test)", "Also synchronizes RADV shader work. May noticeably reduce FPS.", forcePresentSync = true, lowQueue = true, strictShaders = true),
    COPY("copy", "Copy fallback (test)", "Requests software window presentation instead of DRI3. May be slower or unsupported.", softwareWsi = true);

    companion object {
        fun fromKey(key: String?) = entries.firstOrNull { it.key == key } ?: BALANCED
    }
}

internal object XclipseSyncSettings {
    private const val PREFS = "wow_settings"
    private const val KEY = "xclipse_sync_mode"

    fun load(context: Context) = XclipseSyncMode.fromKey(context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null))

    fun save(context: Context, mode: XclipseSyncMode) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, mode.key).apply()
    }
}
