package eu.jakobit.shortmylinks

import android.app.Activity
import android.app.AlertDialog
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

/**
 * Ziel im Teilen-Menü. Zwei Einträge zeigen hierher:
 *  - „Kurz teilen“   (ShareActivity)  → Standard-Dienst, keine Oberfläche
 *  - „Kurz teilen …“ (Alias ShareAuswahl) → erst Dienst wählen
 * Danach: Link im Text durch den kurzen ersetzen und das Teilen-Menü erneut öffnen (ohne diese App).
 */
class ShareActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState != null) { finish(); return }   // Sicherheitsnetz; Drehung löst dank configChanges keinen Neustart aus

        val text = intent.getStringExtra(Intent.EXTRA_TEXT).orEmpty()
        val link = findeLink(text)
        if (link == null) {
            Toast.makeText(this, R.string.kein_link, Toast.LENGTH_SHORT).show()
            finish(); return
        }

        if (intent.component?.className?.endsWith(".ShareAuswahl") == true) {
            val dienste = Dienst.entries
            AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
                .setTitle(R.string.kuerzen_mit)
                .setItems(dienste.map { it.anzeige }.toTypedArray()) { _, i -> kuerzen(dienste[i], text, link) }
                .setOnCancelListener { finish() }
                .show()
        } else {
            kuerzen(Dienst.standard(this), text, link)
        }
    }

    private fun kuerzen(dienst: Dienst, text: String, link: String) {
        Thread {
            val ergebnis = runCatching { dienst.kuerzen(link) }
            runOnUiThread {
                ergebnis.onSuccess { kurz -> teilen(text.replace(link, kurz)) }
                ergebnis.onFailure { e ->
                    Toast.makeText(this, getString(R.string.kuerzen_fehler, e.message),
                        Toast.LENGTH_LONG).show()
                    teilen(text)
                }
            }
        }.start()
    }

    private fun teilen(neuerText: String) {
        val senden = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, neuerText)
            intent.getStringExtra(Intent.EXTRA_SUBJECT)?.let { putExtra(Intent.EXTRA_SUBJECT, it) }
        }
        val auswahl = Intent.createChooser(senden, null).apply {
            // Eigene Einträge ausblenden, sonst könnte man sich im Kreis teilen
            putExtra(Intent.EXTRA_EXCLUDE_COMPONENTS, arrayOf(
                ComponentName(this@ShareActivity, ShareActivity::class.java),
                ComponentName(packageName, "$packageName.ShareAuswahl"),
            ))
        }
        startActivity(auswahl)
        finish()
    }
}
