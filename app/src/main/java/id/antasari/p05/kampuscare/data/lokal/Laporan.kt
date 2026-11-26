
package id.antasari.p05.kampuscare.data.lokal

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "catatan")
data class Laporan(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val judul: String,
    val kategori: String,
    val lokasi: String,
    val deskripsi: String,

    val waktuDibuat: Long = System.currentTimeMillis()
)
