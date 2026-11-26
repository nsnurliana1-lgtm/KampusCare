
package id.antasari.p05.kampuscare.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.antasari.p05.kampuscare.SortPreferences
import id.antasari.p05.kampuscare.data.repository.LaporanInput
import id.antasari.p05.kampuscare.data.repository.LaporanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class LaporanViewModel(
    private val repo: LaporanRepository,
    private val prefs: SortPreferences
) : ViewModel() {

    val jumlah = repo.observeJumlah()

    val daftar = MutableStateFlow<
            List<id.antasari.p05.kampuscare.data.lokal.Laporan>
            >(emptyList())

    val urutan = MutableStateFlow(prefs.urutan)

    init {
        viewModelScope.launch {

            urutan.collectLatest { mode ->

                val flow = if (mode == "TERLAMA") {
                    repo.observeTerlama()
                } else {
                    repo.observeTerbaru()
                }

                flow.collect { data ->
                    daftar.value = data
                }
            }
        }
    }

    fun setUrutan(value: String) {
        prefs.urutan = value
        urutan.value = value
    }

    suspend fun get(id: Long) =
        repo.getById(id)

    suspend fun simpan(
        id: Long,
        input: LaporanInput
    ) = repo.simpan(id, input)

    suspend fun hapus(id: Long) =
        repo.hapus(id)
}
