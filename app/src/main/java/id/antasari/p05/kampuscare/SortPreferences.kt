
package id.antasari.p05.kampuscare

import android.content.Context

class SortPreferences(context: Context) {

    private val prefs = context.getSharedPreferences(
        "kampuscare_prefs",
        Context.MODE_PRIVATE
    )

    var urutan: String
        get() = prefs.getString(
            "urutan",
            "TERBARU"
        ) ?: "TERBARU"

        set(value) {
            prefs.edit()
                .putString("urutan", value)
                .apply()
        }
}
