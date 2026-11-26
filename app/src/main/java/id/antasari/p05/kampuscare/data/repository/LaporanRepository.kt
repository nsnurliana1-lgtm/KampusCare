
package id.antasari.p05.kampuscare.data.repository

import id.antasari.p05.kampuscare.data.lokal.Laporan
import id.antasari.p05.kampuscare.data.lokal.LaporanDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

data class LaporanInput(
    val judul: String,
    val kategori: String,
    val lokasi: String,
    val deskripsi: String
)

class LaporanRepository(
    private val dao: LaporanDao
) {

    fun observeTerbaru(): Flow<List<Laporan>> =
        dao.observeTerbaru()

    fun observeTerlama(): Flow<List<Laporan>> =
        dao.observeTerlama()

    fun observeJumlah(): Flow<Int> =
        dao.observeJumlah()

    suspend fun getById(id: Long): Laporan? =
        withContext(Dispatchers.IO) {
            dao.getById(id)
        }

    fun validasi(input: LaporanInput): Map<String, String> {

        val errors = mutableMapOf<String, String>()

        if (input.judul.trim().length !in 5..100) {
            errors["judul"] = "Judul harus 5–100 karakter."
        }

        if (input.kategori.isBlank() ||
            input.kategori == "Pilih kategori") {
            errors["kategori"] = "Pilih kategori."
        }

        if (input.lokasi.trim().length !in 3..80) {
            errors["lokasi"] = "Lokasi harus 3–80 karakter."
        }

        if (input.deskripsi.trim().length !in 20..500) {
            errors["deskripsi"] =
                "Deskripsi harus 20–500 karakter."
        }

        return errors
    }

    suspend fun simpan(
        id: Long,
        input: LaporanInput
    ): Long = withContext(Dispatchers.IO) {

        val errors = validasi(input)

        if (errors.isNotEmpty()) {
            throw IllegalArgumentException(
                errors.values.joinToString("\n")
            )
        }

        if (id == 0L) {

            dao.insert(
                Laporan(
                    judul = input.judul.trim(),
                    kategori = input.kategori,
                    lokasi = input.lokasi.trim(),
                    deskripsi = input.deskripsi.trim()
                )
            )

        } else {

            val laporanLama = dao.getById(id)
                ?: throw NoSuchElementException(
                    "Laporan tidak ditemukan."
                )

            dao.update(
                laporanLama.copy(
                    judul = input.judul.trim(),
                    kategori = input.kategori,
                    lokasi = input.lokasi.trim(),
                    deskripsi = input.deskripsi.trim()
                )
            )

            id
        }
    }

    suspend fun hapus(id: Long) =
        withContext(Dispatchers.IO) {
            dao.deleteById(id)
        }
}
