package eu.jakobit.shortmylinks

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast

/** Erklärseite beim Öffnen über das App-Symbol: Anleitung, Standard-Dienst, Unterstützen, Quellcode. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        raenderAnpassen(findViewById(R.id.wurzel))

        // Standard-Dienst: eine Auswahl pro Dienst, Änderung wird sofort gespeichert
        val gruppe = findViewById<RadioGroup>(R.id.dienste)
        val aktuell = Dienst.standard(this)
        Dienst.entries.forEach { d ->
            val knopf = RadioButton(this).apply {
                id = View.generateViewId()
                text = d.anzeige
                tag = d
                textSize = 16f
                setPadding(paddingLeft, 12, paddingRight, 12)
            }
            gruppe.addView(knopf)
            if (d == aktuell) gruppe.check(knopf.id)
        }
        gruppe.setOnCheckedChangeListener { g, id ->
            (g.findViewById<RadioButton>(id)?.tag as? Dienst)?.let { Dienst.setzeStandard(this, it) }
        }

        // „Spendier mir einen Kaffee“ nur, wenn ein Link hinterlegt ist (unterstuetzen_url in src/<flavor>/res/values/vertrieb.xml)
        val kaffee = findViewById<Button>(R.id.kaffee)
        val kaffeeUrl = getString(R.string.unterstuetzen_url)
        if (kaffeeUrl.isBlank()) kaffee.visibility = View.GONE
        else kaffee.setOnClickListener { oeffne(kaffeeUrl) }

        findViewById<Button>(R.id.quellcode).setOnClickListener { oeffne(getString(R.string.github_url)) }

        val version = runCatching { packageManager.getPackageInfo(packageName, 0).versionName }.getOrNull() ?: "?"
        findViewById<TextView>(R.id.version).text = getString(R.string.info_version, version)
    }

    private fun oeffne(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.kein_browser, Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Ab Android 15 zeichnet die App unter Status- und Navigationsleiste → Abstand um die Systemleisten ergänzen.
     * Auf breiten Bildschirmen (Tablet, quer) den Inhalt auf ~600dp Breite mittig halten.
     */
    private fun raenderAnpassen(wurzel: View) {
        val inhalt = (wurzel as android.view.ViewGroup).getChildAt(0)
        val dp = resources.displayMetrics.density
        val basis = (24 * dp).toInt()
        wurzel.setOnApplyWindowInsetsListener { v, insets ->
            // Unter Android 15 hält das System die Leisten selbst frei → nur dort Abstände ergänzen
            val (l, o, r, u) = if (Build.VERSION.SDK_INT >= 35) {
                val i = insets.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout())
                listOf(i.left, i.top, i.right, i.bottom)
            } else listOf(0, 0, 0, 0)
            val seitlich = maxOf(basis, ((v.width - 600 * dp) / 2).toInt())
            inhalt.setPadding(seitlich + l, basis + o, seitlich + r, basis + u)
            insets
        }
        // Breite ist erst nach dem Layout bekannt → bei Größenänderung Ränder neu berechnen
        wurzel.addOnLayoutChangeListener { v, _, _, rechts, _, _, _, altRechts, _ ->
            if (rechts != altRechts) v.requestApplyInsets()
        }
    }
}
