package eu.jakobit.shortmylinks

import android.app.Activity
import android.app.AlertDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast

/** App-Symbol: Standard-Dienst für „Kurz teilen“ wählen. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dienste = Dienst.entries
        val dialog = AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
            .setTitle(R.string.standard_titel)
            .setSingleChoiceItems(dienste.map { it.anzeige }.toTypedArray(),
                dienste.indexOf(Dienst.standard(this))) { dlg, i ->
                Dienst.setzeStandard(this, dienste[i])
                Toast.makeText(this, getString(R.string.standard_gesetzt, dienste[i].anzeige), Toast.LENGTH_SHORT).show()
                dlg.dismiss()
            }
            .setOnDismissListener { finish() }

        // „Spendier mir einen Kaffee“ nur, wenn ein Link hinterlegt ist (strings.xml: unterstuetzen_url)
        val url = getString(R.string.unterstuetzen_url)
        if (url.isNotBlank()) {
            dialog.setNeutralButton(R.string.unterstuetzen) { _, _ ->
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                } catch (e: ActivityNotFoundException) {
                    Toast.makeText(this, R.string.kein_browser, Toast.LENGTH_SHORT).show()
                }
            }
        }
        dialog.show()
    }
}
