
package id.antasari.p05.kampuscare.data.lokal

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Laporan::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun laporanDao(): LaporanDao
}
