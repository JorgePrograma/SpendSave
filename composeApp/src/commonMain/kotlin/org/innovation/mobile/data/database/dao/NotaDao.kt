package org.innovation.mobile.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.innovation.mobile.data.database.entity.Nota

@Dao
interface NotaDao {
    @Insert
    suspend fun insertarNota(nota: Nota): Long

    @Query("SELECT * FROM Nota")
    fun obtenerTodasLasNotasFlow(): Flow<List<Nota>>

    @Query("SELECT * FROM Nota")
    suspend fun obtenerTodasLasNotas(): List<Nota>

    @Query("SELECT COUNT(*) FROM Nota")
    suspend fun contarNotas(): Int

    @Delete
    suspend fun eliminarNota(nota: Nota)

    @Query("DELETE FROM Nota")
    suspend fun eliminarTodasLasNotas()
}