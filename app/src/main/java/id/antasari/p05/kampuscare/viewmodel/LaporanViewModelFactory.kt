
package id.antasari.p05.kampuscare.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import id.antasari.p05.kampuscare.SortPreferences
import id.antasari.p05.kampuscare.data.lokal.DatabaseProvider
import id.antasari.p05.kampuscare.data.repository.LaporanRepository

class LaporanViewModelFactory(
    context: Context
) : ViewModelProvider.Factory {

    private val app = context.applicationContext

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        val database =
            DatabaseProvider.getDatabase(app)

        val repository =
            LaporanRepository(database.laporanDao())

        val preferences =
            SortPreferences(app)

        return LaporanViewModel(
            repository,
            preferences
        ) as T
    }
}
