package logex.pamietak.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import logex.pamietak.data.local.entity.PokutaEntity

@Dao
interface PokutaDao {
    @Insert
    suspend fun insert(pokuta: PokutaEntity)

    @Update
    suspend fun update(pokuta: PokutaEntity)

    @Delete
    suspend fun delete(pokuta: PokutaEntity)

    @Query("SELECT * FROM pokuty ORDER BY date DESC")
    fun getAllPokuty(): Flow<List<PokutaEntity>>

    @Query("SELECT * FROM pokuty WHERE id = :id")
    suspend fun getPokutaById(id: Int): PokutaEntity?

}