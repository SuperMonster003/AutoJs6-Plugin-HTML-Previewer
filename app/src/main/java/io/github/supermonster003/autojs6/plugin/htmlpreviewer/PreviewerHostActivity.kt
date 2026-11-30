package io.github.supermonster003.autojs6.plugin.htmlpreviewer

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.os.LocaleList
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.appcompat.app.AppCompatDelegate
import java.util.Locale

internal data class PreviewerHostAppearance(
    val languageTag: String,
    val darkMode: Boolean,
    /** The night mode policy of AutoJs6 is to follow the system. */
    val followsSystem: Boolean = false,
) {
    fun wrap(context: Context): Context {
        val configuration = Configuration(context.resources.configuration)
        val locale = Locale.forLanguageTag(languageTag)
        configuration.setLocales(LocaleList(locale))
        configuration.setLayoutDirection(locale)
        configuration.uiMode = (configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or
            if (darkMode) Configuration.UI_MODE_NIGHT_YES else Configuration.UI_MODE_NIGHT_NO
        return context.createConfigurationContext(configuration)
    }

    companion object {
        /** Replaced by instrumentation only. */
        @Volatile
        internal var reader: (Context) -> PreviewerHostAppearance? = ::read

        // AutoJs6HostSettingsContract v1; independent of the Explorer Action protocol.
        fun read(context: Context): PreviewerHostAppearance? = runCatching {
            val result = context.contentResolver.call(
                "content://org.autojs.autojs6.plugin.settings".toUri(),
                "getSettings", null, null,
            ) ?: return null
            fromBundle(result)
        }.getOrNull()

        fun fromBundle(result: Bundle): PreviewerHostAppearance? {
            if (result.getInt("protocolVersion", 0) != 1 ||
                result.getString("hostPackageName") != "org.autojs.autojs6" ||
                !result.containsKey("darkModeActive")
            ) return null
            val language = result.getString("resolvedLanguageTag")?.takeIf {
                it.length in 2..80 && it.matches(Regex("[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*")) &&
                    Locale.forLanguageTag(it).language.isNotBlank()
            } ?: return null
            return PreviewerHostAppearance(
                language,
                result.getBoolean("darkModeActive"),
                followsSystem = result.getString("darkModePolicy") == "FOLLOW_SYSTEM",
            )
        }
    }
}

/** Recreates the plugin's own resource context using the host's resolved language and night mode. */
abstract class PreviewerHostActivity : AppCompatActivity() {
    private var hostAppearance: PreviewerHostAppearance? = null

    override fun attachBaseContext(newBase: Context) {
        hostAppearance = PreviewerHostAppearance.reader(newBase)
        ApplicationNightModeSync.sync(newBase, hostAppearance)
        super.attachBaseContext(hostAppearance?.wrap(newBase) ?: newBase)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        delegate.localNightMode = hostAppearance?.let {
            if (it.darkMode) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        } ?: AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        val latest = PreviewerHostAppearance.reader(this)
        if (latest != null && latest != hostAppearance) {
            hostAppearance = latest
            // Recorded before the recreation, so both land together.
            ApplicationNightModeSync.sync(this, latest)
            recreate()
        }
    }
}
