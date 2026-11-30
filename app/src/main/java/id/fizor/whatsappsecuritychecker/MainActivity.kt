
package id.fizor.whatsappsecuritychecker

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var results: LinearLayout

    data class Target(
        val name: String,
        val pkg: String,
        val fixed: String
    )

    private val targets = listOf(
        Target("WhatsApp Messenger", "com.whatsapp", "2.26.35.74"),
        Target("WhatsApp Business", "com.whatsapp.w4b", "2.26.23.70")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(Color.rgb(247, 249, 252))
        }

        val title = TextView(this).apply {
            text = "WhatsApp Security Checker"
            textSize = 24f
            setTextColor(Color.BLACK)
            typeface = Typeface.DEFAULT_BOLD
        }
        layout.addView(title)

        val description = TextView(this).apply {
            text = "Periksa versi WhatsApp dan status pembaruan keamanan."
            textSize = 15f
            setTextColor(Color.DKGRAY)
            setPadding(0, 12, 0, 18)
        }
        layout.addView(description)

        val scan = Button(this).apply {
            text = "PERIKSA SEKARANG"
            setOnClickListener { checkApps() }
        }
        layout.addView(scan)

        results = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 18, 0, 0)
        }
        layout.addView(results)

        val update = Button(this).apply {
            text = "UPDATE WHATSAPP"
            setOnClickListener { openStore("com.whatsapp") }
        }
        layout.addView(update)

        setContentView(ScrollView(this).apply {
            addView(layout)
        })

        checkApps()
    }

    @Suppress("DEPRECATION")
    private fun installedVersion(pkg: String): String? {
        return try {
            val info = if (android.os.Build.VERSION.SDK_INT >= 33) {
                packageManager.getPackageInfo(
                    pkg,
                    PackageManager.PackageInfoFlags.of(0)
                )
            } else {
                packageManager.getPackageInfo(pkg, 0)
            }
            info.versionName
        } catch (_: Exception) {
            null
        }
    }

    private fun compareVersions(a: String, b: String): Int {
        val x = Regex("\\d+").findAll(a)
            .map { it.value.toInt() }.toList()
        val y = Regex("\\d+").findAll(b)
            .map { it.value.toInt() }.toList()

        for (i in 0 until maxOf(x.size, y.size)) {
            val first = x.getOrElse(i) { 0 }
            val second = y.getOrElse(i) { 0 }
            if (first != second) return first.compareTo(second)
        }
        return 0
    }

    private fun checkApps() {
        results.removeAllViews()

        targets.forEach { target ->
            val version = installedVersion(target.pkg)

            val message = when {
                version == null ->
                    "${target.name}\nTidak terpasang."

                compareVersions(version, target.fixed) < 0 ->
                    "${target.name}\nVersi: $version\nSTATUS: PERLU UPDATE\nAmbang pemeriksaan: ${target.fixed}"

                else ->
                    "${target.name}\nVersi: $version\nSTATUS: LOLOS PEMERIKSAAN VERSI INI\nAmbang: ${target.fixed}"
            }

            val warning = version != null &&
                compareVersions(version, target.fixed) < 0

            val card = TextView(this).apply {
                text = message
                textSize = 15f
                setTextColor(
                    if (warning) Color.rgb(150, 55, 0)
                    else Color.rgb(25, 65, 45)
                )
                setBackgroundColor(
                    if (warning) Color.rgb(255, 239, 220)
                    else Color.rgb(226, 245, 235)
                )
                setPadding(16, 16, 16, 16)
                gravity = Gravity.START
            }

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 14
            }

            results.addView(card, params)
        }
    }

    private fun openStore(pkg: String) {
        val url = "https://play.google.com/store/apps/details?id=$pkg"
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }
}
