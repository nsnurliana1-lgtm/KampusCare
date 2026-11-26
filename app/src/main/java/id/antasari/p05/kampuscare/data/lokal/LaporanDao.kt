
package id.antasari.p05.kampuscare.data.lokal

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LaporanDao {

    @Insert
    suspend fun insert(laporan: Laporan): Long

    @Update
    suspend fun update(laporan: Laporan)

    @Query("DELETE FROM catatan WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM catatan WHERE id = :id")
    suspend fun getById(id: Long): Laporan?

    @Query("SELECT * FROM catatan ORDER BY waktuDibuat DESC")
    fun observeTerbaru(): Flow<List<Laporan>>

    @Query("SELECT * FROM catatan ORDER BY waktuDibuat ASC")
    fun observeTerlama(): Flow<List<Laporan>>

    @Query("SELECT COUNT(*) FROM catatan")
    fun observeJumlah(): Flow<Int>
}
