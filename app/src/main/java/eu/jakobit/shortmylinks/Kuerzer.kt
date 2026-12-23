package eu.jakobit.shortmylinks

import android.content.Context
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/** Kürz-Dienste ohne Anmeldung/API-Key. Jeder liefert den kurzen Link als reinen Text zurück. */
enum class Dienst(val anzeige: String, private val vorlage: String) {
    ISGD("is.gd", "https://is.gd/create.php?format=simple&url=%s"),
    VGD("v.gd", "https://v.gd/create.php?format=simple&url=%s"),
    TINYURL("TinyURL", "https://tinyurl.com/api-create.php?url=%s"),
    DAGD("da.gd", "https://da.gd/s?url=%s");

    /** Blockiert (Netzwerk) – nur aus einem Hintergrund-Thread aufrufen. */
    fun kuerzen(langerLink: String): String {
        val api = URL(vorlage.format(URLEncoder.encode(langerLink, "UTF-8")))
        val verb = api.openConnection() as HttpURLConnection
        try {
            verb.connectTimeout = 10_000
            verb.readTimeout = 10_000
            verb.setRequestProperty("User-Agent", "ShortMyLinks/0.1 (Android)")
            val code = verb.responseCode
            val text = (if (code in 200..299) verb.inputStream else verb.errorStream)
                ?.bufferedReader()?.use { it.readText().trim() }.orEmpty()
            if (code !in 200..299) throw IllegalStateException("$anzeige: HTTP $code ${text.take(80)}")
            if (!text.startsWith("http")) throw IllegalStateException("$anzeige: ${text.take(80)}")
            return text.lineSequence().first().trim()
        } finally {
            verb.disconnect()
        }
    }

    companion object {
        private const val PREFS = "einstellungen"
        private const val KEY = "standard_dienst"

        fun standard(ctx: Context): Dienst =
            ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
                ?.let { name -> entries.firstOrNull { it.name == name } } ?: ISGD

        fun setzeStandard(ctx: Context, d: Dienst) =
            ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, d.name).apply()
    }
}

/** Erster http(s)-Link im Text, Satzzeichen am Ende abgeschnitten („Schau mal: https://… .“). */
fun findeLink(text: String): String? =
    Regex("""https?://[^\s<>"]+""").find(text)?.value?.trimEnd('.', ',', ';', ':', '!', '?', ')', ']', '\'')
